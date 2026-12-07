# ADR-003: Identity and Hosting Decision Record

- **Status:** Open – user input required
- **Date:** 2026-11-30
- **Related decisions:** BD-012, BD-013

This record intentionally does not choose an identity provider, hosting provider, region, or operating budget. These choices materially affect authentication design, security controls, deployment topology, and recurring cost.

## Identity provider (BD-012)

| Option | Benefits | Trade-offs / questions |
|---|---|---|
| Managed OIDC identity provider | May provide account recovery, MFA, and managed credential controls | Which provider is acceptable? Cost per user? Local availability? Who manages accounts? Data residency/region? |
| Local application credentials | No external identity dependency; can work in a small standalone deployment | Application must safely own password lifecycle, recovery, abuse controls, MFA decision, and credential operations. |
| Other | May match an existing organization standard | Name the provider and explain operations/cost/security fit. |

**Required approval:** Select one option/provider and confirm account provisioning, recovery, MFA expectation, and who administers identities. No provider is currently selected.

## Hosting and operations (BD-013)

| Option | Benefits | Trade-offs / questions |
|---|---|---|
| Managed application runtime + managed relational database | Less infrastructure patching and simpler operations | What monthly/annual budget, provider, region, and operator are acceptable? |
| Single VM/container host | Direct configuration control; may have lower direct resource cost | Who owns OS/database patches, TLS, backups, monitoring, restore, and incident response? |
| Local/demo only for POC | No cloud spend; suitable for early fictional-data demonstration | Not a pilot; users cannot rely on remote availability. |

**Required approval:** State pilot vs demo-only; preferred provider/region (or no preference); maximum recurring budget or budget range; operational owner; expected user/record/concurrency scale; data residency constraints; and backup/recovery expectations. No paid resources or deployment will be created before approval.

## Approval record

- Identity choice: **OPEN**
- Hosting choice: **OPEN**
- Decision owner and date: **OPEN**
- Rationale/constraints: **OPEN**
