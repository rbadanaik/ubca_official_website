# ADR-002: Application Architecture

- **Status:** APPROVED by user for initial local-only POC
- **Date:** 2026-11-30
- **Decision owners:** UBCA project owner / designated technical maintainer (to confirm)

## Context

The POC includes organization, leadership/appointments, Samilani, finance, communication, events, reporting, identity/access, audit, and localization. It has no evidence of a usage scale or independent deployment requirements. The project instructions prefer a modular monolith and explicitly discourage unnecessary distributed infrastructure.

## Options

1. **Modular monolith (recommended proposal):** One application deployment with clear domain modules, module-level service boundaries, shared permission/scope policy, and a relational database.
2. **Microservices:** Independently deployed services and distributed communication. Adds network failure modes, operational complexity, and deployment overhead without a confirmed need.
3. **Single unstructured application:** One deployable codebase without explicit module boundaries. Initially simple but risks authorization/domain coupling and difficult change as features grow.

## Decision

Adopt a modular monolith for the POC. Keep module boundaries explicit: Identity/Access, Association/Organization, Leadership/Appointments, Samilani, Communication, Events, Reporting, Audit, and Localization. Finance is deferred and is not included in this implementation increment. Use PostgreSQL as the selected relational database. Use in-process module contracts initially; avoid distributed messaging and independently deployed services. User approved this direction on 2026-11-30.

## Consequences if approved

- A single application can be built, tested, and deployed as a unit.
- Module ownership and API/service boundaries limit cross-domain coupling.
- Authorization is centralized/shared but enforced at each protected operation and scoped query.
- Reporting reads domain data through controlled query services and applies the same scope policy.
- Migration, backup, monitoring, and deployment remain simpler for a cost-conscious POC.
- Future separation is possible only when independently scaling/operating a module is demonstrated as necessary; it is not implemented speculatively.

## Constraints and risks

- This does not resolve open committee, leadership, finance, publishing, role, identity, or hosting decisions.
- No District/Region, family/member registry, full accounting, ticketing, or external notification modules are introduced.
- If approved user scale or availability requirements exceed a single deployment, revisit with evidence and updated ADR.
- Database transactions and audit behavior must remain explicit; avoid hidden cross-module writes.

## Approval

- [x] Project owner approved modular monolith and listed module boundaries.
- [x] PostgreSQL is approved in ADR-001.
- [x] Local-only POC requires no independent service/deployment.
