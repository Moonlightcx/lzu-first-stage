# 05 · DDD 与工程规范

> **定位**：本规范为第一阶段三服务（`user-service` / `product-service` / `pay-service`）的统一研发与 Code Review 基线，适用于课程开发与结业答辩验收。  
> **参考样板**：当前仓库中 `user-service` 已按本规范完成重构，**所有规范示例与落点以 `user-service` 为准**；`product-service` 与 `pay-service` 初始骨架仍处于简化态，W2 / W3 开发时须参照 `user-service` 与本规范补齐分层与测试。

---

## 一、教学版架构定位与裁剪边界

### 1. 当前技术栈

- **语言与核心框架**：Java 21 + Spring Boot 3.2.12 + Spring Cloud 2023.0.3 + Spring Cloud Alibaba 2023.0.3.2
- **服务治理与跨服务通信**：Nacos（注册发现与配置）+ OpenFeign + Springdoc OpenAPI 3（2.5.0）
- **持久化与对象映射**：MyBatis-Plus 3.5.7 + MapStruct 1.6.3 + Lombok 1.18.34
- **安全与数据存储**：JJWT 0.12.6 + Spring Security Crypto（BCrypt）+ H2（默认 `local` 测试与本地启动）/ MySQL 8（`dev` 与数据库实验）
- **测试框架**：JUnit 5 + Mockito + `@SpringBootTest` + `TestRestTemplate`

### 2. 相比生产版的裁剪说明（以下组件已剥离，严禁在第一阶段代码中引入）

为聚焦业务建模、DDD 分层与数据库/事务基础，教学版对生产级底座做了如下裁剪：

1. **内部基础框架已剥离**：移除 `xyboot`、`bigbang-basic`（如 `BaseAdapter`、`PageList`、`PopulateUtil`、`AssertUtil`）、`foco`（`ApiResult`、`PageParam`、`foco-distributed-id`）与统一网关 SDK（改为三服务各自暴露端口 `8081/8082/8083` 并内置 `TokenInterceptor`）。
2. **辅助模块已合并精简**：移除 `*-shared`、`*-report`、`*-dump`、`*-migration` 模块，公共定义统一收口至 `*-common`。
3. **重型中间件与复杂扩展暂不引入**：第一阶段不引入 **Dubbo、RocketMQ（及 MQ Listener）、XXL-Job、Redis 缓存与分布式锁、Elasticsearch、Seata 分布式事务**，也不引入复杂 RBAC、风控、多语言与动态扩展点；短信与支付渠道统一采用 mock / 降级实现。
4. **测试旧工具链已替换**：不使用 JUnit 4 与 PowerMock；MapStruct **不使用** `@Mapper(componentModel = "spring")` 注入。

### 3. 标准 Java / Spring 替代落地方案

| 规范关注点 | 教学版标准落地方案（以 `user-service` 为样板） |
|---|---|
| **统一响应包装** | `common` 模块提供纯字段对象 `ApiResponse<T>(code, message, data)`，统一通过 `ResponseUtil.success(...)` / `ResponseUtil.error(...)` 构造 |
| **分页参数与返回** | `common` 模块提供 `PageResult<T>(list, total, page, size)` 与 `PageConstants`；仓储层直接调用 MyBatis-Plus `Page<PO>` 与 `selectPage` |
| **异常与参数校验** | `common/exception` 定义服务级枚举 `XxxServiceErrorCode` 与 `BizException`；入口使用 `@Valid`，应用/领域层用前置 `if` 抛 `BizException(ErrorCode)`；`GlobalExceptionHandler` 统一映射 HTTP 状态码 |
| **对象转换器** | MapStruct 静态实例：`@Mapper(builder = @Builder(disableBuilder = true))` + `INSTANCE = Mappers.getMapper(...)`，脱敏与枚举转换放 `@AfterMapping` 或 `default` 方法 |
| **持久化层（DAO 合并）** | 取消独立 `DAO` 接口，保留空接口 `XxxMapper extends BaseMapper<XxxPO>`；由 `XxxRepositoryImpl` 直接构造器注入 `XxxMapper` |
| **可插拔与外部能力** | `domain/ability` 定义接口（继承 `AbilityProviderAware`）→ `application/ability` 定义 `*Provider` → `infrastructure-port` 提供 JWT / BCrypt / 外部 HTTP `Proxy` / OpenFeign 跨服务 `Proxy` 实现 |
| **跨服务与一致性** | 使用 OpenFeign + Nacos 跨服务调用；一服务一库，严禁跨库 JOIN；本服务内用 `@Transactional`，跨服务不用 Seata，采用“本地事务 + 条件更新 + 补偿” |
| **单元测试** | JUnit 5 + Mockito（不启 Spring 容器测领域与应用编排）+ `@SpringBootTest` + H2（测仓储与端到端事务回滚） |

