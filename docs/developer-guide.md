# UBCA POC – Developer Guide

## Repository layout

- `backend/`: Spring Boot modular monolith foundation
- `frontend/`: React/TypeScript/Vite application
- `docs/`: requirements, architecture, UX, data, security, and gate documents
- `UBCA_Copilot_Prompt_Pack/`: preserved source prompt pack
- `docker-compose.yml`: local PostgreSQL service only

## Build targets

Backend:

```sh
export JAVA_HOME=$(/usr/libexec/java_home -v 26)
mvn -f backend/pom.xml test
mvn -f backend/pom.xml package
```

Frontend:

```sh
cd frontend
npm install
npm run build
```

## Database

The default local database is PostgreSQL 17 in Docker. Database credentials in Compose and `.env.example` are local-development placeholders. Flyway migrations live in `backend/src/main/resources/db/migration`.

The initial migration is intentionally minimal and contains no finance or general-member entities.

## Test database

Backend tests use H2 in PostgreSQL compatibility mode. Runtime configuration remains PostgreSQL. This is suitable for the smoke test, but migration and PostgreSQL-specific behavior must also be validated against local PostgreSQL before feature sign-off.

## API smoke check

Start the backend, then:

```sh
curl http://localhost:8080/api/v1/status
curl http://localhost:8080/actuator/health
```

Public status is permitted. Protected endpoints require authentication and explicit backend authorization.

## Coding boundaries

- Association/Samilani placement is association-level for this POC.
- Leadership positions are optional with at most one active holder per position/scope.
- Announcements and events are Admin-only to create/publish/edit/manage.
- Finance is deferred: do not create entities, migrations, routes, or UI in this phase.
- Do not add District/Region, family relationships, member registry, registration, full accounting, ticketing, external messaging, or native apps.

## Configuration

Copy `.env.example` to `.env` for local reference. Never commit `.env` or real secrets. Spring reads `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `ADMIN_USERNAME`, and `ADMIN_PASSWORD` with development placeholders.

## Validation policy

Report exact commands and observed results. Do not claim tests pass unless run and inspected. A successful frontend build and backend test run are currently the foundation evidence; a live PostgreSQL migration run has not yet been completed in this environment.
