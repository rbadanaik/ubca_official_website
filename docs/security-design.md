# UBCA POC – Security Design Proposal

**Status:** Design draft; identity provider and role-permission policy are not approved. No security implementation has been performed.

## Security objectives

- Protect association, leadership, and finance information from unauthorized disclosure or change.
- Enforce least privilege and organization/committee scope on the server for every protected operation.
- Prevent privilege escalation and preserve administrative, appointment, and finance correction history.
- Avoid collecting or exposing data outside the POC scope; use fictional data for demonstrations/tests.
- Support secure operation within the hosting budget/operational capability ultimately approved.

## Trust boundaries and data flow

1. Browser/client is untrusted. UI visibility is for usability only.
2. API boundary authenticates the request and applies backend authorization before data access or mutation.
3. Domain services validate inputs and business constraints, which must be finalized only after open decisions are approved.
4. Relational storage is private to the application; database credentials are least-privilege and externally configured.
5. Identity provider and hosting/network boundaries are TBD pending BD-012 and BD-013.
6. Logs/audit records are separate concerns: audit records capture actor/action/target/time/outcome; diagnostic logs must avoid tokens, passwords, and unnecessary personal/financial content.

## Authentication (local credentials approved; detailed controls required)

- BD-012 is APPROVED for local application-managed credentials. This avoids a paid identity service and works in the local-only POC.
- Secure password hashing, safe Admin provisioning, account recovery, session lifecycle, rate limiting, and an MFA decision remain mandatory design items. Local credentials increase application security responsibility; no default password is allowed.
- Do not use self-registration. Do not hardcode, log, or commit Admin credentials. Provision the one initial Admin through a documented secure process.
- MFA availability and enforcement are not specified; confirm as part of provider decision and risk acceptance.

## Authorization (Admin-only matrix approved)

- Use a centralized policy abstraction, but invoke it at every API/action and in scoped data queries.
- Check both the requested action and assigned organization/committee scope; fail closed on missing/ambiguous policy.
- Do not infer access from role rank, a contact/person record, committee membership text, or frontend navigation.
- Prevent self-assignment of elevated roles and unauthorized changes to role/scope assignments.
- Cross-church and cross-sub-branch reads/writes must be denied unless explicit scope inheritance is approved.
- The approved initial matrix grants application access to Admin only. All non-Admin roles are denied until an explicitly approved matrix revision.
- Finance is deferred (BD-007/008/014/015); do not implement or expose finance endpoints in this increment.
- Announcements/events are Admin-managed and published only by Admin (BD-010/011); audience targeting must not imply public access.

## Input, output, and data protection

- Validate and normalize all inputs at server boundaries; use parameterized database operations and context-appropriate output encoding.
- Protect bilingual/Unicode text without translating official names or religious terms automatically.
- Use precise decimal storage for money once currency/precision is approved; do not use binary floating-point representation.
- Avoid unnecessary personal data. Do not create excluded family/member registry data.
- Avoid hard deletion of operational/financial/history records; use deactivation and traceable corrections under approved rules.
- Attachments are not a settled requirement; if later approved, restrict file types/size, store privately, scan where feasible, and authorize download by record scope.

## Audit and logging

- Record relevant authentication/security events and administrative changes with actor, timestamp, action, target, and outcome.
- Record finance/appointment corrections sufficiently to reconstruct history after applicable decisions are approved.
- Never log passwords, tokens, secrets, or full sensitive request bodies.
- Restrict audit viewing and operational log access; exact audit viewer role and retention remain to be decided.

## Deployment and operations (local-only approved)

- Local-only development/demo is approved. Any future remotely accessible deployment must require HTTPS and secure headers, and needs separate hosting/security approval.
- Keep secrets in the approved environment's secret configuration, not source control or `.env` files committed with values.
- Use least-privilege database/service identities, patch dependencies, and document backup/restore and incident response.
- Do not create cloud resources or public deployment. A future remote deployment requires explicit provider, region, budget, operator, and environment approval.
- Do not invent availability, RPO/RTO, or performance targets.

## Security verification gates

Before pilot, test authentication/session expiry and inactive accounts; every role/action/scope allow/deny case; direct API access; privilege escalation; validation and injection defenses; secret/log redaction; audit completeness; backup/restore; and dependency security. Report exact commands and findings; do not claim unrun checks pass.

## Security-to-permission traceability

| Security control | Permission-matrix capability / rows | Blocking decision(s) |
|---|---|---|
| Role and scope enforcement for church/committee operations | Manage churches/sub-branches; directory; Samilani appointments; pastor/deacon assignments; church office bearers | BD-005, BD-006 |
| Finance authorization and least privilege | Enter/edit collections; enter/edit expenses; view financial summaries; review/finalize if approved | BD-007, BD-008, BD-014, BD-015 |
| Publisher and audience authorization | Publish announcements; create/publish events; target audiences | BD-006, BD-010, BD-011 |
| Privileged account/role assignment and escalation prevention | Manage users and roles; user scope assignments | BD-006, BD-012 |
| Audit confidentiality and report access | View audit history; view association-wide reports | BD-006 and approved matrix; retention/viewer policy must also be set |

This table does not assign permissions. The authoritative matrix must replace all unresolved cells and state scope and inheritance before authorization code is implemented.
