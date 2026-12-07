# Prompt 12 – End-to-End Testing, Security, and POC Acceptance

Act as a QA lead and application security reviewer.

Review the implemented POC against approved requirements and acceptance criteria.

## Functional coverage
- Admin login and full administration
- church and sub-branch management
- Samilani committee and six positions
- pastor/deacon assignments
- church office-bearer appointments
- monthly collections and expenses
- announcements and audience targeting
- event calendar and visibility
- role-specific dashboards and reports
- English/Odia localization

## Authorization coverage
Test every role against every protected module:
- allowed action
- denied action
- correct organization scope
- cross-church/sub-branch isolation
- inactive user behavior
- role/permission changes
- privilege escalation attempts
- direct API access bypassing the UI

## Data integrity
- historical appointment preservation
- financial correction traceability
- duplicate and invalid records
- date/time and month/year boundaries
- decimal amount precision
- audit completeness
- no unintended deletion

## Localization
- Odia input/storage/rendering
- English/Odia switching
- validation and error messages
- search behavior
- report and print output

## Security review
Assess authentication, password/session handling, authorization, input validation, file uploads, secrets, logging, sensitive-data exposure, dependency vulnerabilities, and backup/recovery readiness.

## Deliverables
Create/update:
- `docs/test-strategy.md`
- `docs/test-results.md`
- `docs/security-review.md`
- `docs/poc-acceptance-report.md`

Run tests that are feasible in the current environment. Report exact commands and results. Do not claim a test passed if it was not executed. List defects by severity and provide a prioritized remediation plan.

Do not add excluded features during remediation.