---

## 二、7 个模块职责与依赖红线

### 1. 模块职责与标准包落点

| 模块 | 核心职责 | 标准包落点（以 `user-service` 为基准） |
|---|---|---|
| **`common`** | 公共 DTO、常量、枚举、错误码、业务异常、纯工具类 | `common/domain/{constants,dto,response}`、`common/enums/<聚合>`、`common/exception`、`common/util` |
| **`client`** | 对外服务契约（Facade 接口与 OpenFeign 声明）、入参 Request / 出参 Response | `client/facade`、`client/domain/{request,response}/<聚合>`（固定两根包） |
| **`domain`** | 聚合根、实体、值对象、Repository 接口、静态 DomainService、Ability 接口 | `domain/aggregate/<聚合>/{root,entity,valueobject,repository}`、`domain/service`、`domain/ability/<能力>` |
| **`application`** | HTTP 控制器、Facade 实现、Cmd/Query/DomainFacade、Converter、AbilityProvider、Web/异常/拦截器配置 | `application/controller`、`application/facade/{cmd,query,domain,impl}`、`application/domain/{request,response}`、`application/converter`、`application/ability`、`application/config` |
| **`infrastructure`** | 数据库 PO、空 Mapper 接口、POConverter、RepositoryImpl、MyBatis-Plus 配置 | `infrastructure/db/{entity,mapper,converter,repository}`、`infrastructure/config` |
| **`infrastructure-port`** | 外部能力实现与跨服务适配器（JWT、BCrypt、外部 HTTP Proxy、跨服务 Feign Proxy + AbilityImpl） | `infrastructure/port/ability/...`、`infrastructure/port/rpc/...` |
| **`server`** | Spring Boot 启动类、多环境配置文件、数据库初始化脚本 | `server/*Application.java`、`bootstrap.yml`、`bootstrap-{local,dev}.yml`、`schema.sql` |

> **`infrastructure-port` 在教学版中的真实定位**：  
> 教学版已裁剪 MQ 与 Listener，`infrastructure-port` 专门承载**需要隔离外部技术或跨服务依赖的 `Ability` 实现**——例如 `user-service` 中的 JWT 签发、BCrypt 加密与外部短信 HTTP `SmsProxy`，以及 `product-service` / `pay-service` 中调用下游服务的 OpenFeign `UserProxy` / `ProductProxy`。

### 2. 依赖方向红线

```mermaid
flowchart LR
    Server["server (装配与启动)"] --> App["application"]
    Server --> Infra["infrastructure"]
    Server --> Port["infrastructure-port"]
    Port -.->|"Maven 复用编排/上下文"| App
    Port -.-> Infra
    App --> Client["client"]
    App --> Domain["domain"]
    Infra --> Domain
    Client --> Common["common"]
    Domain --> Common
```

- **领域纯净红线**：`domain` 模块**零 Spring、零 MyBatis、零 Web 依赖**（`pom.xml` 仅允许依赖 `common` 与 Lombok），通过 `Repository` 与 `Ability` 接口对基础设施实现依赖倒置。
- **契约隔离红线**：`client` 仅允许依赖 `common`（与 OpenFeign 声明注解），严禁依赖 `domain`、`application`、`infrastructure`。
- **倒置实现说明**：`application` 禁止直接导入 `infrastructure` 中的 `PO`、`Mapper` 或 `RepositoryImpl`；教学版 Maven 结构中 `infrastructure-port` 依赖 `application` 和 `infrastructure` 并由 `server` 统一装配，但代码调用仍须通过 `domain/ability` 接口与 `application/ability/*Provider` 解耦。
- **同层禁止互调**：同层组件**绝对禁止相互调用**——如 `CmdFacade` 禁止调另一个 `CmdFacade`，`QueryFacade` 禁止调 `QueryFacade`，`DomainFacade` 禁止调 `DomainFacade`；跨聚合协作统一上收至 `CmdFacadeImpl` 编排。

