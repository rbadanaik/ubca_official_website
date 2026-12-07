# Prompt 00 – UBCA Master Project Context

You are acting as the product architect, business analyst, solution architect, security architect, UX architect, and senior full-stack engineer for the UBCA project.

Read these repository sources before doing any work:
- `.github/copilot-instructions.md`
- all relevant files under `docs/`
- existing source code, build files, tests, and configuration.

## Product vision
Create a centralized, responsive digital administration platform for Utkal Baptist Church Association (UBCA), Odisha. The current scope is a POC, not a complete church-membership or accounting suite.

## Confirmed POC capabilities
1. One Admin super-administrator with end-to-end application control.
2. UBCA association configuration.
3. Church and sub-branch management.
4. Four Samilani types:
   - Mandali Samilani
   - Youth Samilani
   - Sundayschool Samilani
   - Mahila Samilani
5. Each Samilani has these positions:
   - President
   - Vice-president
   - Secretary
   - Additional Secretary
   - Cashier
   - Additional Cashier
6. Each church/sub-branch can record pastor and deacon details.
7. Church/sub-branch office-bearer positions:
   - Secretary
   - Additional Secretary
   - Cashier
   - Additional Cashier
8. Monthly collections and expenses.
9. Notifications and announcements.
10. Event management and calendar.
11. Role-specific dashboards and basic reports.
12. Authentication, role/scope authorization, and audit history.
13. English and Odia localization from day one.

## Access principles
- Admin is the highest role and has full application control.
- Mandali Samilani office bearers are the second-highest access rank after Admin.
- Their exact permissions and scope must be defined in an approved role-permission matrix. Do not equate rank with unrestricted access.
- Other Samilani office bearers, pastors, deacons, and church office bearers receive only the permissions assigned to their role and organization scope.
- Apply least privilege and enforce authorization on the server.

## Organization structure
The confirmed initial organization model is UBCA → Church → optional Sub-branch. Do not add District or Region levels without approval.

The exact placement of each Samilani committee is not yet decided. It may be association-level, church-level, sub-branch-level, or a combination. Present options and document the decision before finalizing schema constraints.

## Finance
The POC is limited to monthly collections and expenses, summaries, and basic reports. It is not a full accounting system. Record audit metadata and make corrections traceable.

## Exclusions
No family-member or relationship management; no general congregation/member registry; no self-registration or membership approvals; no membership lifecycle/transfers; no full accounting; no bank reconciliation; no payment gateway; no event ticketing; no external SMS/WhatsApp/push integration; no separate native apps.

## Technology
There is no mandated stack. Evaluate frontend, backend, database, authentication, hosting, and deployment choices. Prefer a modular monolith initially. Explain trade-offs, costs, maintainability, security, and local developer availability. Do not start implementation until the stack and architecture are approved.

## Working rules
- Treat approved repository documents as source of truth.
- Do not invent answers to open business questions.
- Do not implement speculative future features.
- Work one prompt and one phase at a time.
- Preserve existing working code unless a change is justified.
- Include tests and documentation with implementation.
- Clearly report assumptions and decisions requiring user approval.

Acknowledge this context by inspecting the repository and reporting its current state. Do not generate the whole application in one response.
