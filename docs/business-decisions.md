# UBCA POC – Business Decisions Register

**Status:** Discovery draft. `OPEN` means no option is approved and no implementation assumption may be derived from a recommendation.
**Updated:** 2026-11-30

Approval should record decision owner, date, selected option, rationale, and affected requirements/schema/API/permissions. A recommendation below is for discussion only.

| ID | Decision | Status | Options to decide | Discussion recommendation (not approved) | Affected work |
|---|---|---|---|---|---|
| BD-001 | Initial Admin count | APPROVED | Exactly one initial super-administrator | One initial Admin, as stated in source-of-truth scope. | Auth, provisioning, tests |
| BD-002 | Mandali Samilani rank | APPROVED | Second-highest rank after Admin | Preserve rank distinction; do not infer capabilities from rank. | Authorization, dashboards |
| BD-003 | Other-user access principle | APPROVED | Least-privilege permissions scoped to assigned organization/committee | Enforce on backend for each protected operation. | All protected modules |
| BD-004 | POC organization hierarchy | APPROVED | UBCA → Church → optional Sub-branch | Do not add District/Region levels without approval. | Organization, data model |
| BD-005 | Samilani committee placement | APPROVED | Association-level: one instance of each of the four types for the association. | User selected association-level on 2026-11-30. Do not create church/sub-branch instances in this POC. | Requirements, schema, Org/Samilani |
| BD-006 | Mandali capabilities and scope | APPROVED | Admin-only access to all application features for this POC; no non-Admin role receives application data access or actions until separately approved. | User selected “Admin-only all features” on 2026-11-30 as the conservative permission baseline. Mandali's second-highest rank remains a product rank, but grants no access in this initial POC. | Permission matrix, auth, Org, leadership, dashboards |
| BD-007 | Finance entry/edit/review/view | DEFERRED | Per role and scope, separately define enter, edit, view, review/close, and correction rights; decide whether review is needed at all. | User deferred the finance module on 2026-11-30. Do not implement finance or imply permissions in this POC; resolve before a future finance phase. | Future finance module, matrix, audit |
| BD-008 | Sub-branch financial records and roll-up | DEFERRED | (A) Independent sub-branch records, shown separately; (B) all finance belongs to parent church; (C) independent records with explicit parent roll-up; specify whether roll-up includes/excludes sub-branches. | User deferred the finance module on 2026-11-30. No finance records or roll-up in current implementation. | Future finance schema/reports |
| BD-009 | Pastor/deacon and office-bearer appointment cardinality | APPROVED | All positions optional; at most one active holder per position per scope at a time; vacancies allowed; retain history; a pastor/deacon may have active assignments at multiple scopes. | User selected on 2026-11-30. Effective date intervals for the same position/scope must not overlap; retain former appointments. | Data model, Org/leadership, validation |
| BD-010 | Announcement publishing | APPROVED | Admin-only content management and publishing; no delegated non-Admin author/publisher in this POC. | User selected Admin-only on 2026-11-30. Keep audience visibility rules and scope validation least-privilege; no external delivery. | Auth, communications, tests |
| BD-011 | Event publishing | APPROVED | Admin-only content management and publishing; no delegated non-Admin author/publisher in this POC. | User selected Admin-only on 2026-11-30. Keep audience visibility rules and scope validation least-privilege; no event registration. | Auth, events, tests |
| BD-012 | Authentication provider | APPROVED | Local application-managed credentials. | User selected local credentials on 2026-11-30. Password recovery, MFA, session lifetime, and rate-limit policy still require security design; never hardcode credentials. | Architecture, foundation, auth |
| BD-013 | Hosting, operating budget, and operations | APPROVED (local-only, zero incremental hosting cost) | Run the POC on existing user-controlled hardware for development/demo; no cloud provider/resource, paid service, or public availability is approved. Public internet hosting requires a separate decision and cost review. | User requires open-source/no-cost inclusion and selected recommendation on 2026-11-30. Local-only is the no-provider-cost baseline; no cloud free-tier permanence or eligibility is assumed. | Architecture, local deployment, backup |
| BD-014 | Finance record granularity | DEFERRED | (A) One aggregate record per organization/month/category; (B) multiple individual entries per month; (C) monthly totals plus supporting itemized entries. Decide collection categories, duplicate policy, correction/finalization behavior. | User deferred the finance module on 2026-11-30. No finance data model or UI in current implementation. | Future finance schema/UX/tests |
| BD-015 | Currency and amount rules | DEFERRED | Confirm INR or another currency; define decimal precision, allowed zero/negative values, and whether currency is association-wide. | User deferred the finance module on 2026-11-30; INR remains unconfirmed and must be decided before a future finance phase. | Future finance data model/reports |
| BD-016 | Languages | APPROVED | English and Odia from initial release | Use Unicode-safe fields and translation resources; do not machine-translate official names/terms. | Foundation, all UI/reports |
| BD-017 | Family/relationship management | EXCLUDED | Out of POC scope | Do not create tables, screens, or workflows for it. | All |
| BD-018 | General congregation/member registry | EXCLUDED | Out of POC scope | Leadership/office-bearer records do not imply a general member registry. | All |
| BD-019 | Membership registration/lifecycle/transfers | EXCLUDED | Out of POC scope | Do not implement self-registration, membership approvals, lifecycle, transfers, or cards. | All |
| BD-020 | Full accounting | EXCLUDED | Out of POC scope | Basic collections/expenses only; no ledger, reconciliation, tax, gateway, payroll, or accounting claims. | Finance |
| BD-021 | External notification providers | DEFERRED | No SMS/WhatsApp/paid push integration in POC | Keep scope to in-application announcements/events unless a later decision expands scope. | Communication, deployment |
| BD-022 | Event registration/ticketing | EXCLUDED | Out of POC scope | Events are informational/calendar entries only. | Events |

