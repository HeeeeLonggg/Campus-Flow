# CampusFlow

CampusFlow is a campus activity and venue coordination platform. It supports activity publishing, venue reservations, approval workflows, registration, check-in, credit records, and operational analytics.

## Current Status

This repository is in the initialization phase. The first deliverable establishes the project scope, source attribution, and development plan. Business modules will be implemented in small, independently testable commits.

## Planned Stack

- Frontend: Vue, Axios, Element UI, ECharts
- Backend: Spring Boot, Maven, MyBatis
- Data: MySQL

## Planned Roles

- Student: browse activities, register, check in, and view credit records.
- Organizer: create activities and request venues.
- Administrator: manage venues, approve activities, and review violations.

## Attribution and License

CampusFlow is a derivative work based on [Iamoldwang/spring-boot-vue](https://github.com/Iamoldwang/spring-boot-vue), released under the Apache License 2.0. The original `LICENSE` file is retained. See [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) for the source and modification record.

## Development Notes

- Do not commit `node_modules`, Maven build output, IDE settings, or local credentials.
- Use `application-local.properties` for machine-specific database and Redis credentials; it is ignored by Git.
- Each feature is implemented with tests and committed independently.

## Configuration

The repository contains no real credentials or personal data. Copy `springBootUser/src/main/resources/application-local.properties.example` to `application-local.properties`, then provide your own local database and Redis values. Production configuration is supplied through environment variables prefixed with `CAMPUSFLOW_`.
