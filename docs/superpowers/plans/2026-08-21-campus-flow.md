# CampusFlow Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Deliver a Vue and Spring Boot campus activity and venue coordination platform in independently testable increments.

**Architecture:** Keep the existing backend layers of controller, service, DAO, Mapper XML, entity, and VO while creating CampusFlow-specific modules. The Vue application calls JSON APIs with Axios and keeps each workflow in a focused page. Reservation validation is owned by the backend service so every client receives the same result.

**Tech Stack:** Vue 2, Axios, Element UI, ECharts, Spring Boot 1.5, Maven, MyBatis, MySQL.

## Global Constraints

- Retain the upstream Apache-2.0 `LICENSE` and source attribution.
- Do not commit local database, Redis, or API credentials.
- Write a failing automated test before every production behavior change.
- Commit every independently verifiable feature.

---

### Task 1: Initialize CampusFlow Repository

**Files:**
- Modify: `.gitignore`, `README.md`
- Create: `THIRD_PARTY_NOTICES.md`, `docs/superpowers/specs/2026-08-21-campus-flow-design.md`

- [x] Add source attribution, design documentation, and repository ignore rules.
- [ ] Verify `git diff --check` reports no whitespace errors.
- [ ] Commit with `chore: initialize CampusFlow project`.

### Task 2: Venue Management

**Files:**
- Create: `springBootUser/src/main/java/com/wwhy/entity/VenueEntity.java`
- Create: `springBootUser/src/main/java/com/wwhy/dao/VenueDao.java`
- Create: `springBootUser/src/main/java/com/wwhy/dao/mapper/VenueMapper.xml`
- Create: `springBootUser/src/main/java/com/wwhy/service/VenueService.java`
- Create: `springBootUser/src/main/java/com/wwhy/service/impl/VenueServiceImpl.java`
- Create: `springBootUser/src/main/java/com/wwhy/controller/VenueController.java`
- Create: `vueUser/src/pages/Venue.vue`

**Interfaces:**
- Produces: `POST /venue/save`, `GET /venue/list`, `PUT /venue/{id}/status`.

- [ ] Write service tests showing an active venue is returned by a list query and a disabled venue cannot be reserved.
- [ ] Run the tests and verify the missing Venue service fails.
- [ ] Implement entity, mapper, service, controller, SQL migration, and Vue management page.
- [ ] Run backend tests and the Vue production build.
- [ ] Commit with `feat: add venue management`.

### Task 3: Activity Creation and Approval

**Files:**
- Create: `springBootUser/src/main/java/com/wwhy/entity/ActivityEntity.java`
- Create: `springBootUser/src/main/java/com/wwhy/entity/AuditLogEntity.java`
- Create matching DAO, Mapper XML, service, and controller files.
- Create: `vueUser/src/pages/Activity.vue`
- Create: `vueUser/src/pages/ActivityApproval.vue`

**Interfaces:**
- Consumes: active venues from `VenueService`.
- Produces: `POST /activity`, `POST /activity/{id}/approve`, `POST /activity/{id}/reject`.

- [ ] Write a failing test that a newly created activity is `PENDING`.
- [ ] Write a failing test that approval sets `APPROVED` and stores one audit log entry.
- [ ] Implement the minimal activity and audit workflow.
- [ ] Run backend tests and Vue build.
- [ ] Commit with `feat: add activity approval workflow`.

### Task 4: Reservation Conflict Detection

**Files:**
- Create: `springBootUser/src/main/java/com/wwhy/entity/VenueReservationEntity.java`
- Create matching DAO, Mapper XML, service, controller, and SQL migration files.
- Create: `vueUser/src/pages/Reservation.vue`
- Test: `springBootUser/src/test/java/com/wwhy/service/VenueReservationServiceTest.java`

**Interfaces:**
- Consumes: `venueId`, `startTime`, `endTime`, organizer ID.
- Produces: `ReservationValidationResult` with `available`, `conflictingReservationId`, and `message`.

- [ ] Write a failing test that `09:00-10:00` and `09:30-10:30` for one venue conflict.
- [ ] Write a failing test that `09:00-10:00` and `10:00-11:00` do not conflict.
- [ ] Implement the query predicate `existing.start_time < requestedEnd AND existing.end_time > requestedStart` for active reservation statuses.
- [ ] Run the reservation test class and the complete backend test suite.
- [ ] Commit with `feat: add reservation conflict detection`.

### Task 5: Student Registration

**Files:**
- Create: `springBootUser/src/main/java/com/wwhy/entity/ActivityRegistrationEntity.java`
- Create matching DAO, Mapper XML, service, controller, and SQL migration files.
- Create: `vueUser/src/pages/Registration.vue`

**Interfaces:**
- Consumes: approved activity ID, student ID, capacity.
- Produces: `POST /activity/{id}/registrations` and `DELETE /activity/{id}/registrations/me`.

- [ ] Write a failing test that registration fails when capacity is reached.
- [ ] Write a failing test that duplicate registration by the same student fails.
- [ ] Implement registration atomically and return remaining capacity.
- [ ] Run backend tests and Vue build.
- [ ] Commit with `feat: add activity registration`.

### Task 6: Check-In and Credit Records

**Files:**
- Create: check-in and credit entity, DAO, Mapper XML, service, controller, SQL migration, and Vue pages.

**Interfaces:**
- Consumes: completed activity and registration status.
- Produces: `POST /activity/{id}/check-ins` and read-only student credit history.

- [ ] Write a failing test that a no-show creates exactly one negative credit record.
- [ ] Implement idempotent check-in and credit recording.
- [ ] Run backend tests and Vue build.
- [ ] Commit with `feat: add check-in and credit records`.

### Task 7: Analytics and Project Delivery

**Files:**
- Create: analytics query service and dashboard data endpoint.
- Modify: `vueUser/src/pages/Dashboard.vue`, `README.md`.

**Interfaces:**
- Produces: venue utilization, activity registration conversion, and no-show rate series.

- [ ] Write a failing test for venue utilization aggregation over a known time period.
- [ ] Implement aggregate queries and ECharts dashboard data binding.
- [ ] Run backend tests, Maven package, and Vue build.
- [ ] Add setup instructions, screenshots, and API documentation links to the README.
- [ ] Commit with `feat: add dashboard analytics` and `docs: complete project guide`.
