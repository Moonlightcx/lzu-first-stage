# 第一阶段后端训练 · 用户服务（user-service）

Java 21 + Spring Boot 3.2.12 + Spring Cloud 2023.0.3 + Spring Cloud Alibaba 2023.0.3.2 + MyBatis-Plus 3.5.7。  
已剥离 xyboot / bigbang basic 组件；保留 DDD 模块、Facade、Repository、Converter、Token 拦截器的结构。

> 文档：[PRD](docs/PRD.md) · [技术方案](docs/TECH.md) · [课程课件](../course/lessons/01-用户域.md)

## 1. 启动

```bash
export JAVA_HOME=/opt/homebrew/opt/openjdk@21
export PATH=$JAVA_HOME/bin:$PATH
mvn -f user-service/pom.xml -DskipTests clean package
java -jar user-service/user-service-server/target/user-service-server-1.0.0-SNAPSHOT.jar
```

默认 `local` 使用内存 H2。可以切换到独立 H2 与本机 Nacos，`dev` 使用内部 MySQL 与 Nacos。详见 [环境配置与启动](../tools/README.md)。

- Swagger：http://localhost:8081/swagger-ui.html
- H2 Console：http://localhost:8081/h2-console
- Health：http://localhost:8081/actuator/health

## 2. 模块

| 模块 | 放什么 |
|---|---|
| user-service-client | client/facade + client/domain/request、response |
| user-service-common | common/domain/dto、domain/response、domain/constants、enums、exception、util（含 ResponseUtil） |
| user-service-domain | domain/aggregate（root/entity/valueobject/repository）、domain/service、domain/ability（token/password/sms）；Buyer/Seller 复用 AccountInfo |
| user-service-application | application/controller、facade（cmd/query/domain/impl）、converter、config、ability（provider） |
| user-service-infrastructure | PO、Mapper、RepositoryImpl、MapStruct POConverter |
| user-service-infrastructure-port | ability/token（JWT）、ability/password（BCrypt）、rpc/sms（外部短信代理示例） |
| user-service-server | 启动类、bootstrap.yml、bootstrap-local/dev.yml、schema.sql |

聚合关系：`Account` 持有 `AccountInfo`；`Buyer`/`Seller` 持有 `BuyerInfo`/`SellerInfo` + 同一个 `AccountInfo` 实体。查询买家/卖家时由 DomainFacade 把账号信息回填，避免复制账号字段。

Converter 使用 `INSTANCE = Mappers.getMapper(...)` 静态引入，不做 Spring 注入；异常统一由 `UserServiceErrorCode` 枚举定义，分页/短信/认证等魔法值已收敛到常量类。`ApiResponse` 只承载数据，构造统一走 `ResponseUtil`；`UserContext` 是 account 值对象，`UserContextHolder` 负责 ThreadLocal。

## 3. 接口

### 账号

| 方法 | 路径 | 说明 | 鉴权 |
|---|---|---|---|
| POST | /api/accounts/create | 创建账号 | 是 |
| POST | /api/accounts/login | 登录 | 否 |
| POST | /api/accounts/logout | 登出 | 是 |
| POST | /api/accounts/sms-code | 发送短信验证码（mock） | 否 |
| GET | /api/accounts/me | 当前账号 | 是 |
| GET | /api/accounts/{accountId} | 账号详情 | 是 |
| GET | /api/accounts/page | 账号分页 | 是 |
| PUT | /api/accounts/{accountId}/status | 启停 | 是 |
| PUT | /api/accounts/{accountId}/password | 改密 | 是 |

### 买家 / 卖家

| 方法 | 路径 | 说明 | 鉴权 |
|---|---|---|---|
| POST | /api/buyers/register | 注册买家 | 否 |
| GET | /api/buyers/me | 当前买家 | 是 |
| GET | /api/buyers/{buyerId} | 买家详情 | 是 |
| GET | /api/buyers/page | 买家分页 | 是 |
| PUT | /api/buyers/{buyerId} | 修改买家 | 是 |
| PUT | /api/buyers/{buyerId}/status | 启停买家 | 是 |
| POST | /api/sellers/register | 注册卖家 | 否 |
| GET | /api/sellers/me | 当前卖家 | 是 |
| GET | /api/sellers/{sellerId} | 卖家详情 | 是 |
| GET | /api/sellers/page | 卖家分页 | 是 |
| PUT | /api/sellers/{sellerId} | 修改卖家 | 是 |
| PUT | /api/sellers/{sellerId}/status | 启停卖家 | 是 |