---

## 三、标准调用链与分层对象隔离

### 1. 标准调用链（同步链路 + 外部能力适配）

~~~text
HTTP 请求
  → Controller                  （路由、@Valid 参数校验、VO ↔ Request/Response 转换，零业务逻辑）
    → Facade / FacadeImpl       （Client 对外契约实现，仅加 @Service 不加 @RestController，薄封装路由至 Cmd/Query）
      → CmdFacade / QueryFacade （读写分离；CmdFacadeImpl 负责多聚合用例编排与 @Transactional 事务边界）
        → DomainFacade          （单聚合原子能力组合、判空抛 BizException、跨聚合字段回填 enrich）
          → DomainService       （无状态静态领域规则）
          → Repository          （domain 接口 → infrastructure/RepositoryImpl → BaseMapper<PO> 单表持久化）
          → Ability             （domain 接口 → AbilityProvider → infrastructure-port 具体实现 / Proxy）
~~~

- **严禁越层调用**：`Controller` 禁止绕过 `Facade` 直接调用 `CmdFacade`、`DomainFacade` 或 `Repository`；`FacadeImpl` 禁止直接注入 `Repository`。
- **外部/跨服务调用**：`CmdFacade` / `DomainFacade` 通过 `domain/ability` 接口调用外部能力或下游微服务（经 `infrastructure-port` 的 `Proxy` 发 OpenFeign/HTTP 请求），**禁止在业务层或持久化层直接裸调 `RestClient` / FeignClient**。

### 2. 分层对象严格隔离

| 层次 | 持有与传递的对象 | 严禁行为 |
|---|---|---|
| **Controller** | `RequestVO` / `ResponseVO` | 禁止出现 `Domain` 聚合对象或数据库 `PO`；禁止直接复用内部 `DTO` 作为 HTTP 出入参 |
| **Client / Facade / Cmd & Query 对外签名** | `Request` / `Response` / `DTO` | 查询类 `Response` 可引用名词 `DTO`，**禁止一个接口的 `Response` 引用另一个动词 `Response`**；CRUD 入参须封装为 `Request` 对象 |
| **Cmd & Query 内部 → DomainFacade → DomainService / Repository 接口** | `Domain`（聚合根 / 实体 / 值对象） | 禁止把 `Request` / `Response` / `VO` / `PO` 透传进 `domain` 层 |
| **RepositoryImpl → Mapper** | `PO`（数据库持久化对象） | 禁止把 `PO` 泄漏到 `domain` 或 `application` 层 |

### 3. MapStruct Converter 强制规范（必修）

1. **按层分置**：
   - `application/converter/`：`XxxRequestConverter`（`RequestVO → Request`）、`XxxVOConverter`（`Response → ResponseVO`）、`XxxConverter`（`Domain → DTO / Response`）；
   - `infrastructure/db/converter/`：`XxxPOConverter`（`Domain ↔ PO`）。
2. **强制静态 `INSTANCE`**：所有 Converter 必须使用静态实例获取，**严禁使用 `@Mapper(componentModel = "spring")` 交给 Spring 注入**，以确保纯 JUnit 5 零容器可测：
   ```java
   @Mapper(builder = @Builder(disableBuilder = true))
   public interface AccountConverter {
       AccountConverter INSTANCE = Mappers.getMapper(AccountConverter.class);
       // ...
   }
   ```
3. **禁用反射/字符串表达式**：**严禁使用 `expression = "java(...)"`**（编译期无法校验语法与类型）。手机号脱敏、枚举映射等逻辑统一在 `@AfterMapping`（配合 `@MappingTarget`）或接口 `default` 方法中显式编写。

---

## 四、聚合、仓储、Ability 与字段更新规范

### 1. 聚合边界、贫血模型与实体复用

- **聚合划分**：先定聚合根，再定聚合内实体与值对象（如 `Account` 含 `AccountInfo` 与值对象 `Password`/`Phone`/`UserContext`；`Product` 为聚合根、`SKU` 为聚合内实体、`Price`/`Stock` 为值对象；`Order` 为聚合根、`OrderItem` 为实体）。
- **贫血聚合 + 静态 `DomainService`**：聚合根与实体只承载数据结构（配合 Lombok `@Data`），**不在实体内堆砌业务校验与持久化方法**；领域规则统一收口至 `XxxDomainService`（`public final class` + 私有构造器 + 无状态静态方法）。
- **共享实体复用**：跨聚合共享属性抽取为可复用实体（如 `Buyer` 与 `Seller` 均直接持有 `AccountInfo`，不在 `BuyerInfo`/`SellerInfo` 中重复定义账号、手机号等冗余字段），查询时在 `DomainFacade` 中通过 `enrich` 回调完整回填。

