# UBCA POC – Scope Gap Analysis

**Status:** Discovery draft; no business decisions in this document are approved.
**Assessment date:** 2026-11-30
**Repository baseline:** The repository contains the Copilot prompt pack only; there is no application source, build configuration, test suite, or existing product documentation outside that pack. See the prompt-pack instructions and current POC scope in `UBCA_Copilot_Prompt_Pack/.github/copilot-instructions.md`.

## Scope comparison

| Area | Current repository state | Required POC state | Action | Rationale |
|---|---|---|---|---|
| Product/application | No application implemented | Centralized responsive UBCA administration POC | Create | No existing behavior or code to preserve. |
| Admin | No implementation | One initial super-administrator with full control | Create after requirements/design approval | Confirmed scope; secure provisioning is required. |
| Association, churches, sub-branches | No implementation | UBCA → Church → optional Sub-branch | Create after approval | Keep the approved two-level organization model; no assumed hierarchy in between. |
| Samilani committees | No implementation | Mandali, Youth, Sundayschool, Mahila; six named positions each | Create after placement/permission decisions | Committee placement and some permissions remain open. |
| Pastor/deacon and church office bearers | No implementation | Records and appointment history for defined positions | Create after cardinality and permission decisions | Mandatory/optional and multiple-active appointment rules remain open. |
| Monthly collections and expenses | No implementation | Basic monthly records and summaries only | Create after finance decisions | Scope, permissions, granularity, sub-branch roll-up, and currency need approval. |
| Announcements and events | No implementation | Bilingual notices and calendar with scoped audiences | Create after publisher decisions | Publisher authority and audience rules are not approved. |
| Dashboards/reports | No implementation | Role/scope-aware dashboards and basic reports | Defer until modules and aggregation rules exist | Requires approved authorization and financial roll-up rules. |
| Authentication/authorization/audit | No implementation | Secure authentication, server-enforced scope permissions, audit history | Create after identity and permission decisions | Identity provider and role matrix must be approved first. |
| English/Odia | No implementation | UI and appropriate business data bilingual from day one | Create in foundation | Unicode-safe storage/rendering and translation ownership must be addressed. |
| Family/relationship management | Not present | Explicitly excluded | Retain exclusion | No family, relationship, or family-member data model or UI. |
| General member registry | Not present | Explicitly excluded | Retain exclusion | POC manages office-bearer/leadership records, not a congregation directory. |
| Member self-registration/approvals | Not present | Explicitly excluded | Retain exclusion | No self-registration or membership approval workflow. |
| Membership lifecycle/transfers/cards | Not present | Explicitly excluded | Retain exclusion | Not required for the POC. |
| Full accounting | Not present | Explicitly excluded; only basic monthly collections/expenses | Retain exclusion | No ledger, reconciliation, tax, payment, payroll, or accounting claims. |
| District/Region hierarchy | Not present | Explicitly excluded unless separately approved | Retain exclusion | Do not introduce unapproved organization levels. |
| Event ticketing/registration | Not present | Explicitly excluded | Retain exclusion | Calendar and event information only. |
| External SMS/WhatsApp/push integration | Not present | Deferred/excluded for POC | Defer | Avoid provider cost and integration scope; in-app visibility may be addressed later. |
| Native mobile applications | Not present | Explicitly excluded | Retain exclusion | Deliver a responsive web application, not separate native apps. |
| Hosting/operations | No deployment or hosting configuration | Cost-conscious hosting and operations plan | Design options now; implementation/deployment blocked on BD-012/BD-013 approval | Hosting, budget, identity provider, operator, and expected scale are not decided. |

## Discovery findings and constraints

- The prompt pack describes the desired POC but does not constitute approval of its open business questions.
- There are no existing application features, APIs, schemas, migrations, tests, or working build to preserve.
- The current prompt pack includes a role-permission matrix template with unresolved permissions; it is not an approved policy.
- Prompts 00–05 require analysis/design and review before foundation or feature implementation. No implementation should begin until the applicable approval gates are met.
- The financial model must avoid double counting between church and sub-branch records; the rule cannot be selected until BD-008 and BD-014 are resolved.

## Open decisions affecting scope and implementation

See `docs/business-decisions.md` for options and recommendations, all explicitly unapproved: BD-005 through BD-015, plus role/scope rows in the permission matrix. In particular, committee placement, Mandali capabilities, finance permissions and granularity, financial roll-up, appointment cardinality, publishing authority, identity provider, hosting/budget, and currency block design or implementation in their respective modules.
