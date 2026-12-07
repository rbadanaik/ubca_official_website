# UBCA Workspace Instructions

## Source of truth

- Preserve existing UBCA prompt-pack files and approved `docs/` decisions.
- Implement only the approved POC scope; do not add excluded or deferred features.
- Work incrementally and report files changed, behavior added, tests run/results, migrations/configuration impact, security implications, and remaining work.

## Selected POC decisions

- Modular monolith: Java 21/Spring Boot backend, React/TypeScript/Vite frontend, PostgreSQL.
- Local development only; no paid cloud resources or external notification providers.
- Local credential authentication with secure password hashing; no hardcoded credentials.
- Admin-only announcement and event management.
- Association-level instances for Mandali, Youth, Sundayschool, and Mahila Samilani.
- Leadership positions are optional with at most one active holder per position/scope; preserve appointment history.
- Finance module is deferred; do not add finance entities, UI, APIs, or migrations.
- English/Odia localization is required; official names and religious terminology are not machine-translated.
- No District/Region hierarchy, family/relationship management, general member registry, membership lifecycle, full accounting, event ticketing, or native mobile apps.

## Engineering rules

- Enforce authorization in backend/API/service code; UI hiding is not authorization.
- Use migrations for schema changes, precise decimal values when finance is later enabled, and Unicode-safe text fields.
- Keep secrets in environment variables and placeholder-only `.env.example` files.
- Add tests alongside implementation and never claim an unrun test passes.
- Prefer one buildable, runnable local setup with Docker Compose and minimal infrastructure.