### 2. Ability 能力建模

- 凡涉及加密（`PasswordAbility`）、令牌签发解析（`TokenAbility`）、外部系统调用（`SmsAbility`）或跨微服务调用（`UserAbility`、`ProductAbility`）的技术/外部能力，均归类为 **Ability**，接口定义在 `domain/ability/<能力>/`，禁止放入 `DomainService`。
- 支持多实现的可插拔能力接口继承 `AbilityProviderAware`（提供 `provider()` 标识），实现类放 `infrastructure-port`，由 `application/ability/*Provider` 注入 `List<XxxAbility>` 按常量路由。

### 3. 仓储（Repository）与单表 Mapper

- **按聚合建仓储**：`XxxRepository` 接口放 `domain/aggregate/<聚合>/repository/`，入参和返回值均为**聚合根**（不面向零散表字段建独立通用仓储）。
- **空值与集合约定**：单对象查询 `findBy*` 返回 `Optional<T>`，在 `DomainFacade` 统一 `.orElseThrow(() -> new BizException(...))`；集合/分页查询**永不返回 `null`**，无数据时返回空集合或空 `PageResult`。
- **单表持久化 & Mapper 空接口**：`XxxMapper extends BaseMapper<XxxPO>` 保持**空接口**（使用构造器注入进 `RepositoryImpl`），**严禁在 Mapper/SQL 中跨表或跨库 JOIN**；关联数据组装在 `DomainFacade` 完成。
- **主键回填**：`RepositoryImpl.save` 新增落库后，必须将自增主键 `po.getId()` 回填至聚合根 `id` 及内部实体标识（如 `accountInfo.setAccountId(...)`、`buyerInfo.setBuyerId(...)`）。

### 4. Consumer 局部更新与禁止整对象更新

- **禁止整对象覆盖写回**：修改领域对象时，严禁将整个对象直接 `updateById(po)` 全字段覆盖（易误覆盖并发修改的字段且不利于 CR）。
- **标准范式 ①：纯新增 `save` + `Consumer<Domain>` 差异局部更新**（参照 `AccountRepositoryImpl.save` 与 `BuyerRepositoryImpl.update(Long id, Consumer<Buyer> consumer)`）：
  - `save` 只负责新增持久化并回填主键，不再写 `else { updateById(po); }` 整对象覆盖分支；
  - `update(id, consumer)` 先查出 `before`，构造深拷贝副本 `after` 并执行 `consumer.accept(after)`，逐字段比对仅将发生变化字段 `set` 进新建 `PO` 后再调用 `updateById(po)`（若无字段变化则直接返回，不打无效 SQL）。
- **标准范式 ②：语义化单字段更新方法**：如 `updateStatus(id, status)`、`updatePassword(id, passwordHash)`，仅构造含 `id`、目标字段与 `updatedAt` 的新 `PO` 执行更新。
- **标准范式 ③：并发条件更新**（W2 扣库存场景）：涉及资金、库存等并发竞争更新时，使用带业务前置条件的原子更新（如 `stock = stock - ? WHERE id = ? AND stock >= ?`），并通过**影响行数是否为 0** 判断并发冲突或余量不足。

---

## 五、编码细则、异常/事务/鉴权与 11 步开发顺序

### 1. 命名与基础编码红线

