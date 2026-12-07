# ADR-001: Technology Stack

- **Status:** APPROVED by user for initial local-only POC
- **Date:** 2026-11-30
- **Decision owners:** UBCA project owner / designated technical maintainer (to confirm)
- **Approval:** User selected Java 21 + Spring Boot, React/TypeScript, PostgreSQL, local credentials, and local-only/no-cost deployment on 2026-11-30.

## Context

The POC needs a responsive bilingual web application, server-enforced role/scope authorization, relational organizational and appointment history, basic monthly finance records, auditability, and reports. The project repository currently contains no application source, build files, tests, or evidence of team-wide language proficiency. A Java 21 development environment is visible, but that does not establish a team preference.

## Options evaluated

1. **Java 21 + Spring Boot backend, React + TypeScript frontend, PostgreSQL.** Mature modular server framework, strong validation/testing/security ecosystem, relational support, and broad deployment choices. Potentially greater learning/setup overhead if maintainers lack Java experience.
2. **TypeScript + NestJS backend, React + TypeScript frontend, PostgreSQL.** Shared language/tooling across client/server and productive iteration. Requires discipline to preserve server-side module/policy boundaries and dependency maintenance.
3. **Other stack selected by maintainers.** Acceptable if it provides a relational store, secure server authorization, testability, Unicode/Odia support, maintainable modular structure, and cost fit; provide equivalent comparison before selection.

## Preliminary weighted comparison

Scores are provisional 1–5 estimates, not measured facts. Local developer skills, operating budget, and hosting constraints are unknown and can change the ranking.

| Criterion | Weight | Spring Boot + React/TS + PostgreSQL | Node/NestJS + React/TS + PostgreSQL |
|---|---:|---:|---:|
| Maintainability / structure | 20% | 5 | 4 |
| Security ecosystem / mature controls | 20% | 5 | 4 |
| Developer availability / learning curve | 15% | 3 | 3 |
| Cost / hosting simplicity | 15% | 4 | 4 |
| Localization / Unicode UI support | 10% | 4 | 4 |
| Testability | 10% | 5 | 4 |
| Reporting / relational support | 10% | 5 | 4 |
| **Weighted result** | **100%** | **4.45 / 5** | **3.85 / 5** |

## Proposed recommendation (not selected)

Use Java 21/Spring Boot, React/TypeScript, and PostgreSQL for the modular-monolith POC. Authentication uses local application-managed credentials. Run locally on the user's existing hardware; do not provision cloud or paid services. Public internet hosting requires a future, separate cost/operations approval.

## Consequences if approved

- Use a single application deployment boundary initially; no microservices, Kubernetes, Kafka, or distributed architecture.
- Define module APIs and security policies independent of client-side navigation.
- Use relational migrations and precise decimal finance values after currency/granularity decisions.
- Establish automated backend, frontend, API, authorization, and localization test coverage.
- Keep provider-specific identity and hosting configuration out of domain modules.

## Risks and mitigations

- **Local toolchain mismatch:** The checked environment reports Java 26, while the selected target is Java 21; Maven currently fails because `JAVA_HOME` is misconfigured. Configure/verify a JDK 21 and Maven before compiling the foundation.
- **No public hosting:** Local-only means remote users cannot access the app; do not describe it as a deployed public pilot.
- **Open domain decisions:** Do not create final schema constraints or feature code from this ADR; see BD-005–BD-011 and BD-014–BD-015.
- **Odia export rendering:** Validate font and PDF/print behavior before promising export formats.

## Approval

- [x] Project owner selected Java 21/Spring Boot, React/TypeScript, PostgreSQL.
- [x] Local application-managed credentials selected (BD-012).
- [x] Local-only/no incremental hosting-cost scope selected (BD-013); public hosting remains unapproved.
- [ ] Configure and verify the actual JDK 21/Maven toolchain before implementation checks.
