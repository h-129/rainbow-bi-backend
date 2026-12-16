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
- **AI 服务**: 阿里云百炼大模型服务（Spring AI DashScope）
- **文档**: Swagger / Knife4J
- **文件存储**: 阿里云 OSS（x-file-storage）
- **安全**: JWT 认证

## 功能特性

- 用户认证与授权
- 图表在线生成与预览
- 大模型驱动的数据分析
- 文件上传与管理
- API 文档自动生成
- 分布式任务处理

## 项目结构

```text
rainbow-bi-backend/
├── src/main/java/com/okcl/usercenterbackend/     # 核心业务代码
├── src/main/resources/                           # 配置文件
│   ├── application.yml                           # 主配置文件
│   ├── application-dev.yml                       # 开发环境配置
│   ├── application-secret.yml.example            # 敏感信息配置模板
│   └── application-secret.yml                    # 敏感信息配置（已被 .gitignore 忽略，需手动创建）
├── src/main/resources/mapper/                    # MyBatis XML 映射文件
├── LICENSE                                       # 开源许可证（MIT）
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

创建名为 `bi_db` 的 MySQL 8.0 数据库并执行初始化 SQL 脚本（如有）。

### 3. 配置敏感信息（重要）

> ⚠️ **注意**：由于安全原因，真实的 `application-secret.yml` 已从 Git 版本控制中排除。启动项目前请先基于模板创建该文件。

1. 进入 `src/main/resources/` 目录，复制 `application-secret.yml.example` 并重命名为 **`application-secret.yml`**。
2. 参照以下完整配置结构，替换为你自己的密钥与存储桶信息：

```yaml
spring:
  ai:
    dashscope:
      chat:
        options:
          model: qwen-turbo                      # 模型名称，按需修改（如 qwen-plus、qwen-max）
          temperature: 0.8                       # 生成随机度（0~2 之间）
      api-key: your-dashscope-api-key-here       # 【必填】替换为你的阿里云百炼平台 API-Key

# x-file-storage 文件存储配置
dromara:
  x-file-storage:
    default-platform: aliyun-oss-1               # 默认使用的存储平台标识
    aliyun-oss:
      - platform: aliyun-oss-1                   # 存储平台标识，需与 default-platform 一致
        enable-storage: true                     # 是否启用该存储平台
        access-key: your-aliyun-access-key       # 【必填】阿里云 RAM 账号 AccessKey ID
        secret-key: your-aliyun-secret-key       # 【必填】阿里云 RAM 账号 AccessKey Secret
        end-point: oss-cn-beijing.aliyuncs.com   # 【必填】OSS 地域节点（Endpoint）
        bucket-name: your-bucket-name            # 【必填】OSS 存储空间（Bucket）名称
        domain: [ https://your-bucket-name.oss-cn-beijing.aliyuncs.com/ ](https://your-bucket-name.oss-cn-beijing.aliyuncs.com/) # 【必填】访问域名，必须以 "/" 结尾
        base-path: picture/                      # 文件上传的基础目录路径
```

### 4. 修改开发环境配置

在 `src/main/resources/application-dev.yml` 中修改本地数据库连接信息（以及 Redis、RabbitMQ 连接信息，如与默认配置不一致）：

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

## 配置项详细说明

`application-secret.yml` 中各字段的具体含义如下：

| 配置路径                                               | 是否必填  | 说明及获取方式                                                              |
|:---------------------------------------------------|:-----:|:---------------------------------------------------------------------|
| `spring.ai.dashscope.api-key`                      | **是** | 阿里云百炼大模型平台（DashScope）的 API Key，用于核心 AI 数据分析功能。                       |
| `spring.ai.dashscope.chat.options.model`           |   否   | 调用的大模型名称，默认为 `qwen-turbo`。                                           |
| `dromara.x-file-storage.aliyun-oss[0].access-key`  | **是** | 阿里云账号或 RAM 子用户的 `AccessKey ID`（需具备 OSS 读写权限）。                        |
| `dromara.x-file-storage.aliyun-oss[0].secret-key`  | **是** | 对应 AccessKey 的 `AccessKey Secret`。                                   |
| `dromara.x-file-storage.aliyun-oss[0].end-point`   | **是** | 阿里云 OSS 所在地域的 Endpoint（如华北2北京为 `oss-cn-beijing.aliyuncs.com`）。       |
| `dromara.x-file-storage.aliyun-oss[0].bucket-name` | **是** | 在阿里云 OSS 控制台创建的存储桶（Bucket）名称。                                        |
| `dromara.x-file-storage.aliyun-oss[0].domain`      | **是** | 文件外网访问域名（格式为 `https://<bucket-name>.<end-point>/`，**注意必须以 `/` 结尾**）。 |
| `dromara.x-file-storage.aliyun-oss[0].base-path`   |   否   | 文件上传后在 Bucket 中存放的基础子目录（如 `picture/`）。                               |

## API 文档

项目集成 Knife4J，在应用启动后可通过以下地址访问接口文档：

```text
http://localhost:8059/api/doc.html
```

## 部署说明

1. 构建项目：`mvn clean package`
2. 确保目标服务器已安装 JDK 17+ 环境，并启动 MySQL、Redis、RabbitMQ 服务
3. 将 `application-secret.yml` 置于 Jar 包同级 `config/` 目录下，或通过 `--spring.config.additional-location` 指定外部配置文件
4. 运行 JAR 文件：`java -jar rainbow-bi-backend.jar`

## 注意事项

- **JDK 版本**: 项目集成 Spring AI 阿里巴巴框架，最低要求 JDK 17+
- **MySQL 版本**: 项目适配 MySQL 8.0+ 版本
- **Maven 版本**: 推荐使用 Maven 3.9.9+
- 生产环境请使用独立的外部配置文件或环境变量管理敏感信息，切勿将 `application-secret.yml` 提交至版本控制系统

## 许可证

本项目采用 [MIT License](./LICENSE) 开源协议。