| 规范项 | 要求 |
|---|---|
| **后缀命名** | `*Controller`、`*Facade` / `*FacadeImpl`、`*CmdFacade` / `*QueryFacade` / `*DomainFacade`、`*DomainService`、`*Repository` / `*RepositoryImpl`、`*PO` / `*Mapper`、`*Converter`、`*DTO`、`*RequestVO` / `*ResponseVO`、`*Request` / `*Response`、`*Enum` |
| **枚举与分包** | 枚举按聚合分包放在 `common/enums/<聚合>/`，以 `Enum` 结尾；提供静态 `from(...)` 解析，**非法值必须抛枚举业务异常，严禁静默 fallback** |
| **消灭魔法值** | 状态码、分页默认值、URL 路径、JWT/SMS 参数、初始版本号（`BaseEntity.INITIAL_VERSION`）等全部收敛至常量类（`common/domain/constants`）或枚举 |
| **时间与金额类型** | 时间戳统一使用 `Long` 毫秒数（`createdAt` / `updatedAt`），不在持久化/DTO 契约混用 `Date`/`LocalDateTime`；金额统一使用 `Long`（单位：分），严禁 `float`/`double` |
| **代码整洁与注释** | 使用 Lombok `@Data` 减少样板代码，不手写冗余 getter/setter；**禁止在代码正文写全限定类名（如 `java.util.Objects.equals`），必须 `import`**；禁止行尾注释；类、接口、公开方法与数据字段须配完整 Javadoc（含 `@author`、`@date`）；单个方法建议 ≤ 50 行 |

### 2. 异常、错误码、事务边界与鉴权日志

- **统一错误码与异常**：所有业务服务在 `common/exception` 定义专属 `XxxServiceErrorCode` 枚举（包含通用语义码 `400/401/403/404/409/500` 与业务分段码），**`BizException` 只允许接收枚举构造**；严禁 `throw new RuntimeException("...")` 或在业务层手写散落错误文案。
- **唯一性与异常映射**：`GlobalExceptionHandler` 统一处理 `BizException`（按错误码映射 HTTP 状态）、`DuplicateKeyException`（统一转 **409**）、`MethodArgumentNotValidException`（统一转 **400**）及兜底 `Exception`（**500**）。唯一字段并发冲突坚持“先查一次 + 数据库 `UNIQUE KEY` 兜底”。
- **事务边界**：`@Transactional` **必须加在 `CmdFacadeImpl` 的写编排方法上**，保证多聚合写入（如注册时同时写入 `account` + `buyer`/`seller`）同事务原子提交或回滚；严禁在同类内部使用 `this.xxx()` 自调用导致事务代理失效。
- **鉴权与线程上下文**：`TokenInterceptor` 解析 `Authorization: Bearer <token>` 后写入 `UserContextHolder`（`ThreadLocal` 持有 `UserContext` 值对象），**必须在 `afterCompletion` 中调用 `UserContextHolder.clear()`** 防止线程池复用导致串号或内存泄漏；登录、注册、健康检查、Swagger、H2 控制台配置白名单放行。
- **日志安全**：统一使用 `@Slf4j` 记录关键异常与排障信息，**严禁在日志中打印明文密码、密钥、完整 Token 或未脱敏敏感信息**。

### 3. 11 步标准开发顺序（教学版落地步序）

> W2 / W3 开发强制执行“**先定义、后实现**”：周一至周三前完成 **第 1–6 步** 骨架并参加方案评审，评审通过后再推进 **第 7–11 步** 实现与测试。

1. **领域模型与错误码**：划分聚合根/实体/值对象，定义 `XxxEnum`、`XxxServiceErrorCode` 与公共 `DTO`。
2. **`client` 对外契约**：定义 `XxxFacade` 接口与 `Request` / `Response`。
3. **应用编排接口**：定义 `XxxCmdFacade`（写）与 `XxxQueryFacade`（读）接口。
4. **领域服务与领域门面定义**：定义 `XxxDomainFacade` 接口与静态 `XxxDomainService` 方法签名。
5. **仓储契约与数据表**：定义 `XxxRepository` 接口、`XxxPO`、空接口 `XxxMapper extends BaseMapper<XxxPO>`，编写 `schema.sql` 建表与唯一索引。
6. **外部与跨服务能力接口**：在 `domain/ability` 定义 `XxxAbility` 接口（需要多实现时继承 `AbilityProviderAware`）。
7. **仓储实现 + 单测**：实现 `XxxPOConverter`（静态 `INSTANCE`）与 `XxxRepositoryImpl`（含 `Consumer` 局部更新），编写仓储/H2 集成验证。
8. **能力实现 + 单测**：在 `infrastructure-port` 实现 `AbilityImpl` / `Proxy`（与 `application/ability/*Provider`），用 JUnit 5 + Mockito 验证。
9. **领域门面与服务实现 + 单测**：实现 `XxxDomainFacadeImpl`（含 `enrich` 与判空抛错）与 `XxxDomainService` 规则，纯 JUnit 5 断言 `ErrorCode`。
10. **Cmd / Query 实现 + 单测**：实现 `CmdFacadeImpl`（加 `@Transactional`）与 `QueryFacadeImpl`，编写 Mockito 编排单测（含副作用 `never()` 验证）。
11. **FacadeImpl / Controller 与全量收口**：实现 `FacadeImpl`、`Controller`（`@Valid` + `RequestConverter` / `VOConverter`），补齐 **Converter 100% 单测** 与端到端集成测试，执行 `mvn clean test` 全绿。

