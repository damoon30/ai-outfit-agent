# AI 穿搭 Agent 系统

一个基于 Spring Boot + 微信小程序的 AI 穿搭推荐系统。

## 🎯 功能特性

- **用户画像管理** - 性别、年龄、身高、体重、风格偏好等
- **智能衣柜** - 管理已有服装单品
- **AI 穿搭推荐** - 基于场景、天气、衣柜智能推荐
- **商品补齐** - 推荐缺失单品购买链接
- **分享文案** - 自动生成社交分享文案

## 🏗️ 技术架构

```
模块化单体架构：
outfit-common         # 公共模块
outfit-domain         # 领域层 - 实体、Repository
outfit-application    # 应用层 - Service
outfit-infrastructure # 基础设施 - LLM、天气、配置
outfit-rule           # 规则引擎
outfit-agent          # Agent 编排
outfit-api            # API 层 - Controller
outfit-starter        # 启动入口
```

## 🚀 快速开始

### 1. 环境要求

- JDK 21+
- Maven 3.8+
- MySQL 8.0+
- Redis 6.0+

### 2. 数据库初始化

```bash
# 登录 MySQL
mysql -u root -p

# 执行初始化脚本
source scripts/init-db.sql
```

### 3. 配置 application.yml

```yaml
# 修改数据库连接
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/outfit_agent?useUnicode=true&characterEncoding=utf8mb4
    username: root
    password: your_password

# 如需真实 LLM 调用
llm:
  mode: real
  api-key: your-kimi-api-key
```

### 4. 编译运行

```bash
# 编译项目
mvn clean package -DskipTests

# 运行
java -jar outfit-starter/target/outfit-starter-1.0.0-SNAPSHOT.jar

# 或使用 Spring Boot 插件
cd outfit-starter
mvn spring-boot:run
```

### 5. 验证启动

```bash
# 健康检查
curl http://localhost:8080/actuator/health

# 预期返回: {"status":"UP"}
```

## 📡 API 接口

### 用户画像

```bash
# 创建用户画像
POST /api/v1/user/profile
{
    "userId": 1,
    "gender": "MALE",
    "age": 28,
    "height": 175,
    "weight": 70,
    "bodyType": "STANDARD",
    "city": "上海",
    "stylePreference": "CASUAL,BUSINESS",
    "budgetMonthly": 2000
}

# 查询用户画像
GET /api/v1/user/profile/{userId}
```

### 衣柜管理

```bash
# 添加单品
POST /api/v1/wardrobe/items
{
    "userId": 1,
    "category": "TOP",
    "subCategory": "TSHIRT",
    "color": "白色",
    "brand": "UNIQLO",
    "season": "SUMMER",
    "styleTags": "[\"CASUAL\",\"BASIC\"]"
}

# 查询衣柜
GET /api/v1/wardrobe/items/{userId}
```

### 穿搭推荐

```bash
# 创建穿搭请求
POST /api/v1/outfit/request
{
    "userId": 1,
    "rawInput": "明天上海出差，15度，想商务一点",
    "scene": "BUSINESS_TRIP",
    "city": "上海"
}

# 今日穿搭快速推荐
GET /api/v1/outfit/today/{userId}

# 提交反馈
POST /api/v1/outfit/feedback
{
    "recommendationId": 1,
    "score": 5,
    "comment": "推荐很合适"
}
```

## 📦 项目结构

```
ai-outfit-agent/
├── outfit-common/              # 公共模块
│   └── src/main/java/com/outfit/common/
│       ├── constant/           # 常量枚举
│       ├── exception/          # 异常类
│       └── util/               # 工具类
│
├── outfit-domain/              # 领域层
│   └── src/main/java/com/outfit/domain/
│       ├── entity/             # 实体类
│       └── repository/         # Mapper 接口
│
├── outfit-application/         # 应用层
│   └── src/main/java/com/outfit/app/
│       └── service/            # 服务接口与实现
│
├── outfit-infrastructure/      # 基础设施层
│   └── src/main/java/com/outfit/infra/
│       ├── llm/                # LLM 客户端
│       ├── weather/            # 天气服务
│       └── config/             # 配置类
│
├── outfit-agent/               # Agent 层
│   └── src/main/java/com/outfit/agent/
│       └── orchestrator/       # 编排器
│
├── outfit-api/                 # API 层
│   └── src/main/java/com/outfit/api/
│       ├── controller/         # 控制器
│       ├── dto/                # 请求 DTO
│       └── vo/                 # 响应 VO
│
├── outfit-starter/             # 启动入口
│   └── src/main/java/com/outfit/
│       └── OutfitApplication.java
│
└── scripts/
    └── init-db.sql             # 数据库初始化脚本
```

## ⚙️ 配置说明

### LLM 配置

```yaml
llm:
  mode: mock           # mock/real
  provider: kimi       # kimi/openai
  api-key: xxx
  api-url: https://api.moonshot.cn/v1
  model: kimi-k2-5
```

### 天气配置

```yaml
weather:
  mode: mock           # mock/real
  provider: openweather
  api-key: xxx
```

## 🧪 测试

```bash
# 运行测试
mvn test

# 测试覆盖率
mvn jacoco:report
```

## 📱 小程序端

小程序端代码位于 `wechat-miniprogram/` 目录，使用原生微信小程序开发。

### 页面列表

- `pages/index/index` - 首页（今日穿搭）
- `pages/request/request` - 穿搭请求输入
- `pages/wardrobe/wardrobe` - 我的衣柜
- `pages/profile/profile` - 个人中心

### 本地调试

1. 使用微信开发者工具打开 `wechat-miniprogram`
2. 修改 `config.js` 中的 API 地址
3. 开启「不校验合法域名」进行本地调试

## 📄 License

MIT License
