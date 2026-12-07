# UBCA – Permanent GitHub Copilot Project Instructions

## Project purpose
Build a centralized, responsive church and association administration platform for Utkal Baptist Church Association (UBCA), Odisha. The current delivery target is a focused POC, designed so later phases can expand without unnecessary complexity.

## Source of truth and precedence
1. The latest approved requirements and decisions in `docs/` are authoritative.
2. This file and `.github/prompts/00-master-project-context.prompt.md` define durable project context.
3. A newer explicitly approved decision supersedes an older conflicting requirement.
4. Do not infer approval from an unanswered question, generated suggestion, or temporary prototype default.
5. If documents conflict, stop and report the conflict before implementing affected functionality.

## Confirmed POC scope
- One Admin super-administrator with end-to-end application control.
- UBCA association configuration.
- Churches and their sub-branches.
- Four Samilani types: Mandali, Youth, Sundayschool, Mahila.
- Six positions per Samilani: President, Vice-president, Secretary, Additional Secretary, Cashier, Additional Cashier.
- Church/sub-branch pastors and deacons.
- Church/sub-branch office bearers: Secretary, Additional Secretary, Cashier, Additional Cashier.
- Monthly collections and expenses.
- Notifications and announcements.
- Events and calendar.
- Dashboards and basic reports.
- Authentication, role-based and organization-scoped authorization, audit history.
- English and Odia support from the foundation.

## Explicitly out of scope for this POC
Do not build:
- Family-member management or family relationship mapping.
- General congregation/member registry.
- Member self-registration or member approval workflow.
- Membership lifecycle, transfer, or membership-card features.
- Full accounting, double-entry ledger, bank reconciliation, payment gateway, or complex financial approvals.
- Event registration/ticketing.
- SMS, WhatsApp, or paid push-provider integration.
- District/region/association sub-hierarchies not approved by the user.
- Separate native mobile applications.

Do not create family, relationship, or general member tables "for future use". Future extensibility must not become speculative implementation.

## User roles and access
- Admin: exactly one initial super-administrator account; full application control.
- Mandali Samilani committee office bearers: second-highest access rank after Admin. The precise capabilities and whether this applies at association-wide or church scope must follow approved `docs/role-permission-matrix.md`. If not decided, document options and ask; do not grant unrestricted Admin-equivalent access.
- Other Samilani office bearers, pastors, deacons, and church office bearers: least-privilege access scoped to their assigned church, sub-branch, committee, and role.
- Do not assume all committee members have identical permissions.
- Enforce authorization in backend/API/service layer on every protected operation. UI hiding is not security.
- Keep roles, permissions, and scope assignments data-driven/configurable where practical.

## Organization and records
- POC hierarchy is UBCA → Church → optional Sub-branch.
- Do not assume District or Region entities.
- The Samilani-to-church/sub-branch relationship is unresolved until approved. Model it flexibly and document the selected rule.
- Maintain historical appointment/assignment records. Do not overwrite a prior appointment when a new office bearer takes over.
- Support bilingual English/Odia names and text.
- Use stable identifiers; do not use names as primary keys.
- Avoid hard deletion of operational, financial, or historical records; use status/deactivation and traceable correction patterns.

## Financial scope
- Record monthly collections and expenses at the approved church/sub-branch scope.
- Provide monthly/yearly and church/sub-branch summaries, category breakdowns, and collections-minus-expenses balance.
- Keep financial permissions explicit.
- Maintain who created/updated a record and when.
- Corrections to finalized records must be traceable.
- Do not implement double-entry accounting or imply that the POC is a complete accounting system.

## Language and localization
- English and Odia are required from day one.
- Use Unicode-safe storage and rendering.
- Separate UI translation resources from bilingual business data.
- Do not machine-translate official names, personal names, church names, titles, or religious terminology.
- Ensure Odia fonts/rendering are considered for reports, PDFs, and printing.

## Architecture and engineering
- No fixed technology stack has been mandated. Evaluate options and document a recommendation before implementation.
- Prefer a modular monolith for the POC unless evidence supports another architecture.
- Avoid microservices, Kubernetes, Kafka, and unnecessary infrastructure.
- Use clear module boundaries, validation, error handling, logging, and secure configuration.
- Keep secrets out of source control.
- Provide API contracts and migrations where applicable.
- Include automated tests for business rules, authorization, validation, and key user journeys.
- Do not introduce dependencies without explaining their purpose and maintenance implications.

## Copilot working method
- Work incrementally, one approved prompt/phase at a time.
- Before significant edits, inspect relevant code and explain the proposed change.
- Do not rewrite stable existing code unnecessarily.
- Do not fabricate requirements or data.
- Identify assumptions, risks, and unresolved decisions.
- Update documentation and tests alongside implementation.
- After each task, report: files changed, behavior added, tests run/results, migration/configuration impact, security implications, and remaining work.
- Do not claim tests pass unless they were actually run and their results inspected.
