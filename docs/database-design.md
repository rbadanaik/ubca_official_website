# UBCA POC – Database Design Proposal

**Status:** Conceptual draft; not approved for schema implementation or migrations. **Do not generate migrations or persistence entities from this document.**
**Date:** 2026-11-30
**Scope:** Relational data concepts, relationship alternatives, and unresolved constraints. All examples should use fictional values.

## Design principles

- Use a relational database with stable identifiers and explicit foreign-key relationships after the database engine is approved (candidate PostgreSQL in ADR-001).
- Persist Unicode for English/Odia data; keep interface translations separate from bilingual domain text.
- Preserve appointment history with effective dates and status rather than overwriting prior assignments.
- Keep role/permission/scope data server-side; never encode authorization only in the UI.
- Represent money using a precise decimal type (not floating point) only after BD-015 confirms currency and precision.
- Do not model excluded family, relationship, general congregation-member, or membership-lifecycle concepts.
- Do not add District or Region entities.
- This proposal is not a final schema. Open decisions BD-005–BD-009 and BD-014–BD-015 prevent final cardinality, uniqueness, placement, and finance constraints.

## Conceptual entity groups

| Group | Conceptual entities | Purpose |
|---|---|---|
| Association/organization | AssociationSettings, Church, SubBranch | Maintain UBCA configuration and the approved UBCA → Church → optional Sub-branch hierarchy. |
| Identity/access | User, IdentityReference, Role, Permission, RolePermission, ScopeAssignment | Link authentication identities to application users; represent roles/actions/scopes separately. Provider-specific credential fields are not prescribed. |
| Samilani | SamilaniType, SamilaniCommittee, SamilaniPosition, Appointment | Represent four types, instances, named positions, and effective-dated appointment history. Committee instance scope remains open. |
| Leadership | LeadershipProfile (or separate Pastor/Deacon profile types), LeadershipAssignment, ChurchOfficePosition, Appointment | Maintain pastor/deacon assignment details and church office-bearer appointment history without turning into a general member registry. Profile reuse/cardinality requires design review. |
| Finance | CollectionRecord, ExpenseRecord, ExpenseCategory, Correction/AuditEvent | Support only approved monthly finance scope and granularity. Exact entity cardinality and period uniqueness remain open. |
| Communication/events | Announcement, Event, AudienceTarget | Store bilingual content, publication state, and approved audience targeting. Workflow and targeting rules remain open. |
| Cross-cutting | AuditEvent, TranslationResource (if required) | Capture security/administrative history; store UI translation resources independently of domain data. |

## Conceptual relationship diagram

The diagram shows concepts and candidate relationships only; it is not a cardinality contract. In particular, finance scope edges and leadership assignment scope edges are provisional, and must not be read as permission to link a record to both parent and child scopes. The model deliberately leaves committee placement, leadership multiplicity, finance granularity, and roll-up unresolved. See “Open modeling choices and alternatives” and the blocked rules in `database-constraints-and-indexes.md`.

```mermaid
erDiagram
    ASSOCIATION_SETTINGS ||--o{ CHURCH : governs
    CHURCH ||--o{ SUB_BRANCH : contains
    USER ||--o{ SCOPE_ASSIGNMENT : receives
    ROLE ||--o{ SCOPE_ASSIGNMENT : assigned_as
    ROLE ||--o{ ROLE_PERMISSION : grants
    PERMISSION ||--o{ ROLE_PERMISSION : included_in
    USER ||--o{ AUDIT_EVENT : acts
    USER ||--o{ APPOINTMENT : may_be_linked_to
    SAMILANI_TYPE ||--o{ SAMILANI_COMMITTEE : categorizes
    SAMILANI_COMMITTEE ||--o{ APPOINTMENT : has_history
    SAMILANI_POSITION ||--o{ APPOINTMENT : position_for
    LEADERSHIP_PROFILE ||--o{ LEADERSHIP_ASSIGNMENT : has_history
    CHURCH ||--o{ LEADERSHIP_ASSIGNMENT : possible_scope
    SUB_BRANCH ||--o{ LEADERSHIP_ASSIGNMENT : possible_scope
    EXPENSE_CATEGORY ||--o{ EXPENSE_RECORD : classifies
    CHURCH ||--o{ COLLECTION_RECORD : possible_finance_scope
    SUB_BRANCH ||--o{ COLLECTION_RECORD : possible_finance_scope
    CHURCH ||--o{ EXPENSE_RECORD : possible_finance_scope
    SUB_BRANCH ||--o{ EXPENSE_RECORD : possible_finance_scope
    ANNOUNCEMENT ||--o{ AUDIENCE_TARGET : targets
    EVENT ||--o{ AUDIENCE_TARGET : targets
```

