# UBCA POC – Business Rules Baseline

**Status:** Draft for review. Only rules explicitly marked Approved are current constraints. Open rules are not defaults and must not be encoded as application behavior.
**Date:** 2026-11-30

## Approved rules

| ID | Rule | Source / implementation consequence |
|---|---|---|
| BR-001 | One initial Admin super-administrator has full application control. | Provision securely; no hardcoded password. Changing the single-Admin rule requires explicit approval. |
| BR-002 | Mandali Samilani office bearers have second-highest rank after Admin, but rank does not itself grant permissions. | Every action still requires explicit permission and scope. No Admin-equivalent access may be inferred. |
| BR-003 | Other Samilani office bearers, pastors, deacons, and church office bearers receive least-privilege access scoped to approved assignments. | Enforce permissions and scope on backend/API/service operations; UI hiding alone is insufficient. Exact matrix is not yet approved. |
| BR-004 | POC organization hierarchy is UBCA → Church → optional Sub-branch. | Do not create District/Region levels without approval. Use stable IDs, not names as keys. |
| BR-005 | Four Samilani types are in scope: Mandali, Youth, Sundayschool, Mahila; each has six named positions: President, Vice-president, Secretary, Additional Secretary, Cashier, Additional Cashier. | Types and position names are confirmed; committee instance placement is not. Do not assume one committee per church/sub-branch. |
| BR-006 | Church/sub-branch leadership scope includes pastor/deacon details and office-bearer positions Secretary, Additional Secretary, Cashier, Additional Cashier. | Appointment multiplicity, mandatory status, and overlap rules remain open. Maintain history rather than overwriting prior appointments. |
| BR-007 | Finance scope is basic monthly collections and expenses, summaries, and basic reports; it is not full accounting. | Do not implement double-entry ledger, bank reconciliation, payment gateway, payroll, or accounting claims. |
| BR-008 | Finance changes and corrections must retain creator/updater metadata and be traceable. | Exact finalization/correction workflow remains open; never silently replace finalized history. |
| BR-009 | English and Odia are required from the initial release. | Use Unicode-safe persistence/rendering and separate UI translation resources from bilingual business data. Do not machine-translate official names or religious terminology. |
| BR-010 | Family/relationship management, general congregation/member registry, member self-registration/approvals, membership lifecycle/transfers/cards, full accounting, event ticketing, external SMS/WhatsApp/paid push integrations, and separate native apps are outside the POC. | Do not create speculative tables, screens, APIs, or dependencies for excluded features. |
| BR-011 | Approved repository documents are authoritative; unanswered questions and generated recommendations are not approvals. | If documents conflict, stop and report before implementing the affected behavior. |
| BR-012 | Operational, financial, and historical records should not be hard-deleted; use deactivation and traceable correction patterns. | Exact retention and correction mechanics need design; preserve referential/history integrity. |

## Open rules requiring a decision

| Rule ID | Question | Decision reference | Must remain unresolved until approved |
|---|---|---|---|
| BR-O-001 | At which scope(s) are each of the four Samilani committees established? | BD-005 | Association, church, sub-branch, or a combination; affects instance constraints and scope. |
| BR-O-002 | What exact read/create/update/deactivate/manage actions and scopes do Mandali and other roles have? | BD-006 and role-permission matrix | Rank is not a permission; enumerate role × action × scope. |
| BR-O-003 | Who can enter, edit, review/finalize, correct, and view monthly finance records and reports? | BD-007 | Specify roles, actions, and organizational scope; review workflow is not presumed. |
| BR-O-004 | Are sub-branch records independent, rolled up to the parent church, or both? | BD-008 | Define aggregation and ensure no double counting. |
| BR-O-005 | Which leadership positions are required, can multiple active holders exist, and what date-overlap/vacancy rules apply? | BD-009 | No schema uniqueness or UI requirement beyond preserving history until approved. |
| BR-O-006 | Who may draft, publish, edit, archive, cancel, and target announcements/events? | BD-010, BD-011 | Do not treat any prototype fallback as approved policy. |
| BR-O-007 | Which authentication provider and hosting/operating plan are approved? | BD-012, BD-013 | Compare choices in architecture artifacts; do not configure real provider or create cloud resources before approval. |
| BR-O-008 | Are finance records monthly aggregates, multiple entries, or a hybrid; what categories and correction/finalization rules apply? | BD-014 | Do not finalize entity cardinality or workflow. |
| BR-O-009 | Which currency, decimal precision, and zero/negative amount rules apply? | BD-015 | INR is only a candidate, not an approved value. |
| BR-O-010 | What expected usage scale, recovery targets, and report/export formats are needed? | NFR-PERF-001, NFR-BCP-001, NFR-EXP-001 | Do not invent numerical SLA, RPO/RTO, or export scope. |

## Rules for downstream work

- Prompt 02 requirements may be reviewed while decisions are Open, but every dependent requirement must remain Open and cite its blocker.
- Prompt 03 may compare options and recommend a stack; the user approves the selection and identity/hosting direction.
- Prompt 04 may describe alternative data models, but must not finalize constraints/migrations for unresolved placement, appointment cardinality, finance granularity, currency, or roll-up.
- Prompt 05 may define common UX patterns and screen inventory; it must not assign unresolved capabilities to a role or finalize permission-driven actions.
- Prompt 06 and later implementation must wait for approved architecture and data design and all decisions that affect the implemented behavior.
