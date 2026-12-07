# UBCA POC – UI/UX and Localization Guidelines

**Status:** Design draft; permission-driven actions and navigation remain subject to approval of the role-permission matrix and related business decisions.

## Product experience principles

- One responsive web application for Admin, committee roles, pastors/deacons, and church office bearers; not separate role-specific apps.
- Simple, low-training workflows with clear terminology and explicit distinction between church and sub-branch records.
- Navigation and actions reflect approved capabilities, but the backend remains the authorization boundary.
- Prefer readable summaries, tables, filters, and clear reporting periods over decorative charts.
- Provide clear loading, empty, success, validation, access-denied, and error states.
- Confirm destructive/high-impact actions; where operational history matters, prefer deactivation/correction over delete.
- Responsive desktop/tablet/mobile layouts, accessible labels, keyboard navigation, and readable contrast.

## Screen inventory (permission-dependent screens marked)

| Screen / flow | Primary users | Key behaviors | Open decision dependencies |
|---|---|---|---|
| Login / account recovery | All users | Sign in, safe error/recovery states | BD-012 provider and account lifecycle |
| Role-aware dashboard | All authorized users | Scoped metrics, upcoming events, recent announcements | BD-006–011, finance/report rules BD-007/008/014/015 |
| Church list/detail | Admin; other roles per matrix | Search, filter, view and permitted management | BD-006 and role matrix |
| Sub-branch management | Admin; other roles per matrix | Parent-linked list/detail/create/update/deactivate | BD-006, approved scope inheritance |
| Leadership and appointment management | Admin; explicitly authorized roles | Pastor/deacon and church office-bearer appointment history | BD-006, BD-009 |
| Samilani list/detail and appointments | Admin; assigned committee roles | Four committee types, six positions, instance/appointment management | BD-005, BD-006, BD-009 |
| Monthly collections | Explicitly authorized finance roles | Approved record granularity, scope and period | BD-007, BD-008, BD-014, BD-015 |
| Monthly expenses | Explicitly authorized finance roles | Categories, approved entry/correction workflow | BD-007, BD-008, BD-014, BD-015 |
| Financial summary/report | Explicitly authorized finance/report roles | Monthly/yearly totals and basic balance | BD-007, BD-008, BD-014, BD-015 |
| Announcements | Authorized authors/viewers | Bilingual content, audience and publication status | BD-006, BD-010 |
| Events/calendar | Authorized authors/viewers | Calendar/list/upcoming, bilingual content | BD-006, BD-011 |
| User/role/scope administration | Admin or explicitly approved account manager | Provision identity, role and scope separately from a person record | BD-006, BD-012 |
| Audit history | Admin/approved reviewer | Search protected administrative/security events | Permission matrix and retention policy |
| Profile/preferences/language | Authenticated users | Select English/Odia, permitted profile preferences | Provider and preference policy |

## Navigation model proposal

Common frame: association identity and language selector; navigation filtered for usability based on current permissions; current organization scope indicator; profile/session menu. A user should be able to tell whether a page represents association, church, sub-branch, or committee scope. Navigation must never imply access the backend does not grant.

Proposed information architecture: Dashboard; Organization; Leadership; Samilani; Finance; Announcements; Events; Reports; Administration; Audit. Visibility and action labels for each item remain conditional on the approved matrix.

## Localization and content

- English and Odia are available from the initial release.
- UI strings come from translation resources, not inline language conditionals.
- Bilingual business text uses explicit English/Odia fields where needed.
- Do not machine-translate official names, people names, church names, titles, or religious terms.
- Missing translations fall back gracefully and should not produce blank/ambiguous controls.
- Test Odia input, validation, search, tables, filters, exports, and print/PDF if those outputs are approved.
- Use Unicode-capable fonts and verify actual rendering; do not promise a PDF/export format before a font/rendering test.

## Wireframe-level page descriptions

### Role-aware dashboard

Top bar: page title, active scope label, language selector. Main area: a small number of permitted summary cards, scoped upcoming events and announcements, and relevant shortcuts. Empty states explain that no data exists or the user lacks access without disclosing protected records. Finance totals are shown only to roles with approved view permissions and must include period/scope labels.

### Organization directory

Search/filter row; table/list with bilingual name, code, status, and parent context. Details show church/sub-branch relationships and permitted actions. Deactivation requires confirmation and explains that history is retained. Direct requests for unauthorized organization IDs return a safe denial.

### Leadership/Samilani appointments

Position roster grouped by approved committee/organization scope; active and historical appointments visibly distinguished with effective dates. Forms validate date ranges and required fields under approved cardinality rules. Until BD-005/009 are approved, only static design patterns—not scope constraints or required-position indicators—are specified.

### Finance entry and summaries

Organization scope and period are visible before entry. Amount input uses the approved currency/precision and avoids floating-point assumptions. Corrections show traceability; reports label collections, expenses, and basic balance. Form fields, categories, transaction-level vs aggregate layout, review controls, and parent roll-up are blocked pending BD-007/008/014/015.

### Announcements and events

Bilingual editor with preview, audience selection restricted to authorized scope, status/date controls, and confirmation for publish/cancel/archive. Whether draft, approval, delegated publishing, or scheduling controls exist is open pending BD-010/011.

## Review gates

- Approve information architecture and screen inventory.
- Complete role-permission matrix before defining role-specific actions/navigation as final.
- Resolve committee placement and appointment rules before specifying roster constraints.
- Resolve finance decisions before finalizing entry forms/reports.
- Resolve identity/hosting before account recovery and deployment-specific UX.
- A visual prototype can be created only after architecture approval and must label unresolved behavior rather than choosing a silent default.
