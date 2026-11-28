# 05 · DDD 与工程规范

## 模块

| 模块 | 放什么 |
|---|---|
| client | 对外 Facade、Request/Response |
| common | DTO、枚举、错误码、常量 |
| domain | 聚合、实体、值对象、Repository 接口、DomainService |
| application | Controller/Facade、Cmd/Query、DomainFacade、Converter、事务 |
| infrastructure | PO、Mapper、RepositoryImpl、外部实现 |
| infrastructure-port | RPC、MQ、Proxy、Ability 实现 |
| server | 启动类、配置 |

依赖方向：只能外向内；同层禁止互调。

## 调用链

~~~text
Controller
  → Facade
    → CmdFacade / QueryFacade
      → DomainFacade / DomainStatusFacade
        → Repository / Adapter / DomainService
          → DAO

infrastructure-port Listener
  → CmdFacade / QueryFacade / Ability
  （禁止直接调 DomainFacade / Repository）
~~~

## 对象

| 层 | 对象 |
|---|---|
| Controller | RequestVO / ResponseVO |
| Facade | DTO / Request / Response |
| Cmd/Query | Domain |
| DomainFacade | Domain |
| Repository | PO |

- 不同层对象不混用：VO 不引 DTO，DTO 不引 Domain。
- 转换用 Converter：RequestConverter、VOConverter、DomainConverter、POConverter。
- 查询 Response 可以引用名词 DTO，不能引另一个动词 Response。

## 聚合与仓储

- 先定聚合根，再定实体/值对象。
- Repository 按聚合建，返回聚合根。
- DAO 按 PO 建，不联表；Mapper 只留空接口。
- 领域对象更新用 consumer 指定字段；禁止整对象更新（草稿编辑例外）。

## 11 步开发顺序

1. 领域模型 + DTO。
2. client Facade + Request/Response。
3. CmdFacade/QueryFacade 接口。
4. DomainFacade/DomainStatusFacade/DomainService。
5. Repository 接口 + PO + 建表。
6. Ability 接口。
7. Repository 实现 + 单测。
8. Ability 实现 + 单测。
9. DomainFacade/DomainStatusFacade 实现 + 单测。
10. Cmd/Query 实现 + 单测。
11. Facade/Controller 实现 + 全量单测。

## 命名

- Domain：领域名。
- Service：动词 + 名词 + Service。
- Repository：领域名 + Repository。
- DTO/VO/PO：名词 + 后缀。
- 枚举：XxxEnum，按聚合分包。
- 错误码：按聚合分包，复用基础错误码。

## 单测

- Converter 100%。
- Repository、DomainFacade、CmdFacade 覆盖核心路径和失败路径。
- 目标：行 70%/分支 50% 起步，收口 80%/60%。
- 断言业务字段/状态，不是只断言 200。

## Git / PR

- 分支：week1/<姓名>、week2/<姓名>、week3/<姓名>。
- commit：type(scope): subject。
- PR：做什么/为什么/怎么验证/风险/回滚。
- 每周五合并 1–2 个符合规范、能跑通、带测试的 PR。

## 必修

- 模块依赖、调用链、对象转换、聚合/Repository、11 步、单测基础、Git/PR。

## 选修

- 设计模式在领域服务里的使用。
- 复杂聚合的拆分。
- MapStruct/转换器生成。
- 代码质量扫描、架构守护测试。
