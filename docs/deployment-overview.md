# UBCA POC – Deployment Overview

**Status:** Approved local-only development/demo baseline. Public hosting is not approved; no cloud resources have been created.

## Proposed topology

```mermaid
flowchart TB
    User[Users - browser] -->|HTTPS| Web[Responsive web app / application API]
    Web -->|private connection| DB[(Managed relational database - candidate)]
    Web -. authentication .-> IdP[Identity provider - TBD]
    Web -. optional private attachments only if approved .-> Store[Private file storage - TBD]
    Ops[Authorized operator] --> Logs[Redacted operational logs / health]
    DB --> Backup[Restricted backups / restore process]
```

## Approved deployment scope

Run the application on existing user-controlled hardware for development/demo, using open-source software and no paid hosting/provider services. PostgreSQL may run locally. This is not a public deployment, hosted pilot, availability commitment, or production-ready hosting plan. Keep data local or in a user-controlled backup location. Do not expose the app/database to the public internet.

## Future hosting options (not approved)

| Option | Benefits | Trade-offs / responsibility | Approval dependency |
|---|---|---|---|
| Managed application runtime + managed PostgreSQL | Lower host patching burden, TLS/service integration, simpler pilot operations | Recurring service cost, provider dependency, region availability and service limits | BD-013 budget, provider, region, operator |
| Single low-cost VM/container host + PostgreSQL | Potentially lower direct service bill and flexible configuration | Operator owns OS/database patching, TLS, backups, monitoring, recovery, and availability | BD-013 plus explicit operations capacity |
| Local demonstration only | No cloud cost/resources; suitable for early developer review | Not a pilot deployment; no external availability or production security claim | Local setup and demo data only |

No future hosting option is selected. Free tiers may change, require eligibility, sleep, impose limits, or later become paid; they are not treated as “no cost.” Any public pilot requires separate user approval and current cost/terms review.

## Deployment controls to design after approval

- Externalize secrets and provide placeholder-only environment examples.
- HTTPS, secure headers, restricted database connectivity, and least-privilege service identities.
- Documented migrations, secure initial Admin provisioning, backup and tested restoration.
- Structured redacted logs, health/readiness endpoints, dependency patching, rollback procedure.
- No real church personal/financial data in demos without explicit approval.
- No paid or production deployment, or cloud resource creation, without explicit approval.

## Remaining local-operation inputs

The JDK 21/Maven toolchain is available when `JAVA_HOME` is set to the discovered JDK. Determine the local PostgreSQL installation/service and a user-controlled backup location before database-dependent smoke testing. Password recovery, MFA decision, data retention, and any remote hosting remain open design/operations items. Numerical SLO/RPO/RTO targets are not set.
