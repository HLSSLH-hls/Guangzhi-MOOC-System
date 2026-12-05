# 广知MOOC系统

> 2025 年个人毕业设计 · 基于 Spring Boot + Vue 的前后端分离在线课程平台

广知MOOC系统是一个面向中小型教育机构与个人教学者的在线课程平台。系统同时吸收 **xMOOC** 的结构化课程组织方式与 **cMOOC** 的社区化互动理念，支持管理员、教学者、学习者三类角色，覆盖课程创建、章节编排、课件管理、审核发布、课程学习、互动反馈与数据可视化等完整流程。

## 界面预览

<table>
  <tr>
    <td width="50%"><img src="docs/screenshots/course-square.png" alt="课程广场"><br><sub>课程广场：搜索、分类/版本筛选与排序</sub></td>
    <td width="50%"><img src="docs/screenshots/learner-course.png" alt="学习者课程页"><br><sub>学习者课程页：点赞、收藏与评分</sub></td>
  </tr>
  <tr>
    <td><img src="docs/screenshots/course-chapter-edit.png" alt="章节编辑"><br><sub>教学者：课程章节结构编辑</sub></td>
    <td><img src="docs/screenshots/chapter-import.png" alt="章节导入"><br><sub>从 PDF / Markdown 目录导入章节结构</sub></td>
  </tr>
  <tr>
    <td><img src="docs/screenshots/courseware-edit.png" alt="课件编辑"><br><sub>富文本课件编辑</sub></td>
    <td><img src="docs/screenshots/course-review.png" alt="课程审核"><br><sub>管理员：课程审核与发布</sub></td>
  </tr>
  <tr>
    <td><img src="docs/screenshots/teacher-dashboard.png" alt="教学者看板"><br><sub>教学者个人数据看板</sub></td>
    <td><img src="docs/screenshots/course-dashboard.png" alt="课程看板"><br><sub>单课程数据看板：评分与课件分布</sub></td>
  </tr>
  <tr>
    <td><img src="docs/screenshots/platform-dashboard.png" alt="平台看板"><br><sub>平台数据看板：课程分类权重</sub></td>
    <td><img src="docs/screenshots/course-package.png" alt="课程包下载"><br><sub>课程包导出，支持离线使用</sub></td>
  </tr>
</table>

## 功能特性

### 学习者

- **课程广场**：关键词搜索，按学科分类、课程版本过滤，支持按评分等维度排序与分页。
- **课程浏览**：章节树导航，在线查看 PDF、视频、音频等课件并下载其他格式文件，支持富文本课件阅读。
- **课程互动**：对课程点赞、收藏、评分。
- **个人中心**：查看点赞、收藏、评分与浏览记录，管理个人文件资源。
- **课程包下载**：将课程完整导出到本地，便于离线学习。
- **个人数据看板**：查看与自己相关的学习与互动数据。

### 教学者

- **课程管理**：创建课程、维护课程基本信息、提交管理员审核、跟踪发布状态。
- **章节结构编辑**：自定义多级章节树，并维护章节与课件的对应关系。
- **目录结构导入**：上传 **PDF** 时读取其内嵌目录（Outline），上传 **Markdown** 时按 `#` 层级解析，自动生成课程章节结构，减少手工录入。
- **课件管理**：上传课件文件（服务端通过 Apache Tika 识别 MIME 类型）、编写富文本课件、将课件挂载到指定章节。
- **课程数据看板**：查看浏览、点赞、收藏趋势，课程评分分布，以及课件类型占比。
- **课程包导出**：将课程内容打包导出，便于备份与离线分发。

### 管理员

- **用户管理**：查询、新增、编辑、删除（软删除）、批量导出与全量导出。
- **学科分类管理**：维护平台课程分类体系。
- **课程管理**：查询课程、查看详情、删除、导出；对待审核课程进行通过/驳回，对已发布课程进行下架/上架，待审核课程自动置顶。
- **平台数据看板**：统计用户、课程与互动数据，并以图表形式展示。

### 通用能力

- JWT 登录鉴权、统一响应结构、全局异常处理。
- 个人文件系统：文件夹树、文件上传、在线预览、下载与删除。
- 用户行为历史记录。
- 用户数据 Excel 导入导出。

## 与常见 MOOC 平台的差异