Notes:
- A Samilani committee must eventually reference its approved placement scope explicitly; the diagram omits a fixed scope FK because BD-005 is open. Candidate designs include nullable FKs (with exactly-one-scope constraint), a scope-type/scope-ID pair (less referential integrity), or separate typed association tables. Choose only after approval.
- Leadership assignment may refer to a church or sub-branch; exact optionality and whether both can be populated are not decided.
- Finance records may be aggregate or itemized; repeated periods and parent roll-up are not constrained.
- Announcements/events may target several scope types; avoid a generic polymorphic target without documenting referential-integrity trade-offs.

## Open modeling choices and alternatives

### Committee placement (BD-005)

- **Association-owned instances:** each type may exist at association scope. Simple association-wide roster; may not fit local committees.
- **Church-owned instances:** each instance belongs to a church. Needs decision on sub-branch representation and whether every church must have all types.
- **Sub-branch-owned instances:** granular local committees; requires parent reporting and no implicit church committee.
- **Configurable combination:** each instance records one approved scope and type-specific placement policy. Flexible but validation and uniqueness constraints are more complex.

No option is selected. Do not add a one-per-church uniqueness constraint or seed committee instances until approval.

### Leadership cardinality (BD-009)

Keep appointments as history records with effective-from/effective-to/status concepts. Whether a position is mandatory, can have multiple concurrent holders, can be vacant, or permits overlapping assignments is unresolved. A unique active appointment-per-position constraint cannot be finalized.

### Finance granularity and scope (BD-007/008/014/015)

- **Monthly aggregate:** one summary per approved organization/period/category; simplest reporting but weak item-level correction detail.
- **Multiple entries per month:** item-level records with dates/categories; more operational detail and more duplicate/closure policy decisions.
- **Hybrid:** period summary derived from entries; added complexity and reconciliation rules.

Separate sub-branch records, parent roll-up, and whether parent entries coexist require an explicit anti-double-counting rule. Currency and allowed precision/ranges require approval. No amount column precision or monthly uniqueness rule is selected here.

### Identity and person linkage

Store an application user and external/local identity reference separately from leadership/appointment data. A person/contact record does not grant system access. Whether one person profile can hold multiple concurrent assignments or link to more than one login requires a privacy and business-rule decision; avoid putting authentication secrets in a leadership profile.

### Audience targeting

Audience targets may refer to association, church, sub-branch, committee, or role. Each target must be validated against real records and publisher scope. A polymorphic `(target_type,target_id)` is easy to extend but weakens database foreign keys; typed target tables provide stronger integrity but more tables. Choose after BD-010/011 and architecture review.

## Migration and seed strategy (proposal)

1. After approvals, create versioned forward migrations with reviewable rollback/recovery notes; do not generate migrations from this draft.
2. Apply constraints and indexes only after the open cardinalities and decision rules are settled.
3. Keep reference data (committee types, named positions, approved expense categories, permission vocabulary) in deterministic versioned seeds or migration-managed reference data, with stable IDs/codes.
4. Do not seed real people, church financial data, credentials, or an Admin password. Use fictional demonstration records only after explicit approval and a documented reset procedure.
5. Test migrations against an empty database and a representative prior version; verify Unicode and decimal round trips.
6. Document backup/restore and migration failure recovery according to approved hosting and recovery targets.

## Approval gate

Before implementation, approve committee placement, leadership cardinality, finance granularity/scope/roll-up/currency, role/scope model, audience targeting, identity linkage, and database engine. Then update the dictionary and constraints/indexes document with exact field types, FKs, uniqueness, deletion behavior, and query indexes.
