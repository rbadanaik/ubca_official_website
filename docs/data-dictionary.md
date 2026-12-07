# UBCA POC – Conceptual Data Dictionary

**Status:** Preliminary conceptual dictionary; not a schema contract. Concrete field types, nullability, cardinality, foreign keys, retention, and indexes require approval of the referenced decisions and the database design.

| Conceptual entity | Purpose | Candidate key fields / relationships | Constraints and sensitive data considerations | Decision dependencies |
|---|---|---|---|---|
| AssociationSettings | UBCA-level configuration | Stable ID; association bilingual display data/settings | Avoid storing secrets here; exact settings inventory is not approved. | Requirements review |
| Church | Church under UBCA | Stable ID; bilingual name; stable code; status; contact/address fields if approved | Code uniqueness rules need definition; minimize personal contact data; deactivation preserves history. | BD-006 for non-Admin access |
| SubBranch | Optional child of a church | Stable ID; parent Church ID; bilingual name; stable code; status | Exactly one parent church; no District/Region reference; deactivation preserves history. | BD-006 and scope inheritance |
| User | Application principal | Stable ID; status; preferred language; identity references | Do not put password in profile unless local credentials are selected; avoid unnecessary PII. | BD-012 |
| IdentityReference | Link to local or external identity | User ID; provider identifier/subject; provider type | Provider-specific fields and uniqueness depend on BD-012; secrets must not be stored in logs. | BD-012 |
| Role | Named application role | Stable ID/code; label | Separate role rank from permission; avoid implying capability via label. | BD-006 and role matrix |
| Permission | Named action/resource capability | Stable ID/code; action/resource description | Exact granularity and vocabulary follow approved matrix. | BD-006/007/010/011 |
| RolePermission | Role-to-permission relation | Role ID; Permission ID | Unique pair; exact assignment model and effect rules need design. | BD-006/007/010/011 |
| ScopeAssignment | User role/scope assignment | User ID; Role ID; scope type/reference; effective status/dates if approved | Prevent self-elevation; scope reference design must preserve referential integrity; exact scope types/temporal rules open. | BD-006, BD-012 |
| SamilaniType | Four reference committee types | Stable code: Mandali, Youth, Sundayschool, Mahila | Reference values should be stable and not user-defined unless approved. | Approved POC type list |
| SamilaniCommittee | An instance of one type | Stable ID; type ID; explicit approved organization/association scope; status | Placement and uniqueness cannot be constrained until BD-005; avoid implicit one-per-church assumption. | BD-005 |
| SamilaniPosition | One of six named positions | Stable ID/code and type/committee relation as approved | President, Vice-president, Secretary, Additional Secretary, Cashier, Additional Cashier; position reuse strategy requires approval. | BD-005, BD-009 |
| Appointment | Effective-dated committee or church office appointment history | Stable ID; position; subject/profile; scope; effective-from/to; status; optional linked User | Preserve prior appointments; cardinality, overlap, vacancy, and requiredness are open. | BD-005, BD-006, BD-009 |
| LeadershipProfile | Pastor/deacon details, if a reusable profile is approved | Stable ID; approved bilingual/name/contact fields | Sensitive personal data; collect only approved minimum. Not a general member registry. | BD-009, privacy review |
| LeadershipAssignment | Pastor/deacon to church/sub-branch assignment history | Stable ID; profile; role/type; church or sub-branch; effective dates/status | Cardinality, overlap, scope exclusivity, and identity linkage need approval. | BD-006, BD-009 |
| ChurchOfficePosition | Reference positions for church office bearers | Stable code for Secretary, Additional Secretary, Cashier, Additional Cashier | Whether one set per church/sub-branch or different placement is required must be confirmed. | BD-009 |
| CollectionRecord | Basic monthly collections information | Candidate fields: stable ID, approved scope, period, amount, description/category if approved, created/updated metadata | Period uniqueness and aggregate/itemized cardinality unresolved; use precise decimal after currency approval; corrections traceable. | BD-007/008/014/015 |
| ExpenseRecord | Basic monthly expenses information | Candidate fields: stable ID, approved scope, period/transaction date as approved, category, amount, description, created/updated metadata | Categories, attachment, uniqueness, correction/finalization rules open; precise decimal only. | BD-007/008/014/015 |
| ExpenseCategory | Controlled expense classification | Stable code, bilingual label, active status | Category list must be approved; avoid interpreting as full accounting chart of accounts. | BD-014 |
| CorrectionHistory | Trace changes to sensitive operational/finance data | Stable ID; record reference; actor; timestamp; change summary or approved before/after details | Minimize sensitive snapshots; no silent replacement; retention and access controls required. | BD-007/014, security design |
| Announcement | Bilingual informational content | Stable ID; bilingual title/body; author; status and publish timestamps as approved | Publication workflow, audience, edit/archive permissions unresolved. | BD-006, BD-010 |
| Event | Bilingual calendar event | Stable ID; bilingual title/description; date/time; venue; approved scope and status | Time zone, lifecycle, cancellation, audience and publisher rights unresolved. | BD-006, BD-011 |
| AudienceTarget | Content visibility target | Content ID; target kind and typed target reference | Validate target references; generic polymorphic key weakens FK integrity; exact audience types open. | BD-010/011 |
| AuditEvent | Security/admin event history | Stable ID; actor; action; target; timestamp; outcome; correlation reference if approved | No passwords/tokens or unnecessary payloads; viewer roles and retention need approval. | Role matrix, operational policy |
| TranslationResource | UI translation strings | Resource key; locale; translated value/version | Keep UI text separate from official business names; translation completeness process needed. | Localization design |

## Exclusions

No entity is proposed for family relationships, general congregation membership, membership applications/approvals/transfers, payment gateway transactions, bank reconciliation, event registrations/tickets, or external messaging-provider delivery.
