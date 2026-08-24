# 🛒 mall-micro-cloud — 微服务商城系统

基于 **Spring Cloud Alibaba** 的分布式电商实战项目，涵盖完整的商品、订单、支付、购物车、用户、检索等核心业务模块。从数据库设计、索引优化、多级缓存、分布式锁到异步消息、微服务治理、AI 检索，完整实践了高并发场景下的微服务架构落地。

---

## 🧱 核心技术栈

| 技术组件 | 用途 |
| :--- | :--- |
| Spring Boot 2.7.x / Spring Cloud Alibaba | 微服务基础框架 |
| Nacos | 服务注册与配置管理 |
| Sentinel | 流量控制与熔断降级 |
| Seata AT | 分布式事务一致性 |
| OpenFeign | 微服务间远程调用 |
| JWT + Spring Security | 分布式登录与认证授权 |
| MySQL | 核心业务数据存储（索引优化 + 分表策略） |
| Redis | 二级缓存 + 布隆过滤器（缓存穿透防护） |
| Redisson | 分布式锁（解决超卖问题） |
| RocketMQ | 支付异步回调 + 延时关单 |
| Elasticsearch | 商品数据定时同步与全文检索 |
| MongoDB | 购物车服务数据存储 |
| RAG | 智能检索微服务 |
| Docker | 容器化部署 |

---

## 📦 模块划分

```
mall-micro-cloud/
├── mall-api                    # API 接口定义（OpenFeign 契约）
├── mall-common                 # 公共组件（工具类、统一异常、通用常量）
├── mall-gateway                # 网关服务（路由、鉴权）
└── mall-services/              # 核心业务服务
    ├── mall-aisearch-service   # AI 检索服务（RAG 智能检索）
    ├── mall-cart-service       # 购物车服务（MongoDB）
    ├── mall-consumer-service   # 消息消费者服务（RocketMQ 异步处理）
    ├── mall-es-service         # ES 检索服务（商品数据同步与全文检索）
    ├── mall-order-service      # 订单服务（Seata + RocketMQ 延时关单）
    ├── mall-oss-service        # 对象存储服务（阿里云 OSS 文件上传）
    ├── mall-pay-service        # 支付服务（RocketMQ 异步回调）
    ├── mall-product-service    # 商品服务（MySQL + 索引 + 分表）
    ├── mall-scheduler-service  # 定时任务服务（ES 数据定时同步）
    ├── mall-seckill-service    # 秒杀服务（Redisson 分布式锁防超卖）
    ├── mall-test-service       # 测试服务（单元测试/集成测试）
    └── mall-user-service       # 用户服务（JWT 登录认证）
```

---

## 🚀 核心功能亮点

- **缓存架构**：Redis 二级缓存 + 布隆过滤器，解决缓存穿透、击穿、雪崩问题
- **高并发防超卖**：Redisson 分布式锁 + 信号量控制库存扣减
- **最终一致性**：Seata AT + RocketMQ 事务消息保证跨服务数据一致性
- **异步解耦**：支付回调、延时关单、ES 数据同步，全部基于消息队列异步处理
- **服务治理**：Nacos 动态配置 + Sentinel 限流降级，保障系统稳定性
- **智能检索**：集成 RAG 技术，支持语义级商品检索
- **购物车异构**：选用 MongoDB 灵活存储购物车数据，适应高并发写入

---

## 🛠️ 快速启动（本地）

```bash
# 1. 启动基础设施（MySQL/Redis/RocketMQ/ES/Nacos）
docker-compose up -d

# 2. 按顺序启动微服务
#    gateway → mall-services 下的各个服务
#    建议通过 Nacos 控制台查看服务注册状态
```


