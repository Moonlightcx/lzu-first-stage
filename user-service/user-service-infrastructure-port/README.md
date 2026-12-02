# user-service-infrastructure-port

本模块是 `user-service` 的外部端口与可插拔技术能力实现层，当前已提供以下两类示例实现：

1. **安全与能力实现（`ability/`）**：
   - `ability/token/JwtTokenAbilityImpl`：基于 JJWT 实现 `TokenAbility`（JWT 签发与解析）；
   - `ability/password/BCryptPasswordAbilityImpl`：基于 `BCryptPasswordEncoder` 实现 `PasswordAbility`（密码加密与校验）。
2. **外部 HTTP 代理示例（`rpc/sms/`）**：
   - `SmsProxy` + `SmsAbilityImpl`：演示如何将外部 HTTP 短信服务调用隔离在 `infrastructure-port`，并在本地无 mock 服务时自动降级返回默认验证码，供联调与集成测试使用。

> **各周使用说明**：
> - **第一周（`user-service`）**：上述 JWT、BCrypt 与短信示例已就绪，账号/买家/卖家常规 CRUD 作业通常无需修改本模块。
> - **第二/三周（`product-service` / `pay-service`）**：跨服务调用下游时（如 `UserProxy`、`ProductProxy` 封装 OpenFeign 客户端及对应 `AbilityImpl`），同样按本模块模式落地。