---

## 六、单元测试、覆盖率与 Git / PR 规范

### 1. 四层单元测试体系与 AAA 规范

所有测试按被测类的模块与包路径放入对应子模块的 `src/test/java/` 下，统一采用 **AAA 三段式结构**（`// Arrange` → `// Act` → `// Assert`），测试方法之间**数据完全隔离**：

| 测试层级 | 测什么 | 技术栈与写法要求 | 参考样板类 |
|---|---|---|---|
| **0. 基础枚举与工具单测** | 枚举 `from(...)` 正常/非法值、脱敏与响应工具 | 纯 JUnit 5，验证非法输入抛精确 `BizException(ErrorCode)` | `UserStatusEnumTest` |
| **1. Converter 单测** | `Domain ↔ PO`、`Domain → DTO/Response`、脱敏 | 纯 JUnit 5 直接调 `INSTANCE`，**严禁 Mock**，覆盖 null 分支，目标 **100%** | `AccountPOConverterTest`、`AccountConverterTest`、`BuyerConverterTest` |
| **2. DomainService 单测** | 状态校验、业务规则、前置拦截 | 纯 JUnit 5，使用 `assertThrows(BizException.class, ...)` 精确断言 `ErrorCode` | `AccountDomainServiceTest`、`BuyerDomainServiceTest` |
| **3. Repository / Facade 编排单测** | `Consumer` 局部更新字段、分支流向与副作用阻断 | JUnit 5 + Mockito（**不启 Spring 上下文**），必须使用 `verify(...)` 与 `verify(..., never())` / `verifyNoInteractions(...)` | `BuyerRepositoryImplTest`、`AccountCmdFacadeImplTest` |
| **4. Spring 装配 / 集成测试** | 核心 Bean 装配、多表 `@Transactional` 回滚、唯一索引 409、Token 拦截 | `@SpringBootTest` + H2 内存库（**严禁 Mock 数据库**），断言业务字段与真实状态 | `UserServiceApplicationTests`、`BuyerRegisterIntegrationTest`、`SmsCodeIntegrationTest` |

- **核心断言红线**：**严禁只写空 `contextLoads` 或只断言 HTTP `200`**，必须断言业务字段值、数据库/聚合状态、具体 `ErrorCode` 或 Mock 交互未发生副作用。
- **覆盖率目标**：Converter 达到 **100%**；整体按课程梯度 **行覆盖 ≥ 70% / 分支覆盖 ≥ 50% 起步，结业收口 行覆盖 ≥ 80% / 分支覆盖 ≥ 60%**。
- **运行命令**：
  ```bash
  # 全服务测试
  mvn -f user-service/pom.xml clean test
  # 单类快跑
  mvn -f user-service/pom.xml -pl user-service-domain -am -Dtest=AccountDomainServiceTest -Dsurefire.failIfNoSpecifiedTests=false test
  ```

### 2. Git / PR 与协作规范

- **分支策略**：`main` 分支受保护；每周从最新 `main` 拉取个人分支：`week0/<姓名>`（提前批）、`week1/<姓名>`、`week2/<姓名>`、`week3/<姓名>`。
- **目录边界**：每周仅修改对应服务目录（W1 `user-service/`、W2 `product-service/`、W3 `pay-service/`），**禁止一个 PR 跨多域混改**；建议单个 PR 净变更控制在小粒度（≤ 400 行）。
- **Commit 规范**：`type(scope): subject`（例如 `feat(user): implement seller register facade`、`test(product): add stock deduct concurrency test`）。
- **PR 描述模板**：写清 **做了什么 / 怎么验证（附 `mvn test` 与 Swagger/curl 截图或日志） / 遗留问题与风险 / 回滚方案**；提交前确保 `mvn test` 全绿。
- **合入节奏**：每周五 S3 选出 1–2 个规范完整、测试通过、可稳定运行的 PR 合入 `main`，下周全员基于最新 `main` 重新拉分支复用上游契约。

