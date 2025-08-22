# MdCms

**MarkDown Content Management System**

---

## 项目简介

MdCms 是一套基于 Spring Boot 的 Markdown 内容管理系统，支持内容管理、权限控制、系统监控等功能，适合用于个人或团队的知识管理、博客、文档等场景。

---

## 技术栈

- **后端框架**：Spring Boot 2.5.x
- **安全认证**：Spring Security
- **ORM 框架**：MyBatis + PageHelper
- **数据库连接池**：Druid
- **缓存**：Redis
- **数据库**：MySQL、MongoDB
- **API 文档**：Swagger3 (Springfox)
- **定时任务**：Quartz
- **验证码**：Kaptcha
- **工具包**：Fastjson2、Apache Commons、POI（Excel）、Velocity（代码生成）、OSHI（系统信息）
- **构建工具**：Maven

---

## 详细项目结构

```
server/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/mdcms/
│       │       ├── MdCmsApplication.java         # Spring Boot 启动类
│       │       ├── MdCmsServletInitializer.java  # Servlet 容器适配
│       │       ├── common/                       # 通用工具、常量、异常、核心类
│       │       │   └── core/                     # 基础核心类（如文本处理、VO/DTO等）
│       │       ├── framework/                    # 框架扩展
│       │       │   ├── config/                   # 各类配置（MyBatis、Redis、Druid、Swagger、I18n、MongoDB等）
│       │       │   │   ├── MongoConfig.java      # MongoDB配置类
│       │       │   │   ├── RedisConfig.java      # Redis配置类
│       │       │   ├── redis/                    # Redis相关工具类
│       │       │   │   └── RedisCache.java       # Redis工具类
│       │       │   ├── mongo/                    # MongoDB相关工具类
│       │       │   │   └── MongoCache.java       # MongoDB工具类
│       │       │   ├── security/                 # 安全认证（服务、处理器、上下文、过滤器等）
│       │       │   ├── aspectj/                  # AOP 切面
│       │       │   ├── datasource/               # 数据源相关
│       │       │   ├── task/                     # 定时任务
│       │       │   ├── interceptor/              # 拦截器
│       │       │   ├── manager/                  # 管理器
│       │       │   └── web/                      # Web 配置
│       │       └── project/                      # 业务模块
│       │           ├── system/                   # 系统管理（用户、角色、菜单、部门等）
│       │           │   ├── controller/           # 控制器（接口层）
│       │           │   ├── service/              # 服务接口
│       │           │   │   └── impl/             # 服务实现
│       │           │   ├── mapper/               # MyBatis Mapper
│       │           │   └── domain/               # 实体、VO、DTO
│       │           │       └── vo/               # 视图对象
│       │           ├── monitor/                  # 系统监控（定时任务、操作日志、在线用户等）
│       │           │   ├── controller/
│       │           │   ├── service/
│       │           │   │   └── impl/
│       │           │   ├── mapper/
│       │           │   └── domain/
│       │           └── tool/                     # 工具模块
│       └── resources/
│           ├── application.yml                   # 主配置文件
│           ├── application-druid.yml             # Druid 数据源配置
│           ├── logback.xml                       # 日志配置
│           ├── mybatis/                          # MyBatis 配置与Mapper XML
│           ├── i18n/                             # 国际化资源
│           └── vm/                               # Velocity 模板
├── sql/
│   ├── ry_20250522.sql                           # 主业务数据库脚本
│   └── quartz.sql                                # 定时任务数据库脚本
├── web2/
│   └── WEB-INF/
│       └── web.xml                               # 兼容性web.xml（Spring Boot主流不依赖此文件）
└── pom.xml                                       # Maven 构建描述文件
```

---

## 配置处理方式

- **集中式配置**：所有主要配置集中在 `resources/application.yml`，如端口、上下文、日志、Redis、Token、MyBatis、Swagger、XSS、代码生成、MongoDB等。
- **MongoDB配置示例**：
  ```yaml
  spring:
    data:
      mongodb:
        uri: mongodb://localhost:27017/mdcms
  ```
