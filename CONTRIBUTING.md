# 贡献指南

感谢你对 **MDCMS** 的兴趣！我们欢迎任何形式的贡献，包括但不限于报告缺陷、改进文档、提交新特性或修复 Bug。本指南旨在帮助你快速地为项目做出贡献。

## 目录

- [贡献指南](#贡献指南)
  - [目录](#目录)
  - [前置条件](#前置条件)
    - [后端服务 (server)](#后端服务-server)
    - [管理后台 (admin) 和 编辑器 (md)](#管理后台-admin-和-编辑器-md)
  - [快速开始](#快速开始)
    - [后端服务 (server)](#后端服务-server-1)
    - [管理后台 (admin) 和 编辑器 (md)](#管理后台-admin-和-编辑器-md-1)
  - [开发流程](#开发流程)
  - [代码规范](#代码规范)
    - [后端服务 (server)](#后端服务-server-2)
    - [管理后台 (admin) 和 编辑器 (md)](#管理后台-admin-和-编辑器-md-2)
  - [提交规范](#提交规范)
    - [Branch 命名](#branch-命名)
    - [Pull Request 标题](#pull-request-标题)
  - [Pull Request 流程](#pull-request-流程)
  - [Issue 报告](#issue-报告)
  - [行为准则](#行为准则)
  - [沟通渠道](#沟通渠道)

## 前置条件

根据不同模块，需要准备相应的环境：

### 后端服务 (server)
- **JDK 17+**
- **Maven 3.8.5+**
- **MySQL 8.0**
- **Redis**

### 管理后台 (admin) 和 编辑器 (md)
- **Node.js ≥ 20**

## 快速开始

根据不同模块，快速开始步骤略有不同：

### 后端服务 (server)

```bash
# 1. Fork 本仓库并克隆
git clone https://github.com/DavisYao88/mdcms.git
cd mdcms

# 2. 配置上游仓库
git remote add upstream https://github.com/DavisYao88/mdcms.git

# 3. 初始化数据库：执行 `server/sql/script.sql` 和 `server/sql/data.sql`
# 4. 修改配置：编辑 `server/src/main/resources/application.yml`

# 5. 启动服务：在 `server` 目录下运行
mvn clean spring-boot:run -Dspring.profiles.active=druid,dev
```

### 管理后台 (admin) 和 编辑器 (md)

```bash
# 1. Fork 本仓库并克隆
git clone https://github.com/DavisYao88/mdcms.git
cd mdcms

# 2. 配置上游仓库
git remote add upstream https://github.com/DavisYao88/mdcms.git

# 3. 安装依赖：在 `admin` 或 `md` 目录下运行
npm install

# 4. 启动开发服务器：运行
npm run dev  # admin 模块
# 或
npm start    # md 模块
```

## 开发流程

1. 从 `main` 分支拉取最新代码：

   ```bash
   git checkout main
   git pull upstream main
   ```

2. 基于 `main` 创建功能分支：

   ```bash
   git checkout -b feat/awesome-feature
   ```

3. 编码 & 编写/更新测试。
4. 运行检查：

   ```bash
   # 对于后端服务 (server)
   mvn clean install  # Maven 构建和测试
   
   # 对于管理后台 (admin) 和 编辑器 (md)
   npm run lint        # ESLint + Prettier
   npm run type-check  # TypeScript 类型检查
   npm run build       # 产物验证
   ```

5. 提交并推送：

   ```bash
   git add .
   git commit -m "feat: awesome feature"
   git push origin feat/awesome-feature
   ```

6. 在 GitHub 页面发起 **Pull Request**。

## 代码规范

根据不同模块，代码规范略有不同：

### 后端服务 (server)
- 遵循 Java 编码规范
- 使用 Maven 进行构建和测试
- 所有提交必须通过 `mvn clean install` 检查，无警告、无错误。

### 管理后台 (admin) 和 编辑器 (md)
- 遵循项目自带的 **ESLint**、**Prettier** 与 **Stylelint** 配置。
- 所有提交必须通过 `npm run lint` 检查，无警告、无错误。
- 推荐在 IDE 中启用 **ESLint** 与 **Prettier** 自动修复。

## 提交规范

| 类型     | 说明                       |
| -------- | -------------------------- |
| feat     | 新功能                     |
| fix      | Bug 修复                   |
| docs     | 文档变更                   |
| style    | 代码格式（不影响逻辑）     |
| refactor | 重构（非修复亦非新增功能） |
| perf     | 性能优化                   |
| test     | 测试相关                   |
| build    | 构建系统或依赖变动         |
| chore    | 其他辅助变动               |

### Branch 命名

```
feat/<简要描述>
fix/<简要描述>
docs/<简要描述>
```

### Pull Request 标题

保持与首条 commit message 一致，建议附带影响范围（Scope）与简要描述，例如：

```
feat(editor): 支持自定义快捷键
```

## Pull Request 流程

1. **描述清晰**：在 PR 模板中说明变更动机、相关 Issue、实现方案及影响范围。
2. **保持小而聚焦**：一个 PR 只做一件事，方便审阅。
3. **确保测试**：新增/变更功能需自测，确保没问题。
4. **更新文档**：公共 API 或行为变更必须同步更新文档。
5. **CI 通过**：PR 必须通过所有 CI 检查（类型、lint、单测、构建）。
6. **等待审核**：维护者会在 1～3 个工作日内回复。请耐心等待并根据建议进行修订。

## Issue 报告

- 先 **搜索** 已有 Issue，避免重复。
- 提供 **可复现仓库 / 代码片段 / 截图 / 终端输出**。
- 说明 **期望行为** 与 **实际行为**。
- 指明 **运行环境**（操作系统、浏览器、Node 版本等）。
- Bug 标签由维护者分配，请勿自行指定。

## 行为准则

我们遵循 [Contributor Covenant](https://www.contributor-covenant.org/) v2.1。
任何违反行为准则的行为都可能导致暂时或永久的禁言、封号。请保持友善。

## 沟通渠道

- **Issues**：仅限缺陷反馈和功能需求

---

❤️ 感谢每一位贡献者！让我们一起让 **MDCMS** 变得更好。
