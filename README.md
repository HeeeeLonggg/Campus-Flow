# CampusFlow

> 校园活动与场地协同平台

**作者与维护者：HeeeeLonggg**

CampusFlow 是一个面向校园活动场景的全栈管理系统。它将场地管理、活动审批、预约冲突检测、学生报名、签到与信用分记录串成一个完整的业务流程。

## 已实现功能

- 场地新增、查询、启用与停用
- 活动创建、审批和审计日志
- 场地预约与时间段冲突检测
- 学生报名、容量限制和重复报名拦截
- 活动签到、缺席记录和信用分扣减
- Dashboard 场地利用率、报名转化率与缺席率统计

## 技术栈

- 前端：Vue 2、Axios、Element UI、ECharts
- 后端：Spring Boot、Maven、MyBatis
- 数据库：MySQL

## 角色设计

- 学生：浏览活动、报名、预约场地和查看信用记录
- 组织者：创建活动、提交场地预约
- 管理员：维护场地、审批活动、处理签到与违规记录

## Development Notes

- Do not commit `node_modules`, Maven build output, IDE settings, or local credentials.
- Use `application-local.properties` for machine-specific database and Redis credentials; it is ignored by Git.
- Each feature is implemented with tests and committed independently.

## Configuration

The repository contains no real credentials or personal data. Copy `springBootUser/src/main/resources/application-local.properties.example` to `application-local.properties`, then provide your own local database and Redis values. Production configuration is supplied through environment variables prefixed with `CAMPUSFLOW_`.

## Local Run

1. Create a MySQL database named `campus_flow` and run `springBootUser/db/campus_flow_schema.sql`.
2. Copy `springBootUser/src/main/resources/application-local.properties.example` to `application-local.properties` and fill in your local MySQL and Redis settings.
3. Start the backend from `springBootUser` with `mvn spring-boot:run -Dspring-boot.run.profiles=local`.
4. Start the Vue development server from `vueUser` with `npm install` followed by `npm run dev`.
5. Open the URL printed by the Vue development server and sign in with a local account from your database.

The backend API context path is `/user`; the default development frontend target is `http://localhost:8088/user`.

## Analytics API

- `GET /user/analytics/venue-utilization` returns approved reservation minutes and utilization by venue.
- `GET /user/analytics/registration-conversion` returns registered students divided by each approved activity capacity.
- `GET /user/analytics/no-show-rate` returns no-show students divided by registered students.

All three endpoints accept `startTime` and `endTime` in `yyyy-MM-dd HH:mm:ss` format. The dashboard treats the selected end date as inclusive and sends the following day as the exclusive upper bound.

## Open Source Notice

This project includes code derived from an Apache-2.0 licensed upstream project. The required license and attribution are retained in [LICENSE](LICENSE) and [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).
