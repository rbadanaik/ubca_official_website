# UBCA POC – Database Constraints and Indexes (Draft)

**Status:** Candidate rules only. No migrations or executable schema should be generated from this document until the identified decisions are approved.

## Candidate integrity rules

### Safe to carry forward as design principles

- Use stable primary keys; do not use names as keys.
- Use foreign keys for every approved non-polymorphic relationship.
- Church belongs to the association context; sub-branch has one parent church.
- Preserve references to operational/history records when a church, sub-branch, user, committee, or category is deactivated; do not hard-delete referenced history.
- Store effective-from/effective-to and status for appointments once date semantics are approved; history must remain queryable.
- Use Unicode-capable text storage.
- Use a database exact decimal/numeric type for money once precision/currency are approved; never binary floating point.
- Require audit metadata for administrative and financial changes as applicable.

### Constraints blocked on decisions

| Candidate constraint | Why blocked | Decision |
|---|---|---|
| Unique committee instance by type and organization scope | Scope and whether multiple instances are allowed are not selected. | BD-005 |
| Exactly one of association/church/sub-branch references on committee | Committee scope representation and allowed combinations are not selected. | BD-005 |
| Unique active appointment per position/scope | Multiple active holders and mandatory/vacancy rules are unresolved. | BD-009; BD-005 for committee scope |
| Non-overlapping appointment date ranges | Date overlap semantics and allowed concurrent appointments are unresolved. | BD-009 |
| Required position/appointment existence | Mandatory positions are unresolved. | BD-009 |
| Unique finance record per scope/month/category | Aggregate vs itemized/hybrid granularity and categories are unresolved. | BD-014 |
| Finance organization reference exclusivity | Sub-branch independence/parent roll-up policy is unresolved. | BD-008 |
| Amount precision, minimum, zero/negative rule | Currency and amount rules are unresolved. | BD-015 |
| Finance review/finalized immutability rules | Reviewer role, close/finalize semantics, correction behavior are unresolved. | BD-007, BD-014 |
| Announcement/event audience scope constraints | Target types, inheritance, and publisher rules unresolved. | BD-006, BD-010, BD-011 |
| Role/scope assignment uniqueness and temporal overlap | Roles, scopes, inheritance, and effective-date policy require matrix/design approval. | BD-006, BD-012 |

## Candidate indexes (validate with queries after implementation design)

These are performance hypotheses, not a finalized physical plan. Add indexes only for approved access patterns and verify against query plans/data sizes.

- Church: stable code (unique if approved), status, bilingual/search fields using appropriate collation/full-text strategy.
- SubBranch: parent church ID, stable code (scoped uniqueness if approved), status.
- ScopeAssignment: user ID, role ID, scope type/reference, active status/effective dates.
- Appointment/LeadershipAssignment: subject/profile ID, position/type, organization scope, status, effective date range.
- SamilaniCommittee: type, approved scope, status.
- Finance: organization scope, year/month or date period, category, record status as approved.
- Announcement/Event: publication/status, date range, audience target references.
- AuditEvent: timestamp, actor, action, target type/ID; consider retention/partition only if measured scale requires it.

## Query and security constraints

- Scope filters must be applied in backend query services; indexes are not authorization controls.
- Avoid queries that aggregate both parent and child finance records without an approved deduplication rule.
- Audit and report queries must apply authorized scope before data aggregation/export.
- Prefer typed foreign keys for audience/scope references; generic polymorphic `(type,id)` requires explicit integrity validation.
- Use parameterized queries and bounded pagination/search to avoid injection and unbounded scans.

## Deletion and retention

- Prefer status/deactivation for operational reference entities.
- Finance and appointment records should not be cascade-deleted from organization/user deactivation.
- Define audit, user, and finance retention after legal/operational review; no retention duration is assumed.
- Final FK `ON DELETE` behavior must be chosen by entity relationship during schema approval.
