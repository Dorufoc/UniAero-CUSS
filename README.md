# UniAero-CUSS

民航值机终端（Common Use Self Service）项目骨架。四个子模块：

| 目录 | 角色 | 技术栈 | 默认端口 |
|---|---|---|---|
| [terminal-frontend](./terminal-frontend) | 终端操作界面（值机员/旅客用） | Vue 3 + Vite + Element Plus | 5173 |
| [terminal-backend](./terminal-backend) | 终端本地小后端：对接外设（身份证读卡器、登机牌打印机等）+ 转发到总服务器 | Spring Boot 2.7 (JDK 8) | 8081 |
| [central-server](./central-server) | 总服务器后端：统一航班、旅客、座位、登机口数据 | Spring Boot 2.7 (JDK 8) | 8080 |
| [ops-frontend](./ops-frontend) | 运维前端：总服务器 + 各终端机的监控/管理界面 | Vue 3 + Vite + Element Plus | 5174 |

## 启动顺序

1. **MySQL**：先建两个库 `uniaero_central`、`uniaero_terminal`，然后改各模块 `application.yml` 里的 `spring.datasource.password`。
2. **central-server**：`cd central-server && mvn spring-boot:run`
3. **terminal-backend**：`cd terminal-backend && mvn spring-boot:run`
4. **terminal-frontend**：`cd terminal-frontend && npm install && npm run dev`，浏览器打开 http://localhost:5173
5. **ops-frontend**：`cd ops-frontend && npm install && npm run dev`，浏览器打开 http://localhost:5174

## 调用链路

```
[Vue 终端前端 :5173] --/api/checkin--> [terminal-backend :8081] --/api/checkin--> [central-server :8080]
                                          |
                                          +-- 调用本机外设（TODO 扩展点）

[Vue 运维前端 :5174] --/api/*-------------> [central-server :8080]
                   \--/terminal-api/*--> [terminal-backend :8081]（远程查看终端状态）
```

两个 Vite 前端都已配置 `/api` 代理，开发期无需关心跨域；后端也开了 CORS 放行对应端口。