- **多环境支持**：通过 `spring.profiles.active` 激活不同环境配置（如 `application-druid.yml`）。
- **分模块配置类**：`framework/config/` 下有大量以 `Config` 结尾的 Java 配置类（如 `DruidConfig`、`MyBatisConfig`、`RedisConfig`、`MongoConfig`、`SwaggerConfig`、`SecurityConfig` 等），采用 `@Configuration` 注解，配合 `@Value`、`@ConfigurationProperties` 读取 yml 配置。
- **自定义属性**：如 `gen` 代码生成、`token`、`xss` 等，均有对应的配置类和属性映射，便于扩展和维护。
- **国际化**：`I18nConfig` 配置国际化资源路径，支持多语言切换。

---

## 组件（Component）处理

- **服务与组件注入**：各业务服务、工具、管理器等均采用 `@Service`、`@Component`、`@Repository`、`@Controller` 等 Spring 注解进行自动注入和管理。
- **安全组件**：`framework/security/` 下分为 service（如 `TokenService`、`SysLoginService`）、handle（如 `AuthenticationEntryPointImpl`）、context（如 `AuthenticationContextHolder`）、filter（如 `JwtAuthenticationTokenFilter`）等，职责清晰，便于扩展。
- **AOP与拦截器**：`aspectj`、`interceptor` 目录下为切面和拦截器组件，统一处理日志、权限、异常等横切关注点。
- **工具与核心类**：`common/core/` 下为基础工具类（如字符串处理、格式化等），`common/utils/` 下为通用工具包。
- **分层架构**：每个业务模块（如 system、monitor）均采用 Controller-Service-Mapper-Domain 分层，接口与实现分离，便于单元测试和维护。
- **VO/DTO**：各模块 domain/vo 目录下定义视图对象，隔离实体与接口返回，提升安全性和灵活性。

---

## 主要功能模块

- **common**：通用工具、常量、异常处理、XSS过滤等
- **framework**：系统配置、安全认证、AOP、数据源、定时任务、Redis、MongoDB、Web配置等
- **project**：业务模块（如 system 系统管理、monitor 系统监控、tool 工具模块等）

---

## 快速启动

1. **环境准备**
   - JDK 1.8+
   - Maven 3.6+
   - MySQL 5.7/8.0
   - Redis
   - MongoDB

2. **数据库初始化**
   - 执行 `sql/ry_20250522.sql` 和 `sql/quartz.sql` 初始化数据库（MySQL）
   - MongoDB 无需初始化脚本，启动服务即可

3. **配置修改**
   - 修改 `resources/application.yml` 和 `application-druid.yml`，配置数据库、Redis、MongoDB 等连接信息

4. **启动项目**
   ```bash
   mvn clean spring-boot:run
   ```
   或
   ```bash
   java -jar target/mdcms.jar
   ```

5. **访问系统**
   - 默认端口：`http://localhost:9200`
   - Swagger API 文档：`http://localhost:9200/api/swagger-ui/`

---

## 其他说明

- **多环境配置**：支持多环境（如 Druid 数据源），通过 `spring.profiles.active` 切换
- **安全机制**：集成 JWT Token 认证与权限控制
- **国际化**：支持多语言切换
- **MongoDB支持**：已集成 MongoDB 配置与工具类，便于文档型数据的存储与检索

---

## 结构设计亮点

- **高内聚低耦合**：各模块职责单一，便于独立开发和维护。
- **配置灵活**：支持多环境、热部署、国际化、代码生成等。
- **安全完善**：集成 JWT、权限、XSS 防护、验证码等多重安全机制。
- **易于扩展**：分层清晰，组件化设计，便于二次开发和功能扩展。
- **数据库脚本齐全**：提供完整的初始化 SQL，支持主业务和定时任务。
- **支持多种数据存储**：同时支持关系型数据库（MySQL）和文档型数据库（MongoDB）。

---

## 贡献与反馈

如有建议或问题，欢迎提交 Issue 或 PR。 