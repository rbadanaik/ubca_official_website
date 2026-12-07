# Prompt 05 – UI/UX and English/Odia Design

Act as a product designer and UX architect.

Design one responsive web application with permission-driven navigation and dashboards. Do not create separate apps for Admin, pastors, and committee members.

## User experiences
- Admin: application-wide management and oversight.
- Mandali Samilani office bearer: second-highest access rank, with capabilities exactly as approved in the permission matrix.
- Other Samilani office bearers: committee-scoped access.
- Pastor/deacon: church/sub-branch-scoped experience.
- Church office bearers: church/sub-branch-scoped experience.

## Required screens
- Login and account recovery.
- Role-aware dashboard.
- Church list/detail and sub-branch management.
- Leadership and appointment management.
- Samilani list/detail and office-bearer management.
- Monthly collections.
- Monthly expenses.
- Financial summary/report.
- Announcements list/detail/create/edit (only for authorized roles).
- Event calendar/list/detail/create/edit (only for authorized roles).
- User/role/scope administration.
- Audit history for authorized users.
- Language selection and profile/preferences.

## UX requirements
- Simple, low-training interface suitable for church administration.
- Responsive desktop/tablet/mobile layouts.
- Clear empty, loading, success, validation, and error states.
- Confirmation for destructive or high-impact actions.
- Accessible labels, keyboard navigation, readable contrast.
- Do not show unauthorized data or actions.
- Clearly distinguish church from sub-branch data.
- Avoid unnecessary charts; prioritize useful summaries and tables.

## Localization
- English and Odia from day one.
- UI translations must use translation resources, not hardcoded conditional strings.
- Business records requiring bilingual display should have explicit English/Odia fields.
- Do not machine-translate official names or religious terms.
- Ensure Odia text works in forms, tables, search, exports, and print/PDF.
- Provide a mechanism to handle missing translations gracefully.

## Deliverables
Create/update `docs/ui-ux-guidelines.md`, screen inventory, navigation map, and wireframes or component-level descriptions. If the chosen stack supports a preview, create a non-production prototype only after architecture approval. Do not invent unresolved permission rules.
