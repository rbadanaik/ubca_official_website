# UBCA POC – Approved Role and Permission Matrix

**Status:** Approved baseline for the initial local-only POC
**Approval source/date:** User selection in Copilot conversation, 2026-11-30 (“Admin-only all features”).
**Scope:** No non-Admin user receives application data access or actions until the user separately approves a revised matrix. This intentionally means the Mandali role's second-highest rank does not grant application access in this initial POC.

Legend: `A` = full access/management for the Admin; `—` = no access. Server-side authorization is required for every protected API and operation.

| Capability | Admin | Mandali Samilani office bearer | Other Samilani office bearer | Pastor | Deacon | Church Secretary | Additional Secretary | Cashier | Additional Cashier |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Sign in / view application data | A | — | — | — | — | — | — | — | — |
| Manage users, credentials, roles, and scopes | A | — | — | — | — | — | — | — | — |
| Manage association settings | A | — | — | — | — | — | — | — | — |
| Manage churches and sub-branches | A | — | — | — | — | — | — | — | — |
| View organization directory | A | — | — | — | — | — | — | — | — |
| Manage association-level Samilani committees and appointments | A | — | — | — | — | — | — | — | — |
| Manage pastor/deacon profiles and assignments | A | — | — | — | — | — | — | — | — |
| Manage church office-bearer appointments | A | — | — | — | — | — | — | — | — |
| Manage announcements and audiences | A | — | — | — | — | — | — | — | — |
| Manage events/calendar and audiences | A | — | — | — | — | — | — | — | — |
| View audit history | A | — | — | — | — | — | — | — | — |
| View reports and dashboards | A | — | — | — | — | — | — | — | — |
| Collections/expenses | Deferred; not in this POC | — | — | — | — | — | — | — | — |

## Scope and implementation rules

- Admin is the only provisioned application role in this POC. Do not seed non-Admin users or grant access from a person/appointment record.
- Authentication uses local application-managed credentials. Admin provisioning must use an externally supplied secret or a secure setup flow; never include a default password in source or seed data.
- Church-to-sub-branch reads/writes are Admin-only for the current POC. No non-Admin scope inheritance is enabled.
- Announcements and events are Admin-managed and published only by Admin. Their audience visibility must still be validated; since there are no authorized non-Admin app users in this baseline, public visibility must not be assumed.
- Finance is deferred and must not be implemented or represented as a live module.
- This matrix is the authorization source until replaced with an explicitly approved revision. Any permission expansion requires an update to this file and authorization tests before implementation.

## Deferred permission decisions

The user may later specify role × action × scope for Mandali, other Samilani office bearers, pastors/deacons, and church office-bearers. Until then all are denied. This is a conservative temporary POC product decision, not a claim that those roles should permanently lack access.