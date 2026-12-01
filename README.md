# 兰州大学第一阶段实习 · 后端训练

一个仓库包含 4 个项目，避免 GitHub 上并列多个仓库：

| 项目 | 内容 | 开始周 |
|---|---|---|
| [user-service](user-service/) | 用户域：账号、买家、卖家、登录、token | W1 |
| [product-service](product-service/) | 商品域：类目、属性、商品/SKU、上下架、扣库存 | W2（骨架已就绪） |
| [pay-service](pay-service/) | 支付域：下单、支付、订单查询、幂等 | W3（骨架已就绪） |
| [course](course/) | 教学路线、课件、数据库基础、提交与验收 | 全程 |

## 学习路线

```text
W0 入组/环境
  ↓
W1 用户域 + 数据库基础
  ↓
W2 商品域
  ↓
W3 支付域（下单 + 支付）
  ↓
W4 三服务联调 + 规范整改
  ↓
W5 演示/验收
```

## 必修 / 选修

| 类型 | 内容 |
|---|---|
| 必修 | 用户域、商品域、支付域主链路；DDD 分层；数据库基础；Git/PR；单元测试基础 |
| 选修 | Nacos 配置中心/高可用；Feign 超时与重试；支付幂等进阶；索引优化；Docker；接口文档 |

> 选修不设门槛，按自己的进度选做；必修完成后再做选修。

## 每周节奏

| 场次 | 时间 | 内容 |
|---|---|---|
| S1 | 周一 16:00–17:30 | 本周目标 + 业务/表设计 + 任务 |
| S2 | 周三 16:00–17:30 | 技术/框架 + 中期答疑 |
| S3 | 周五 16:00–17:30 | 代码走查 + 合并 + 复盘 |

其余时间：写代码、自测、随机代码走查。

## 提交代码

1. Fork 本仓库。
2. 从 main 拉分支：`week1/<姓名>`、`week2/<姓名>`、`week3/<姓名>`。
3. 只改对应项目目录；提交 PR 到 main。
4. 每周五导师合并 1–2 个符合规范、能跑通、带测试的 PR 到 main。
5. 下周从 main 重新拉分支，复用已合并的接口。

详见 [提交与验收](course/lessons/06-提交与验收.md)。

## 分组方式

GitHub 没有“仓库文件夹”这种分组功能，所以这里用一个 monorepo + 4 个一级目录：

- 仓库首页只出现一个入口；
- 目录就是 4 个项目；
- 用 Labels（`week1`、`week2`、`week3`、`required`、`elective`）和 Milestones 标进度；
- 不再单独建 4 个并列仓库。

## 快速开始

```bash
git clone https://github.com/carso66/lzu-first-stage.git
cd lzu-first-stage
cd user-service
cat README.md
```

从仓库根目录使用 Java 21 构建并启动用户服务。默认 `local` 使用内存 H2。

```bash
mvn -f user-service/pom.xml -DskipTests clean package
java -jar user-service/user-service-server/target/user-service-server-1.0.0-SNAPSHOT.jar
```

Swagger：http://localhost:8081/swagger-ui.html

本地 Nacos、持久化 H2 和内部 `dev` 环境的启动方式见 [环境配置与启动](tools/README.md)。
