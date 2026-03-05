# 莞香种植管理系统（程序初始化版本）

本次基于技术文档完成了第一版可运行程序骨架：

- 后端：Spring Boot + MyBatis-Plus（10 个核心业务表的通用 CRUD API）
- 前端：Vue3 + Element Plus（主页 + 二级菜单 + 10 个模块的通用 CRUD 页面）
- 数据库：MySQL 初始化脚本

## 目录结构

- `backend/`：后端服务
- `frontend/`：前端项目
- `sql/init.sql`：数据库建表脚本
- `docs/莞香种植管理系统技术文档.md`：技术文档

## 快速启动

### 1. 初始化数据库

执行 `sql/init.sql`。

### 2. 启动后端

```bash
cd backend
mvn spring-boot:run
```

### 3. 启动前端

```bash
cd frontend
npm install
npm run dev
```

前端默认端口 `5173`，后端默认端口 `8080`，已配置 `/api` 代理。