1. **章节结构可以直接“导入”**：多数平台要求教师逐个手工添加章节，本系统支持从教师已有的 PDF 讲义目录或 Markdown 大纲一键生成章节树，显著降低课程搭建成本。
2. **把课程当作内容来运营**：引入点赞、收藏、评分等类内容社区的反馈机制，让优质课程获得自然曝光，呼应 cMOOC 强调的社区化学习。
3. **双层数据看板**：既有个人中心/平台的全局统计，也有单个课程维度的趋势与分布可视化，帮助教师和管理员基于数据做决策。
4. **课程版本化管理**：一门课程可包含多个版本，章节、课件与学习行为都围绕版本组织，便于课程持续迭代而不破坏历史数据。
5. **课程包导出与离线使用**：课程可以整体导出为课程包，适合网络条件有限或需要归档的场景。
6. **内置个人文件系统**：课件与个人资料通过文件夹树组织，而不是简单的附件列表。
7. **轻量单体架构**：前后端分离但整体保持单体部署，适合中小型机构和个人教学者低成本落地。

## 技术栈

| 层次 | 技术 |
| --- | --- |
| 前端 | Vue 2、Vue Router、Axios、Element UI、ECharts、wangEditor、highlight.js |
| 后端 | Java 17、Spring Boot 3.2、MyBatis、PageHelper、JWT（java-jwt） |
| 文件处理 | Apache Tika、Apache POI、PDFBox、Hutool |
| 数据库 | MySQL 5.7 / 8.0 |

## 系统架构

- 前后端分离：Vue 单页应用通过 RESTful API 与后端通信。
- 后端采用经典三层结构：`controller`（接口层）→ `service`（业务层）→ `dao` + MyBatis XML（数据访问层）。
- 使用 JWT 在请求头中传递登录凭证，拦截器统一校验。
- 数据库共 8 张核心表：用户、课程、课程版本、学科分类、章节、课件、文件、用户-课程行为关系，按第三范式设计并通过关联表解耦。

## 目录结构

```
.
├── MOOC前端/                     # Vue 前端项目
│   ├── src/
│   │   ├── views/                # 页面（课程编辑、浏览、管理后台等）
│   │   ├── components/           # 通用组件
│   │   ├── router/               # 路由配置
│   │   └── utils/                # Axios 封装等
│   └── package.json
├── MOOC后端/                     # Spring Boot 后端项目
│   ├── src/main/java/            # controller / service / dao / entity / dtos / utils
│   ├── src/main/resources/       # application.yml、MyBatis Mapper XML
│   ├── config/                   # 可编辑的运行配置
│   ├── SQL语句（仅展示表结构，非表数据）/
│   └── coursemag.sql             # 建库建表脚本
└── docs/
    ├── screenshots/              # 界面截图
    ├── 毕业论文-基于Springboot的广知MOOC系统.docx
    └── 广知MOOC系统软件说明书.docx
```

## 快速开始

### 环境要求

- JDK 17 及以上
- MySQL 5.7 / 8.0 及以上
- Node.js 16.x / 18.x

### 启动步骤

1. 创建数据库 `coursemag`，并导入 `MOOC后端/coursemag.sql`。
2. 如需修改数据库连接，编辑 `MOOC后端/config/application.yml`。
3. 启动后端：进入 `MOOC后端`，双击 `！！！点击此次运行后端程序.bat`，服务监听 `http://localhost:8081`。
4. 启动前端：进入 `MOOC前端`，双击 `！！！点击此处运行前端程序.bat`，默认访问 `http://localhost:8080`。

> 后端端口需保持 8081，前端请求地址在 `MOOC前端/src/utils/request.js` 中配置。

### 默认账号

| 角色 | 用户名 | 密码 |
| --- | --- | --- |
| 管理员 | `admin` | `123456` |
| 教师 | `teacher` | `123456` |
| 学生 | `learner` | `123456` |

## 项目文档

- [毕业论文-基于Springboot的广知MOOC系统.docx](docs/毕业论文-基于Springboot的广知MOOC系统.docx)
- [广知MOOC系统软件说明书.docx](docs/广知MOOC系统软件说明书.docx)

## 未来规划

- **社区互动**：补充评论、消息通知与订阅机制，进一步贴近 cMOOC 的社区化学习形态。
- **安全与权限**：引入密码加密存储、接口级角色权限控制、完善前端路由守卫与资源归属校验。
- **测试与性能**：建立自动化测试与持续集成，补充并发场景下的性能与压力测试。
- **智能化**：接入大语言模型作为智能助教与课程生成工具，结合学习行为做个性化推荐与学习路径规划。
- **认知负荷适配**：通过学习时长监控、界面与路径优化，降低学习负担。
- **游戏化激励**：设计类似“科技树”的课程进阶与成就体系，引导学习者循序渐进。
- **架构演进**：引入对象存储与专用文件服务；按用户认证、课程管理、行为分析、推荐、社区等维度拆分微服务，通过 REST API 或消息队列协作。

## 说明

本项目为 2025 年个人毕业设计作品，仅供学习与交流使用。
