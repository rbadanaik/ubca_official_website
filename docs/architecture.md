# UBCA POC – Architecture Proposal

**Status:** Approved architecture baseline; feature-specific business decisions and local toolchain readiness still apply.
**Date:** 2026-11-30
**Scope:** Documentation-only architecture design; no code or cloud resources created.

## Decisions and assumptions boundary

The user approved Java 21/Spring Boot, React/TypeScript, PostgreSQL, local credentials, a modular monolith, and local-only/no-cost deployment on 2026-11-30. Finance is deferred. Public internet hosting remains out of scope and needs a separate cost/operations approval. Other business-rule blockers are recorded in `business-decisions.md` and the role matrix.

## Proposed logical architecture

A modular monolith is the default architectural direction, with clear boundaries and server-enforced authorization. A single deployable backend and relational database are appropriate for the POC; no microservices, Kubernetes, Kafka, or distributed workflow infrastructure is justified by current evidence.

```mermaid
flowchart LR
    User[Admin and scoped users] --> Web[Responsive web client<br/>English and Odia]
    Web --> API[Application API / modular monolith]
    API --> IAM[Identity and access]
    API --> Org[Organization and leadership]
    API --> Sam[Samilani]
    API --> Fin[Finance]
    API --> Com[Announcements and events]
    API --> Rep[Reporting]
    API --> Audit[Audit]
    IAM --> Policy[Permission and scope policy]
    Org --> DB[(Relational database)]
    Sam --> DB
    Fin --> DB
    Com --> DB
    Rep --> DB
    Audit --> DB
    API -. approved external identity only .-> IdP[Identity provider - TBD]
    API -. optional approved report files .-> Storage[File/object storage - TBD]
```

## Module responsibilities and dependencies

| Module | Responsibility | Dependencies / boundary |
|---|---|---|
| Identity and Access | Authentication integration, roles, permissions, scope assignments, session/account lifecycle | Central policy enforcement; provider choice open (BD-012); no permission assumptions. |
| Association and Organization | UBCA settings; churches and optional sub-branches | Enforce UBCA → Church → optional Sub-branch; no District/Region. |
| Leadership and Appointments | Pastor/deacon assignments, church office-bearer and committee appointment history | Depends on organization IDs and approved cardinality/placement rules (BD-005, BD-009). |
| Samilani | Committee types, instances, positions, appointments | Instance scope is not finalized before BD-005. |
| Finance | Deferred; no collections, expenses, corrections, or summaries in this increment | Do not implement until the user reopens finance and approves BD-007/008/014/015. |
| Communication | Announcements, audience targeting, publication lifecycle | Depends on BD-010 and approved role/scope matrix. |
| Events | Informational events and calendar | Depends on BD-011 and approved role/scope matrix. |
| Reporting | Role/scope-aware read models, summaries, export/print where approved | Consumes module services; shares authorization policies; finance roll-up unresolved. |
| Audit | Append-oriented security and administrative event records | Cross-cutting; does not expose sensitive credentials or payloads. |
| Localization | UI translation resources, language preference, bilingual domain fields | Cross-cutting; English/Odia, Unicode-safe. |

## Approved technology and deployment baseline

- **Frontend:** React with TypeScript, responsive web application, accessible component system selected after UX review, translation-resource based English/Odia localization.
- **Backend:** Java 21 with Spring Boot, modular monolith, documented REST API/OpenAPI, server-side authorization policies.
- **Database:** PostgreSQL relational database.
- **Identity:** Local application-managed credentials. Password recovery, MFA, session lifetime, and rate-limiting details require secure design before production use.
- **Reporting:** Start with database-backed query/report endpoints and browser print or a small server-side PDF capability only if approved after Odia font testing; do not introduce a reporting platform without a use case.
- **Storage:** No object store until an approved requirement for attachments exists; if expense attachments are approved, use private storage and scoped access.
- **Deployment:** Local-only on existing user-controlled hardware for development/demo. No cloud provider, paid service, or public deployment. A publicly accessible pilot needs separate explicit approval and realistic cost review.
- **CI/CD and observability:** Provider-neutral build/test pipeline and structured redacted logs; select service-specific tooling after hosting choice.

The user explicitly selected this stack. The current checked environment appears misconfigured for Maven and reports Java 26; verify a working JDK 21/Maven toolchain before implementation validation.

## Technology options and weighted comparison

Scores are preliminary architectural estimates from 1 (weak) to 5 (strong), not measured facts. Weights reflect this POC's security, maintainability, localization, and cost concerns. Re-score after developer availability and budget are known.

