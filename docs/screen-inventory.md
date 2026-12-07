# UBCA POC – Screen Inventory

**Status:** Preliminary design inventory; actions and visibility are not approved until the role-permission matrix and related decisions are approved.

The dependency column names decisions that gate final behavior. If a dependency is still open, keep that screen/flow at design-draft status; do not implement its decision-dependent actions, forms, or data visibility.

| ID | Screen / flow | Purpose and key content | Actors | Open dependencies / guardrails |
|---|---|---|---|---|
| UI-001 | Sign-in and account recovery | Secure sign-in and safe failure/recovery flow | All users | BD-012; no self-registration. |
| UI-002 | Role-aware dashboard | Scope-labeled summary cards, relevant events/announcements, permitted shortcuts | All authorized users | BD-006–011 and finance BD-007/008/014/015; no data beyond scope. |
| UI-003 | Church directory and details | Search, filters, bilingual names, code, status, detail | Admin; other roles only as approved | BD-006 and role-permission matrix. |
| UI-004 | Sub-branch directory/details | Parent-child view, search, details, permitted maintenance | Admin; other roles only as approved | BD-006; scope inheritance. |
| UI-005 | Leadership roster and appointments | Pastor/deacon and office-bearer records, active/history views, effective dates | Admin; authorized scoped roles | BD-006, BD-009; do not mark positions required until approved. |
| UI-006 | Samilani directory and details | Four types, committee instance, six positions, appointment history | Admin; committee roles per approved policy | BD-005, BD-006, BD-009; instance placement unresolved. |
| UI-007 | Collections entry/list | Period, approved organization scope, amount, approved granularity | Authorized finance roles only | BD-007, BD-008, BD-014, BD-015. |
| UI-008 | Expenses entry/list | Period, category, amount, description, correction traceability | Authorized finance roles only | BD-007, BD-008, BD-014, BD-015. |
| UI-009 | Finance summary and reports | Monthly/yearly totals, category breakdown, basic balance | Authorized report roles only | BD-007/008/014/015; avoid double counting. |
| UI-010 | Announcements list/detail/editor | Bilingual content, audience, status, publication dates | Authorized authors/viewers | BD-006, BD-010; author/publisher lifecycle unresolved. |
| UI-011 | Events calendar/list/detail/editor | Bilingual event detail, date/time, venue, audience/status | Authorized authors/viewers | BD-006, BD-011; publishing and cancellation rules unresolved. |
| UI-012 | User, role, and scope administration | Identity linkage and approved role/scope assignment | Admin or explicitly authorized account manager | BD-006, BD-012; person entry alone grants no account. |
| UI-013 | Audit history | Protected administrative/security history | Admin or explicitly approved reviewer | Role matrix and audit retention decision. |
| UI-014 | Profile and language preferences | Language selection and permitted preferences | Authenticated users | Identity/session policy. |
| UI-015 | Help, access-denied, and error states | Clear recovery guidance without revealing protected data | All users | Must not leak whether inaccessible records exist. |

## Cross-screen requirements

- Show the current association/church/sub-branch/committee scope where relevant.
- English/Odia UI resources and Unicode-safe business text are required; do not machine-translate official terms/names.
- Unauthorized data/actions must not appear, and APIs must still enforce authorization independently.
- All operational history-sensitive actions should preserve history; destructive confirmations do not substitute for authorization.
- Excluded capabilities (family/member registry, membership workflows, full accounting, ticketing, external messaging, native apps) must not appear in the screen map.
