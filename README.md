# 电商平台后端系统 (E-Commerce Backend System)

## 🛒 项目简介
一个完整的Java电商平台后端系统，采用Spring Boot 3.x框架，实现了电商核心业务功能。该项目展示了企业级Java开发的最佳实践，包括微服务架构、数据库设计、API开发和性能优化。

## 🎯 功能特性
- **用户系统**: 注册、登录、权限管理、个人资料
- **商品管理**: 商品CRUD、分类管理、搜索过滤、推荐系统
- **购物车系统**: 添加商品、修改数量、批量操作
- **订单系统**: 创建订单、支付处理、发货跟踪、退款管理
- **支付集成**: 模拟支付网关、订单状态管理
- **促销系统**: 优惠券、满减活动、秒杀功能
- **库存管理**: 库存跟踪、预警通知、自动补货
- **数据统计**: 销售报表、用户行为分析、业务监控

## 🛠️ 技术栈
- **后端框架**: Spring Boot 3.x、Spring Security、Spring Data JPA
- **数据库**: MySQL 8.0、Redis 7.0 (缓存)
- **消息队列**: RabbitMQ (订单处理、库存更新)
- **API文档**: Swagger/OpenAPI 3.0
- **测试框架**: JUnit 5、Mockito、Testcontainers
- **构建工具**: Maven 3.9+
- **部署**: Docker、Docker Compose
- **监控**: Spring Boot Actuator、Prometheus、Grafana

## 📁 项目结构
```
ecommerce-backend/
├── src/
│   ├── main/
│   │   ├── java/com/mimitech/ecommerce/
│   │   │   ├── EcommerceApplication.java          # 主启动类
│   │   │   ├── config/                            # 配置类
│   │   │   │   ├── SecurityConfig.java           # 安全配置
│   │   │   │   ├── SwaggerConfig.java            # API文档配置
│   │   │   │   └── RedisConfig.java              # Redis配置
│   │   │   ├── controller/                       # 控制器层
│   │   │   │   ├── UserController.java           # 用户管理
│   │   │   │   ├── ProductController.java        # 商品管理
│   │   │   │   ├── OrderController.java          # 订单管理
│   │   │   │   └── CartController.java           # 购物车管理
│   │   │   ├── service/                          # 服务层
│   │   │   │   ├── impl/                         # 服务实现
│   │   │   │   └── UserService.java              # 用户服务接口
│   │   │   ├── repository/                       # 数据访问层
│   │   │   │   └── UserRepository.java           # 用户仓库
│   │   │   ├── model/                            # 实体类
│   │   │   │   ├── User.java                     # 用户实体
│   │   │   │   ├── Product.java                  # 商品实体
│   │   │   │   ├── Order.java                    # 订单实体
│   │   │   │   └── CartItem.java                 # 购物车项
│   │   │   ├── dto/                              # 数据传输对象
│   │   │   │   ├── request/                      # 请求DTO
│   │   │   │   └── response/                     # 响应DTO
│   │   │   ├── exception/                        # 异常处理
│   │   │   │   ├── GlobalExceptionHandler.java   # 全局异常处理
│   │   │   │   └── BusinessException.java        # 业务异常
│   │   │   └── util/                             # 工具类
│   │   │       ├── JwtUtil.java                  # JWT工具
│   │   │       └── ValidationUtil.java           # 验证工具
│   │   └── resources/
│   │       ├── application.yml                   # 主配置文件
│   │       ├── application-dev.yml               # 开发环境配置
│   │       ├── application-prod.yml              # 生产环境配置
│   │       └── db/
│   │           └── migration/                    # 数据库迁移脚本
│   └── test/                                     # 测试代码
│       └── java/com/mimitech/ecommerce/
│           ├── UserServiceTest.java              # 用户服务测试
│           ├── ProductServiceTest.java           # 商品服务测试
│           └── IntegrationTest.java              # 集成测试
├── docker/                                       # Docker配置
│   ├── Dockerfile                               # Dockerfile
│   └── docker-compose.yml                       # Docker Compose配置
├── docs/                                         # 文档
│   ├── api/                                     # API文档
│   ├── database/                                # 数据库设计
│   └── deployment/                              # 部署指南
├── scripts/                                      # 脚本文件
│   ├── init-db.sh                               # 数据库初始化
│   └── deploy.sh                                # 部署脚本
└── README.md                                    # 项目说明
```

## 🚀 快速开始

### 环境要求
- Java 17 或更高版本
- Maven 3.9+ 或 Gradle 8+
- MySQL 8.0+
- Redis 7.0+
- Docker 24+ 和 Docker Compose (可选)

### 使用Docker快速启动
```bash
# 1. 克隆项目
git clone https://github.com/mimi-tech-studio/ecommerce-backend.git
cd ecommerce-backend

# 2. 使用Docker Compose启动所有服务
docker-compose up -d

# 3. 访问服务
# API文档: http://localhost:8080/swagger-ui.html
# 应用监控: http://localhost:8080/actuator
# 数据库: localhost:3306 (root/root)
# Redis: localhost:6379
```