---

## 七、第一周新手对照实战指南（不迷路路线图）

### 1. 写每一层时直接对照哪个现成类

第一周补全账号/买家待实现接口与卖家（`Seller`）全链路时，按下面“**写谁看谁**”对照表逐层复制结构并替换业务语义即可：

| 开发步骤 / 所在层 | 你要写什么 | 直接对照哪个现成样板类 |
|---|---|---|
| **枚举与错误码（`common`）** | 状态枚举 `from(...)`、业务分段错误码 | `UserStatusEnum`、`UserServiceErrorCode`、`UserApiConstants` |
| **对外契约（`client`）** | `*Facade` 接口、`Request` / `Response` | `BuyerFacade`、`RegisterBuyerRequest`、`BuyerResponse`（`SellerFacade` 与请求响应已给部分骨架） |
| **领域模型与规则（`domain`）** | 聚合根、共享实体、静态 `DomainService`、仓储接口 | `Buyer` / `BuyerInfo` + `AccountInfo`、`BuyerDomainService`、`SellerDomainService`、`BuyerRepository` |
| **持久化与局部更新（`infrastructure`）** | `PO`、空接口 `Mapper`、`POConverter`、`RepositoryImpl` | `BuyerPO`、`BuyerMapper`、`BuyerPOConverter`、`AccountRepositoryImpl`、`BuyerRepositoryImpl` |
| **VO 与转换器（`application`）** | `RequestVO`/`ResponseVO`、静态 `Converter` | `RegisterBuyerRequestVO`、`BuyerResponseVO`、`BuyerRequestConverter`、`BuyerVOConverter`、`BuyerConverter` |
| **应用门面与控制器（`application`）** | `DomainFacadeImpl`（含 `enrich`）、`Cmd/QueryFacadeImpl`、`FacadeImpl`、`Controller` | `BuyerDomainFacadeImpl`、`BuyerCmdFacadeImpl`（`@Transactional` + `Consumer`）、`AccountQueryFacadeImpl`、`BuyerFacadeImpl`、`BuyerController` |
| **单元测试与集成测试（各模块 `test`）** | 枚举、Converter、DomainService、Repository、CmdFacade、集成链路 | `UserStatusEnumTest`、`AccountPOConverterTest`、`AccountConverterTest`、`BuyerConverterTest`、`AccountDomainServiceTest`、`BuyerRepositoryImplTest`、`AccountCmdFacadeImplTest`、`UserServiceApplicationTests`、`BuyerRegisterIntegrationTest` |

### 2. W1 → W2 → W3 循序渐进推进路径

1. **第一周（W1 · `user-service`）：照着样板补全与 1:1 迁移**
   - 第 1 步：启动 `user-service`，跑通 `BuyerRegisterIntegrationTest` 与 `Swagger` 注册/登录/查询详情（`/{accountId}` 与 `/{buyerId}`）；
   - 第 2 步：参照 `AccountRepositoryImpl` / `BuyerRepositoryImpl` 与 `BuyerCmdFacadeImpl`、`AccountQueryFacadeImpl.detail`、`BuyerQueryFacadeImpl.detail`，补全账号（改密、启停、分页）和买家（分页）待实现接口；
   - 第 3 步：1:1 对照 `Buyer` 全链路，补全 `SellerRepositoryImpl` → `SellerDomainFacadeImpl`（含 `AccountInfo` 回填）→ `SellerCmdFacadeImpl`（`@Transactional` 同事务建 `account(SELLER)` + `seller`）→ `SellerQueryFacadeImpl`（`detail`、`page`；`SellerController` / `SellerFacadeImpl` / `SellerDomainService` 已给）；
   - 第 4 步：按四层单测样板补齐测试并确认 `mvn -f user-service/pom.xml clean test` 全绿。
2. **第二周（W2 · `product-service`）：按 11 步从零落地多聚合 + 跨服务**
   - `product-service` 初始骨架较简，开发时须参照 `user-service` 补齐 7 模块标准结构（`controller`、`facade/{cmd,query,domain}`、MapStruct 静态 Converter、MyBatis-Plus 空 `Mapper` 与 `infrastructure-port` 的 `UserProxy` Feign 调用）；
   - 周一至周三先提交 **1–6 步定义骨架** 参加方案评审，评审通过后落地 **7–11 步**（类目树 O(N) 组装与防成环 + 条件更新防超卖 + 10 线程并发测试）。
