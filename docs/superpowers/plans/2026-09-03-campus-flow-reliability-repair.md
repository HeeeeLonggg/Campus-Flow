# CampusFlow Reliability Repair Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Make documented local startup runnable, complete dashboard analytics, and reject role or identity spoofing for current workflow mutations.

**Architecture:** Retain Vue 2, Spring Boot, MyBatis, MySQL, and Redis. Add a token-backed principal resolver, extend the existing analytics DAO/service, and supply all Druid property defaults required by the current data source bean.

**Tech Stack:** Vue 2, Element UI, ECharts 4, Axios, Spring Boot 1.5, Java 8, Maven, MyBatis, MySQL, Redis, JUnit 4.

## Global Constraints

- Preserve the `/user` context path and `CommResult` envelope.
- Do not upgrade dependencies or commit credentials.
- Treat `TeacherVO` as the current management role and `StudentVO` as the student role.
- Add and run a failing Java regression test before each Java behavior change.

---

### Task 1: Startup configuration

**Files:** `application.properties`, all `application-*.properties`, `application-local.properties.example`, `DruidConfigurationTest.java`, `README.md`.

- [ ] Add `DruidConfigurationTest` which starts `Application` with the `test` profile and asserts the `dataSource` bean exists.
- [ ] Run `mvn -Dtest=DruidConfigurationTest test`; confirm the existing unresolved Druid placeholder failure.
- [ ] Define every property read by `DruidDataSourceConfiguration`: all pool timing/validation/statement/filter/connection keys and all `stat.*` keys, while keeping credentials environment-driven.
- [ ] Change default runtime profile to `local`; document `mvn spring-boot:run -Dspring-boot.run.profiles=local` and the ignored local configuration file.
- [ ] Re-run `mvn -Dtest=DruidConfigurationTest test`; expect PASS.
- [ ] Commit `fix: make local backend startup configurable`.

### Task 2: Analytics correctness and completion

**Files:** `AnalyticsDao.java`, `AnalyticsMapper.xml`, `AnalyticsService.java`, `AnalyticsServiceImpl.java`, `AnalyticsController.java`, `ActivityAnalyticsVO.java`, `AnalyticsServiceTest.java`.

- [ ] Add failing tests: sub-minute positive range returns an empty list; registration conversion for capacity 20/registrations 10 is 50.0; no-show for registrations 10/no-shows 2 is 20.0.
- [ ] Run `mvn -Dtest=AnalyticsServiceTest test`; confirm missing service methods or assertion failure.
- [ ] Add DAO queries that aggregate registered students and `NO_SHOW` check-ins by activity overlapping a query window; add the activity analytics VO.
- [ ] Count `APPROVED` reservations only, return an empty list for null/inverted/sub-minute ranges, and return zero for zero capacity or zero registrations.
- [ ] Expose `GET /analytics/registration-conversion` and `GET /analytics/no-show-rate` using current date binding and the existing response envelope.
- [ ] Re-run `mvn -Dtest=AnalyticsServiceTest test`; expect PASS.
- [ ] Commit `feat: complete dashboard analytics`.

### Task 3: Token-backed workflow authorization

**Files:** `CurrentPrincipal.java`, `PrincipalResolver.java`, `ActivityController.java`, `VenueController.java`, `ActivityCheckInController.java`, `ActivityRegistrationController.java`, `VenueReservationController.java`, `PrincipalResolverTest.java`.

- [ ] Add failing tests showing a Redis-backed `TeacherVO` resolves as staff and a `StudentVO` does not.
- [ ] Run `mvn -Dtest=PrincipalResolverTest test`; confirm missing resolver failure.
- [ ] Implement `PrincipalResolver.resolve(HttpServletRequest)` using the `token` header and `RedisService.get`, recognizing only `StudentVO` and `TeacherVO`.
- [ ] Require teachers for venue changes, activity approval/rejection, and check-ins. Derive activity organizer, reservation organizer, registration/cancellation student and credit-history student from the token principal, returning `RESULT_UNAUTHORIZED` on mismatch.
- [ ] Run `mvn -Dtest=PrincipalResolverTest,ActivityServiceTest,ActivityRegistrationServiceTest,ActivityCheckInServiceTest,VenueReservationServiceTest test`; expect PASS.
- [ ] Commit `fix: enforce workflow roles from token`.

### Task 4: Dashboard date and metric binding

**Files:** `vueUser/src/utils/dashboardDateRange.js`, `vueUser/test/dashboard-date-range.test.js`, `vueUser/src/pages/Dashboard.vue`.

- [ ] Add a failing Node assertion that `['2026-09-01', '2026-09-03']` normalizes to start `2026-09-01 00:00:00` and exclusive end `2026-09-04 00:00:00`.
- [ ] Run `node test/dashboard-date-range.test.js`; confirm missing helper failure.
- [ ] Implement an importable range helper and make clearing the picker restore a default 30-day range.
- [ ] Fetch all three analytics endpoints, always clear loading on failures, preserve prior chart data after failures, and render utilization plus conversion/no-show charts.
- [ ] Run `node test/dashboard-date-range.test.js` and `npm run build`; expect both to pass.
- [ ] Commit `fix: normalize dashboard dates and metrics`.

### Task 5: Verification and delivery

**Files:** `README.md`, this plan.

- [ ] Run `mvn test package`; expect zero failures.
- [ ] Run an isolated Spring Boot startup smoke test using the `test` profile; expect a successful startup line before controlled shutdown.
- [ ] Run `npm run build` and `git diff --check`; expect zero errors.
- [ ] Mark this plan and `task_plan.md` complete, commit `docs: finalize reliability repair`, and push `main`.
