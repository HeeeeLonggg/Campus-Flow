# CampusFlow Design

## Goal

Build a campus activity and venue coordination platform that replaces manual venue booking and fragmented activity approval with a traceable workflow.

## Users and Permissions

Students browse published activities, register, check in, and view their credit record. Organizers create activities and submit venue reservations. Administrators maintain venue data, approve or reject activity requests, and review no-show violations.

## Core Workflow

1. An organizer creates an activity and selects a venue and time range.
2. The system checks the venue against approved and pending reservations with overlapping time ranges.
3. A conflict blocks submission and returns the conflicting reservation details.
4. A non-conflicting request enters `PENDING` status.
5. An administrator approves or rejects it with an audit record.
6. Once published, students can register while capacity remains.
7. A completed activity records attendance and updates credit records for no-shows.

## Data Model

`venue` stores capacity, location, equipment, status, and opening hours. `activity` stores organizer, venue, time range, capacity, approval status, and description. `venue_reservation` isolates reservation lifecycle data. `activity_registration` links students to activities and registration status. `activity_checkin` records attendance. `credit_record` is append-only and records the reason and score delta. `audit_log` records each approval decision.

## Architecture

The existing Spring Boot application provides the initial controller, service, DAO, Mapper XML, entity, and VO layering. New CampusFlow modules keep that separation. The Vue application consumes JSON APIs through its Axios wrapper and presents independent pages for venues, activities, reservations, registrations, and analytics.

## Error Handling

All write APIs validate required fields and return a consistent failure result. Reservation conflicts return a domain-specific error code and the conflicting venue/time range. Unauthorized roles receive an authorization failure before any data mutation.

## Testing

New backend business rules receive unit tests before implementation. The reservation module must prove three cases: non-overlapping reservations succeed, overlapping reservations fail, and endpoint-touching reservations succeed. Frontend pages receive focused component or request-layer tests where the existing toolchain can support them.

## Delivery Scope

The first usable release includes venue management, activity creation and approval, reservation conflict detection, and student registration. Check-in, credit records, analytics, and framework upgrades are separate follow-on milestones.
