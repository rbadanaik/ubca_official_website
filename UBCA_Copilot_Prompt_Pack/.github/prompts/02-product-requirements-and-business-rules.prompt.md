# Prompt 02 – Product Requirements and Business Rules

Using the approved scope and decisions in `docs/`, create a complete but POC-sized requirements baseline. Decisions may remain `OPEN` during this documentation phase: mark every dependent requirement `Open`, cite its blocking decision ID, and do not encode a proposed option as approved. Do not begin implementation or finalize decision-dependent architecture/schema constraints until the relevant approvals are recorded.

## Required functional areas
1. Admin account and application administration.
2. Church and sub-branch management.
3. Four Samilani committee types and their office-bearer appointments.
4. Pastor and deacon records/assignments.
5. Church office-bearer appointments.
6. Monthly collections.
7. Monthly expenses.
8. Notifications and announcements.
9. Events and calendar.
10. Role-specific dashboards and reports.
11. English/Odia localization.
12. Audit history and security.

## Required documentation
Create/update:
- `docs/product-requirements.md`
- `docs/business-rules.md`
- `docs/business-decisions.md`
- `docs/poc-acceptance-criteria.md`

For every requirement include:
- unique ID
- description
- actor/role
- preconditions
- expected behavior
- validation and error cases
- authorization scope
- acceptance criteria
- priority (Must/Should/Could)
- status (Approved/Open)

For each `Open` requirement, identify the unresolved business decision(s) and state which behavior/design is blocked. Requirements that remain valid regardless of the open decision may be recorded as `Approved` only when supported by an explicitly approved source document. Keep data model/API/entity references conceptual where a decision has not been made.

## Business rules
- One initial Admin super-administrator account.
- Mandali Samilani office bearers rank second after Admin; exact permissions must follow approved permission matrix.
- The four Samilani committees each have six named positions.
- Church/sub-branch leadership includes pastors, deacons, and four named church office-bearer positions.
- Preserve appointment history and effective dates.
- Financial records are monthly collections and expenses only.
- Monthly balance is collections minus expenses; clearly label it as a basic summary, not audited accounting profit.
- Notifications and events are visible only to authorized target audiences.
- English and Odia are supported from initial release.
- No family, relationship, general-member, or membership-lifecycle features.

## Non-functional requirements
Specify POC-appropriate requirements for:
- security and privacy
- accessibility and responsive design
- localization and Unicode
- performance for expected POC usage (ask for expected scale if necessary)
- backup/recovery
- auditability
- maintainability
- observability
- data export/printing where required

Do not invent numerical SLAs or scale targets. Mark unknowns for confirmation.

Produce a traceability matrix linking requirements to modules, APIs, data entities, and tests. Do not begin coding.
