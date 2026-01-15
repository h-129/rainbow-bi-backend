# Rainbow BI - 数据可视化分析平台

## 项目简介

Rainbow BI 是一个基于 Spring Boot 的数据可视化分析平台，提供图表生成、数据分析和可视化展示功能。该项目旨在帮助用户快速构建数据报表和可视化分析界面。
![img.png](img.png)

## 技术栈

- **后端框架**: Spring Boot
- **持久层**: MyBatis-Plus
- **数据库**: MySQL 8.0
- **缓存**: Redis
- **消息队列**: RabbitMQ
- **AI 服务**: 阿里云百炼大模型服务
- **文档**: Swagger/Knife4J
- **文件存储**: 阿里云 OSS
- **安全**: JWT 认证

## 功能特性

- 用户认证与授权
- 图表在线生成与预览
- 大模型驱动的数据分析
- 文件上传与管理
- API 文档自动生成
- 分布式任务处理

## 项目结构

```
rainbow-bi-backend/
├── src/main/java/com/okcl/usercenterbackend/     # 核心业务代码
├── src/main/resources/                           # 配置文件
│   ├── application.yml                          # 主配置文件
│   ├── application-dev.yml                      # 开发环境配置
│   └── application-secret.yml                   # 敏感信息配置（需手动创建）
├── src/main/resources/mapper/                    # MyBatis XML 映射文件
└── README.md                                     # 项目说明
```

## 环境要求

- JDK 17+
- Maven 3.9.9+
- MySQL 8.0+
- Redis
- RabbitMQ

## 快速开始

### 1. 克隆项目

```bash
git clone <your-repo-url>
cd rainbow-bi-backend
```

### 2. 数据库配置

创建 MySQL 8.0 数据库并执行初始化脚本（如有）。

### 3. 配置敏感信息

> ⚠️ **重要**: 由于安全原因，敏感配置文件已从版本控制中排除。用户需要自行创建配置文件。

在 `src/main/resources/`
目录下创建 [application-secret.yml](file://F:\spring-porject\rainbow-bi-backend\src\main\resources\application-secret.yml)
文件，并添加以下配置：

```yaml
spring:
  ai:
    dashscope:
      chat:
        options:
          model: qwen-turbo  # 或其他支持的模型
          temperature: 0.8
      api-key: your-dashscope-api-key-here  # 替换为你的百炼平台API密钥
```

### 4. 修改数据库配置

在 [application-dev.yml](file://F:\spring-porject\rainbow-bi-backend\target\classes\application-dev.yml) 中修改数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/bi_db
    username: your_username
    password: your_password
```

### 5. 启动项目

```bash
mvn spring-boot:run
```

或打包后运行：

```bash
mvn clean package
java -jar target/rainbow-bi-backend.jar
```

## 配置说明

### 必需配置

以下配置需要在 [application-secret.yml](file://F:\spring-porject\rainbow-bi-backend\src\main\resources\application-secret.yml)
中设置：

- **DashScope API Key**: 用于 AI 分析功能

### 可选配置

- **阿里云 OSS**: 文件存储配置
- **JWT Secret**: 认证密钥
- **Redis/RabbitMQ**: 缓存和消息队列连接信息

## API 文档

项目集成 Knife4J，在应用启动后可通过以下地址访问 API 文档：

```
http://localhost:8059/api/doc.html
```

## 部署说明

1. 构建项目：`mvn clean package`
2. 确保目标服务器已安装 JDK 17+ 环境
3. 配置环境变量或外部配置文件
4. 运行 JAR 文件：`java -jar rainbow-bi-backend.jar`

## 注意事项

- **JDK 版本**: 项目使用阿里巴巴 AI 框架，最低要求 JDK 17+
- **MySQL 版本**: 项目适配 MySQL 8.0+ 版本
- **Maven 版本**: 推荐使用 Maven 3.9.9+
- 生产环境请使用独立的配置文件管理敏感信息
- 定期更新依赖包以确保安全性
- 根据实际需求调整 Redis 和 RabbitMQ 配置
- API Key 等敏感信息请勿提交到版本控制系统

## 贡献指南

欢迎提交 Issue 和 Pull Request 来改进项目。

## 许可证

[MIT License](LICENSE)