# CampusFlow Reliability Repair Design

## Goal

Make the documented local startup path runnable, close the known dashboard
analytics gaps, and enforce server-side role authorization for privileged
operations without changing the existing Vue 2, Spring Boot, MyBatis, MySQL,
or Redis architecture.

## Scope

### Startup and configuration

- Define every Druid and Druid-stat property consumed by
  `DruidDataSourceConfiguration` in the shared runtime configuration.
- Make `application-local.properties` an explicit, usable local profile and
  update the README command to activate it.
- Add a Spring context startup test that proves configuration binding succeeds
  without connecting to a real external database.

### Dashboard analytics

- Keep the current venue utilization endpoint and reject query windows shorter
  than one minute rather than calculating a non-finite rate.
- Add registration-conversion and no-show-rate series based on the existing
  activity, registration, and check-in tables.
- Treat a selected date range as inclusive calendar days in the frontend: the
  request start is the first selected day at midnight and the request end is
  the day after the selected end date at midnight.
- Restore the default 30-day range when the date picker is cleared.
- Render all three metrics in the existing dashboard using ECharts.

### Authorization

- Resolve the signed-in principal from the Redis token in the request header.
- Add a small authorization helper used by mutation controllers.
- Only teachers or administrators may maintain venues, approve activities, and
  record check-ins. Student-owned operations derive student and organizer IDs
  from the authenticated principal instead of accepting an arbitrary identity
  from request input.
- Unauthorized requests return the existing unauthorized result code; identity
  values supplied by clients do not override the token principal.

## Data and API Behavior

- Venue utilization counts only `APPROVED` reservations. Its rate is reserved
  minutes divided by the requested time window, rounded to one decimal place.
- Registration conversion is registered students divided by activity capacity;
  activities with no positive capacity return a zero rate.
- No-show rate is registered students without a corresponding check-in divided
  by registered students; activities with no registrations return a zero rate.
- Analytics endpoint dates use `yyyy-MM-dd HH:mm:ss` and return an existing
  `CommResult` envelope.

## Error Handling

- Invalid, empty, or sub-minute analytics windows return a normal empty
  response instead of division by zero.
- Frontend request failures clear loading state and show an Element UI error
  notification while preserving the last successfully rendered chart.
- Role and identity mismatches fail before mutating the database.

## Tests and Acceptance

- Regression tests cover sub-minute analytics input, utilization calculation,
  conversion calculation, no-show calculation, and role/identity guards.
- A Spring context test verifies all required Druid configuration keys resolve.
- Frontend unit-level helper tests cover date normalization; the production
  build must succeed.
- Final verification runs Maven tests and package, a local Spring Boot startup
  smoke test using a non-production profile, the Vue production build, and
  `git diff --check`.

## Non-goals

- No framework upgrade, database-engine replacement, or production deployment.
- No attempt to solve every historical vulnerability in the legacy dependency
  tree during this focused repair.