## Permission-matrix decisions still required

The supplied template `UBCA_Copilot_Prompt_Pack/docs/role-permission-matrix.template.md` has unresolved rows. Before Prompt 07, complete and approve permissions (including `R/C/U/D` or more suitable explicit actions) and scope for:

- Manage users/roles; church/sub-branch administration; directory visibility.
- Samilani appointments; pastor/deacon assignments; church office-bearer appointments.
- Collection and expense entry, editing, review/finalization, and visibility.
- Announcement and event create/edit/publish/archive/cancel; audience targeting.
- Audit history and association-wide reports.
- Whether scope inheritance from church to sub-branch is allowed, and for which roles/actions.

Roles to cover: Admin, Mandali Samilani office bearer, other Samilani office bearer, pastor, deacon, and church office-bearer positions (Secretary, Additional Secretary, Cashier, Additional Cashier). Define committee assignment separately from global role rank. All non-Admin access must state scope: association, assigned church, assigned sub-branch, assigned committee, or an explicit combination.

## Questions for approval before dependent work

1. What placement should apply to each of the four Samilani committee types (BD-005)?
2. What exact capabilities and organizational scope should Mandali office bearers have (BD-006)?
3. Who may enter, edit, review/finalize, and view each finance record/report (BD-007)?
4. Are sub-branch finances independent, rolled up, or both, and how should totals avoid double counting (BD-008)?
5. Which leadership roles are required, can positions have multiple active holders, and how are vacancies/date overlaps handled (BD-009)?
6. Who can draft, publish, edit, and archive announcements and events, and for which audiences (BD-010/011)?
7. Which identity provider, hosting approach, operating budget, and operational owner are acceptable (BD-012/013)?
8. Are finance entries monthly aggregates, multiple entries, or both; what categories/correction rules are needed (BD-014)?
9. Confirm currency and amount rules (BD-015).

No recommendation in this register constitutes approval. User choices recorded above are limited to the exact selected scope; unresolved sub-rules remain open. Prompts 02–05 may document options, but requirements, schema constraints, and authorization must not encode an unresolved choice as fact. Finance (BD-007/008/014/015) is deferred and excluded from this implementation increment.

See `development-readiness-gate.md` for the consolidated phase-by-phase approval checklist and current readiness snapshot. All 11 decisions BD-005 through BD-015 remain open as of 2026-11-30; approval of one does not imply approval of another.
