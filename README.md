# 广知MOOC系统

> 2025 年个人毕业设计

基于 Spring Boot + Vue 的在线课程（MOOC）管理系统，支持学习者、教学者、管理员三类角色，覆盖课程展示与搜索、课程管理与发布、用户管理、课件上传与下载、评论互动、统计分析等功能。

## 技术栈

- 前端：Vue 2、Vue Router、Axios
- 后端：Spring Boot、MyBatis、PageHelper、JWT
- 数据库：MySQL

## 目录结构

```
.
├── MOOC前端/          # Vue 前端项目
├── MOOC后端/          # Spring Boot 后端项目
│   ├── config/        # application.yml（数据库与服务配置）
│   ├── SQL语句（仅展示表结构，非表数据）/
│   └── coursemag.sql  # 建库建表脚本
└── docs/
    ├── 毕业论文-基于Springboot的广知MOOC系统.docx
    └── 广知MOOC系统软件说明书.docx
```

## 快速开始

1. 安装 JDK 17+、MySQL 5.7/8.0+、Node.js 16/18。
2. 创建数据库 `coursemag`，导入 `MOOC后端/coursemag.sql`。
3. 按需修改 `MOOC后端/config/application.yml` 中的数据库连接信息。
4. 启动后端：进入 `MOOC后端`，运行 `！！！点击此次运行后端程序.bat`（端口 8081）。
5. 启动前端：进入 `MOOC前端`，运行 `！！！点击此处运行前端程序.bat`（地址 http://localhost:8080）。

默认账号：管理员 `admin` / 教师 `teacher` / 学生 `learner`，初始密码均为 `123456`。

详细安装与使用说明见 [docs/广知MOOC系统软件说明书.docx](docs/广知MOOC系统软件说明书.docx)。

---

本项目为 2025 年个人毕业设计作品，仅供学习与交流。