## 4. 已给 / 第一周作业

### 已给（可直接参考）

- client 下 AccountFacade、BuyerFacade、SellerFacade 全部接口定义。
- 账号/买家的 Request/Response。
- 登录（AccountCmdFacadeImpl.login）、注册买家（BuyerCmdFacadeImpl.register）、当前用户（AccountQueryFacadeImpl.me、BuyerQueryFacadeImpl.me）的关键实现。
- TokenAbility（JWT 实现）、PasswordAbility（BCrypt 实现）、TokenInterceptor。
- Account/Buyer 的 PO、Mapper、RepositoryImpl、Converter。
- H2 启动 + schema.sql + Swagger。

### 第一周作业（TODO）

| 文件 | 要补什么 |
|---|---|
| AccountCmdFacadeImpl | changePassword、updateStatus |
| AccountQueryFacadeImpl | detail、page |
| BuyerCmdFacadeImpl | update、updateStatus |
| BuyerQueryFacadeImpl | detail、page |
| SellerDomainService | create |
| SellerDomainFacadeImpl | create/getById/getByAccountId/update/updateStatus/page |
| SellerRepositoryImpl | findById/findByAccountId/page/save/update/updateStatus |
| SellerCmdFacadeImpl | register/update/updateStatus |
| SellerQueryFacadeImpl | me/detail/page |
| 单测 | 注册买家、登录、卖家注册、token 拦截 |

### 作业验收

- 登录 → /me → 注册买家 → 查买家 → 注册卖家 → 查卖家，全链路 curl 通。
- 卖家注册要同时创建 account（role=SELLER）和 seller，同一事务。
- 重复账号/手机号返回 409；无 token 返回 401；禁用账号 403。
- `mvn test` 通过。

## 5. 测试

```bash
export JAVA_HOME=/opt/homebrew/opt/openjdk@21
export PATH=$JAVA_HOME/bin:$PATH
mvn -f user-service/pom.xml clean test
```

已给分层单测示例（mvn clean test，共 15 条）：

| 模块 | 测试 | 覆盖 |
|---|---|---|
| domain | AccountDomainServiceTest | 登录成功/密码错误/禁用/账号去空格 |
| domain | BuyerDomainServiceTest | 买家创建默认值 |
| application | AccountConverterTest | 账号响应/手机号脱敏 |
| application | BuyerConverterTest | 买家响应/手机号脱敏 |
| application | AccountCmdFacadeImplTest | 登录成功/密码错误/账号不存在（Mockito） |
| infrastructure-port | JwtTokenAbilityImplTest | 签发/解析 |
| infrastructure-port | BCryptPasswordAbilityImplTest | 加密/校验 |
| server | UserServiceApplicationTests | Spring 上下文 |
| server | BuyerRegisterIntegrationTest | 注册 → 登录 → /me 全链路 |
| server | SmsCodeIntegrationTest | 短信验证码外部调用/降级 |

运行：

~~~bash
mvn clean test
~~~

## 6. curl 示例

```bash
# 注册买家
curl -X POST http://localhost:8081/api/buyers/register \
  -H 'Content-Type: application/json' \
  -d '{"account":"buyer01","password":"123456","name":"张三","phone":"13800000001"}'

# 登录
curl -X POST http://localhost:8081/api/accounts/login \
  -H 'Content-Type: application/json' \
  -d '{"account":"buyer01","password":"123456"}'

# 当前买家（替换 token）
curl http://localhost:8081/api/buyers/me \
  -H 'Authorization: Bearer <token>'
```

## 7. 说明

- 包名使用 com.xingyun.training.user，避免和生产 user-service 冲突。
- 生产版的 xyboot、bigbang basic、foco、RocketMQ、XXL-Job 已移除；MapStruct 保留用于 converter，静态 `INSTANCE` 使用。
- 第一阶段不引 MQ/Job/分布式锁/Seata；支付域用本地事务 + 补偿。
- 每周五从学员 PR 中选 1–2 个合入 main；下周从 main 拉分支，复用已合并的接口。