3. **第三周（W3 · `pay-service`）：状态机 + 幂等 + 跨服务补偿**
   - 同样参照 `user-service` 补齐分层结构与 `infrastructure-port`（`UserProxy` + `ProductProxy`）；
   - 攻克服务端计价与商品快照、订单/支付有限状态机、重复支付幂等，以及“扣库存成功但落单异常”时的补偿与 Mockito 故障模拟测试。

### 3. 编码规范红线 vs 故意留出的业务思考题

阅读 `user-service` 示例代码时，请严格区分以下两类问题：

- **编码与分层红线（绝对不能踩，Code Review 直接打回）**：
  - 模块依赖外向内、严禁同层互调（如 `Cmd` 调 `Cmd`、`DomainFacade` 调 `DomainFacade`）；
  - `VO` / `Request` / `Response` / `DTO` / `Domain` / `PO` 严禁跨层混用；
  - MapStruct 必须静态 `INSTANCE`，严禁 Spring 注入与 `expression = "java(...)"`；
  - 贫血聚合 + 静态 `DomainService`，`Mapper` 保持空接口且不联表，修改走 `Consumer` 局部更新或单字段更新（禁止整对象 `updateById` 覆盖）；
  - 统一抛 `BizException(ErrorCode)` 枚举、消灭魔法值与全限定类名、补齐 Javadoc、单测严格遵循 `// Arrange` / `// Act` / `// Assert` 且断言业务字段或 `ErrorCode`。

- **故意留出的业务、安全与并发思考题（示例代码刻意简化，供学员主动发现与进阶优化）**：
  1. **认证与越权边界**：`TokenInterceptor` 当前只校验 JWT 签名与过期时间，**未查库校验账号是否已被禁用**（账号禁用后旧 Token 过期前仍有效）；`BuyerFacadeImpl` 修改/启停及 `detail`/`page` 查询尚未加本人归属或角色权限校验（水平越权思考题）。
  2. **跨聚合冗余字段同步**：`BuyerCmdFacadeImpl.update` 修改买家姓名/手机号时目前仅更新 `buyer` 表，尚未同步 `account` 表对应字段，也未在业务层做手机号唯一性前置校验。
  3. **注册查重与空串边界**：`create` / `register` 目前先用未 `trim` 的账号查重再 `.trim()` 写入，且未在业务层前置校验手机号是否重复或把空白手机号规范化。
  4. **乐观锁与分页上下界**：表与 `PO` 已预留 `version` 字段但尚未启用 MyBatis-Plus `@Version` 乐观锁插件；`page` / `size` 尚未限制上限（如 `MAX_SIZE`）。
  5. **异常处理细化**：`GlobalExceptionHandler` 当前仅映射核心常用业务码，后续可补充 `ACCOUNT_NOT_FOUND` 等细分码及 JSON/参数类型解析异常处理。

---

## 八、必修与选修范围

> 课程练习只区分**必修**与**选修**，不设分数排名或等级划分；以可运行演示、单元测试通过与“关 AI 逐行讲清代码”为验收基准。

### 必修

- 7 模块职责边界与外向内单向依赖（严禁同层互调、`domain` 零框架污染）。
- 标准调用链与 VO / Request / Response / DTO / Domain / PO 严格隔离。
- MapStruct 静态 `INSTANCE` Converter（`@AfterMapping` 脱敏/枚举，禁用 Spring 注入与 `java()` 表达式）。
- 贫血聚合 + 静态 `DomainService` + 共享实体复用（`AccountInfo`）+ `Ability` 隔离。
- Repository 按聚合建接口、空接口 `Mapper`（不联表）、`Consumer` 局部字段更新与条件更新防超卖。
- 统一枚举错误码（`BizException`）+ `GlobalExceptionHandler` + `@Transactional` 事务边界 + `TokenInterceptor` 线程清理。
- 11 步标准开发顺序、四层 AAA 单元测试、Git / PR 协作规范。

### 选修

- 策略模式与 `AbilityProvider` 在多实现路由中的进阶扩展。
- 复杂聚合拆分、领域事件与有限状态机抽象。
- 静态代码规范检查与架构守护测试（如 ArchUnit 校验模块依赖方向）。
