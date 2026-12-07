# UBCA POC – Navigation Map

**Status:** Proposed information architecture; role-specific visibility is conditional on an approved role-permission matrix.

```mermaid
flowchart TD
    Login[Sign in] --> Home[Role-aware dashboard]
    Home --> Org[Organization]
    Org --> Church[Church directory/details]
    Church --> Branch[Sub-branch details]
    Home --> Lead[Leadership and appointments]
    Home --> Sam[Samilani committees]
    Home --> Finance[Finance]
    Finance --> Coll[Collections]
    Finance --> Exp[Expenses]
    Finance --> Reports[Finance summaries/reports]
    Home --> Comms[Announcements]
    Home --> Events[Events/calendar]
    Home --> Reports
    Home --> Admin[Administration]
    Admin --> Users[Users, roles, scopes]
    Admin --> Audit[Audit history]
    Home --> Profile[Profile and preferences]
    Profile --> Language[English/Odia selection]
```

## Proposed global shell

- **Header:** UBCA identity, current organization scope indicator, language selector, profile/session actions.
- **Primary navigation:** Dashboard; Organization; Leadership; Samilani; Finance; Announcements; Events; Reports.
- **Administration group:** Users/roles/scopes and audit history only for users whose approved permissions allow access.
- **Scope context:** Every organization-bound page clearly indicates association, church, sub-branch, or committee context; do not invent scope level for a Samilani committee before BD-005 is approved.

## Conditional navigation rules

1. Navigation visibility is a usability aid only; every route/API/query enforces backend permission and scope.
2. Do not equate Mandali rank with Admin-equivalent navigation (BD-006).
3. Finance links and metrics appear only for approved finance-view permissions (BD-007); period/scope aggregation awaits BD-008/014/015.
4. Create/edit/publish controls for announcements/events await BD-010/011.
5. Leadership and committee management controls await BD-005/006/009.
6. Language selection must not alter authorization or record scope.

## Mobile behavior

Use a compact navigation drawer or equivalent responsive navigation, retain visible scope context, and keep high-frequency actions reachable without hiding authorization/error feedback. Final responsive behavior should be reviewed against the UI design and accessibility target before implementation.
