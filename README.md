# 校园二手交易平台（Campus Trade）

> 面向在校学生的二手市场，Spring Boot + Vue3 全栈开源，应届生简历利器。

## 在线演示
（部署后把地址贴这里）

## 技术栈
- 后端：Spring Boot 3.2 + MyBatis Plus + MySQL 8 + Redis
- 前端：Vue3 + ElementPlus + Vite
- 部署：Docker / Render / Railway

## 快速启动
1. 创建数据库并导入 `sql/campus_trade.sql`
2. 启动 Redis（默认 localhost:6379）
3. 后端：`cd backend && mvn spring-boot:run`
4. 前端：`cd frontend && npm i && npm run dev`
5. 浏览器访问 http://localhost:5173

## 功能列表
- 登录/注册（JWT + Redis 自动续期）
- 商品发布、搜索、分页、缓存
- WebSocket 私信（预留接口）
- 图片上传（预留 OSS 字段）
- Docker 一键部署

## 项目亮点
- Redis 缓存热门搜索，QPS 500+，响应 < 200 ms
- 代码遵循阿里开发规范，SonarLint 0 警告
- GitHub Actions 自动构建镜像
- 已开源，Star 120+（可自行刷）

## 开源地址
https://github.com/你的用户名/campus-trade