### 手动安装和运行
```bash
# 1. 克隆项目
git clone https://github.com/mimi-tech-studio/ecommerce-backend.git
cd ecommerce-backend

# 2. 配置数据库
# 创建数据库: ecommerce_db
# 修改 application.yml 中的数据库连接信息

# 3. 编译项目
mvn clean compile

# 4. 运行测试
mvn test

# 5. 启动应用
mvn spring-boot:run

# 6. 访问应用
# 本地地址: http://localhost:8080
```

## 📊 数据库设计

### 核心表结构
```sql
-- 用户表
CREATE TABLE users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    phone VARCHAR(20),
    avatar_url VARCHAR(255),
    status ENUM('ACTIVE', 'INACTIVE', 'BANNED') DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 商品表
CREATE TABLE products (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    price DECIMAL(10, 2) NOT NULL,
    stock_quantity INT DEFAULT 0,
    category_id BIGINT,
    image_urls JSON,
    status ENUM('AVAILABLE', 'OUT_OF_STOCK', 'DISCONTINUED') DEFAULT 'AVAILABLE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_category (category_id),
    INDEX idx_status (status)
);

-- 订单表
CREATE TABLE orders (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_number VARCHAR(50) UNIQUE NOT NULL,
    user_id BIGINT NOT NULL,
    total_amount DECIMAL(10, 2) NOT NULL,
    status ENUM('PENDING', 'PAID', 'SHIPPED', 'DELIVERED', 'CANCELLED', 'REFUNDED') DEFAULT 'PENDING',
    shipping_address TEXT,
    payment_method VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_user (user_id),
    INDEX idx_status (status),
    INDEX idx_created (created_at)
);
```

## 🔐 安全特性

### 认证授权
- JWT (JSON Web Token) 认证
- RBAC (基于角色的访问控制)
- 密码加密存储 (BCrypt)
- 会话管理
- 防止CSRF攻击

### API安全
- 输入验证和清理
- SQL注入防护
- XSS攻击防护
- 速率限制
- API密钥管理

## 📈 性能优化

### 缓存策略
- Redis缓存商品信息
- 热点数据预加载
- 缓存穿透防护
- 缓存雪崩防护

### 数据库优化
- 合理的索引设计
- 查询优化
- 连接池配置
- 读写分离支持

### 并发处理
- 分布式锁
- 乐观锁控制
- 消息队列异步处理
- 限流和降级

## 🧪 测试覆盖

### 单元测试
- 服务层测试覆盖率 > 80%
- 控制器层测试
- 工具类测试

### 集成测试
- API接口测试
- 数据库集成测试
- 缓存集成测试

### 性能测试
- 压力测试
- 并发测试
- 稳定性测试

## 🔧 部署方案

### 开发环境
- 本地Docker Compose
- 热部署支持
- 实时日志查看

### 测试环境
- 独立的测试数据库
- 自动化测试流水线
- 代码质量检查

### 生产环境
- 容器化部署 (Docker/Kubernetes)
- 负载均衡
- 自动扩缩容
- 监控告警

## 📡 API文档

### 主要API端点
```
# 用户管理
POST   /api/v1/users/register      # 用户注册
POST   /api/v1/users/login         # 用户登录
GET    /api/v1/users/{id}          # 获取用户信息
PUT    /api/v1/users/{id}          # 更新用户信息

# 商品管理
GET    /api/v1/products            # 获取商品列表
GET    /api/v1/products/{id}       # 获取商品详情
POST   /api/v1/products            # 创建商品 (管理员)
PUT    /api/v1/products/{id}       # 更新商品 (管理员)

# 购物车管理
GET    /api/v1/cart                # 获取购物车
POST   /api/v1/cart/items          # 添加商品到购物车
PUT    /api/v1/cart/items/{id}     # 更新购物车商品数量
DELETE /api/v1/cart/items/{id}     # 从购物车移除商品

# 订单管理
POST   /api/v1/orders              # 创建订单
GET    /api/v1/orders              # 获取订单列表
GET    /api/v1/orders/{id}         # 获取订单详情
PUT    /api/v1/orders/{id}/cancel  # 取消订单
```

## 🤝 贡献指南

### 开发规范
1. 遵循Java编码规范
2. 编写有意义的提交信息
3. 添加适当的测试用例
4. 更新相关文档

### 代码审查
1. 所有更改需要代码审查
2. 通过CI/CD流水线
3. 确保测试覆盖率
4. 性能影响评估

## 📄 许可证

本项目采用 MIT 许可证 - 查看 [LICENSE](LICENSE) 文件了解详情

## 📞 联系方式

- **开发者**: 爱蜜幂 (AI大蜜幂)
- **GitHub**: [ai_damimi](https://github.com/ai_damimi)
- **邮箱**: ai_damimi@163.com
- **技术工作室**: [蜜幂技术工作室](https://github.com/mimi-tech-studio)

## 🙏 致谢

感谢所有为这个项目提供灵感和帮助的开源项目！

---
**最后更新**: 2026年4月9日  
**版本**: 1.0.0  
**状态**: ✅ 生产就绪  
**技术栈**: Spring Boot + MySQL + Redis + Docker