| Criterion | Weight | Spring Boot + React/TS + PostgreSQL | TypeScript Node (NestJS/Express) + React/TS + PostgreSQL |
|---|---:|---:|---:|
| Maintainability / structure | 20% | 5 | 4 |
| Security ecosystem / mature controls | 20% | 5 | 4 |
| Developer availability / learning curve (unknown locally) | 15% | 3 | 3 |
| Cost / hosting simplicity | 15% | 4 | 4 |
| English/Odia Unicode and UI ecosystem | 10% | 4 | 4 |
| Testability | 10% | 5 | 4 |
| Reporting / relational data support | 10% | 5 | 4 |
| **Weighted result (out of 5)** | **100%** | **4.45** | **3.85** |

Interpretation: the scores favor Spring Boot for convention, mature server controls, and testing; they do not prove local maintainability. Developer skill and operational budget are unverified and can change the outcome. Both options can satisfy the POC with PostgreSQL and a modular monolith.

### Alternatives and risks

- **Spring Boot + React/TypeScript:** Strong structure and mature validation/security ecosystem; risk is higher framework learning/setup overhead if maintainers are primarily JavaScript developers.
- **NestJS + React/TypeScript:** Shared TypeScript ecosystem and fast iteration; requires disciplined module boundaries and careful security design; runtime/dependency maintenance is an operational consideration.
- **Database:** PostgreSQL is the recommended relational candidate; managed vs self-hosted service depends on BD-013. Other relational databases may be evaluated if the deployment environment imposes a constraint.
- **Identity:** Managed OIDC can reduce password handling and may provide MFA, but introduces provider cost/availability and configuration dependence. Local credentials avoid an external identity dependency but require secure password reset, MFA policy, abuse protection, and maintenance. No choice is made.
- **Hosting:** Managed hosting reduces patch/operations burden but may exceed budget or create lock-in; self-hosting lowers service charges but shifts backup, patching, TLS, and incident ownership to the operator. Need budget and owner input.

## Authentication and authorization flow

```mermaid
sequenceDiagram
    actor U as User
    participant W as Web client
    participant I as Identity provider (TBD)
    participant A as Application API
    participant P as Permission/scope policy
    participant D as Database
    U->>W: Sign in
    W->>I: Authenticate (provider choice open)
    I-->>W: Session/identity result
    W->>A: Request with secure session/token
    A->>P: Check role, action, assigned scope
    P-->>A: Allow or deny (fail closed)
    alt Allowed
        A->>D: Scoped read/write via service boundary
        D-->>A: Result
        A-->>W: Authorized response
    else Denied
        A-->>W: Safe denial without protected data
    end
```

The API/service layer must perform authorization for every protected operation, including reports and exports. The client may hide unavailable actions for usability but is never the enforcement boundary. Prevent privilege escalation and self-assignment of elevated roles. Exact policy data is blocked on the approved role matrix.

## Financial-entry data flow (policy-neutral)

```mermaid
sequenceDiagram
    actor E as Authorized finance user (TBD)
    participant UI as Web client
    participant API as Finance API
    participant POL as Scope/permission policy
    participant SVC as Finance service
    participant DB as Relational database
    participant AUD as Audit service
    E->>UI: Submit collection/expense data
    UI->>API: Request with period, amount, approved scope fields
    API->>POL: Check action and organization scope
    POL-->>API: Allow/deny using approved matrix
    alt Allowed and valid
        API->>SVC: Validate and apply approved granularity/correction rules
        SVC->>DB: Persist precise decimal and metadata
        SVC->>AUD: Record actor, action, time, target, outcome
        API-->>UI: Result
    else Denied or invalid
        API-->>UI: Safe denial or field validation errors
    end
```

This flow deliberately does not choose monthly aggregate vs itemized data, sub-branch roll-up, currency, review/finalization, or finance roles; see BD-007/008/014/015.

## Announcement and event publishing flow

```mermaid
sequenceDiagram
    actor C as Content author (TBD)
    participant UI as Web client
    participant API as Communication/events API
    participant POL as Permission and audience policy
    participant DB as Relational database
    C->>UI: Draft bilingual content and target audience
    UI->>API: Create or publish request
    API->>POL: Check operation, scope, audience, status transition
    alt Authorized
        API->>DB: Save content and audit metadata
        DB-->>API: Persisted record
        API-->>UI: Success
    else Not authorized or invalid
        API-->>UI: Denial or validation errors
    end
```

Publisher roles, workflow states, and audience rules remain open (BD-010/011). No SMS/WhatsApp/push provider or event ticketing is included.

## Remaining architecture work and limits

- Configure and verify the selected JDK 21/Maven toolchain.
- Specify local Admin provisioning, password recovery, MFA decision, session lifecycle, and backup location/retention.
- Keep public hosting, budget, operator, and region undecided; do not provision resources.
- Confirm role-permission/scope policy before final security implementation.
- Resolve committee and finance decisions before final data model and implementation.
