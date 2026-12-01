# 学习进度

> 每周五更新；过程状态为「未开始 / 进行中 / 已完成」，最终结合 **1月8日** 培训交付成果与 **1月11日当周** 培训答辩关闭整体考核，确认最终通过培训的同学。

| 阶段 | 日期 | 主题 | 材料 | 代码 | 状态 |
|---|---|---|---|---|---|
| W0（提前批） | 12/1 – 12/6 | 提前批准备：环境预装、跑通示例、预习清单 | [W0 课件](course/weeks/W0-入组与环境.md) · [课程地图](course/lessons/00-课程地图.md) | [user-service](user-service/) | 进行中 |
| W1（第一周） | 12/7 – 12/13 | **W0 + W1 合并开营**：入组协作 + 用户域 + 数据库基础 | [W1 课件](course/weeks/W1-用户域与数据库基础.md) · [用户域](course/lessons/01-用户域.md) · [数据库](course/lessons/04-数据库基础.md) | [user-service](user-service/) | 未开始 |
| W2（第二周） | 12/14 – 12/20 | 商品域 + Nacos/Feign + 防超卖 | [W2 课件](course/weeks/W2-商品域与跨服务调用.md) · [商品域](course/lessons/02-商品域.md) | [product-service](product-service/) | 未开始（骨架已就绪） |
| W3（第三周） | 12/21 – 12/27 | 支付域 + 状态机 + 幂等 | [W3 课件](course/weeks/W3-支付域与交易闭环.md) · [支付域](course/lessons/03-支付域.md) | [pay-service](pay-service/) | 未开始（骨架已就绪） |
| W4（第四周） | 12/28 – 1/3 | 三服务联调 + 规范整改 + 提测 Showcase（注：1/1 元旦） | [W4 课件](course/weeks/W4-三服务联调与提测整改.md) · [提交与验收](course/lessons/06-提交与验收.md) | 三个服务 | 未开始 |
| W5（第五周） | 1/4 – 1/8 | UAT 验收 + 交叉冷启动盲测 · **1/8 培训截止封版** | [W5 课件](course/weeks/W5-UAT验收与结业回讲.md) | 三个服务 | 未开始 |
| 答辩与考核关闭周 | 1/11 – 1/17 | 培训答辩（视同学考试安排排期）→ 关闭培训考核、确认最终通过名单 | [W5 与答辩说明](course/weeks/W5-UAT验收与结业回讲.md) | 三个服务 | 未开始 |

## 本周（W0 提前批准备 · 12/1 – 12/6）任务

- **提前批准备**：本地配置 Java 21 + Maven + Git + Docker，拉起 `user-service` 并跑通 Swagger 登录与 `mvn test`，预习两门课后必修清单与 [user-service 技术方案](user-service/docs/TECH.md)。
- **下周预告（12/7 第一周）**：12月7日（周一）正式开营，会将 **W0 与 W1 的课程合并讲解与统一安排**（环境兜底、Git/PR 协作、卖家全链路开发与 MySQL 数据库基础），周五（12/11）提交 `week1/<姓名>` PR。
