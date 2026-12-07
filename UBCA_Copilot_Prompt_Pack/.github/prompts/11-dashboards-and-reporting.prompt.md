# Prompt 11 – Dashboards and Basic Reporting

Implement role-specific dashboards and POC reports using approved requirements and permission rules.

## Admin dashboard
Show:
- total active churches
- total active sub-branches
- pastor and deacon counts
- active Samilani office-bearer counts by committee
- monthly collections
- monthly expenses
- monthly balance
- church/sub-branch financial overview
- upcoming events
- recent published announcements
- recent administrative/audit activity where authorized

## Mandali Samilani dashboard
Show only the association/church/committee and financial information permitted by its approved role and scope. Do not infer that second-highest rank means unrestricted access.

## Other user dashboards
Show only relevant church/sub-branch, committee, leadership, announcements, events, and explicitly permitted financial information.

## Reports
- church and sub-branch directory
- Samilani committee roster by type and position
- pastor/deacon listing
- church office-bearer listing
- monthly and yearly collection/expense summaries
- church/sub-branch comparisons
- upcoming/past events

## Requirements
- Every dashboard query and report must enforce backend authorization.
- Filters must not allow users to bypass scope restrictions.
- Support English/Odia labels and content.
- Provide export/print only where approved and ensure Odia fonts render correctly.
- Show clear reporting periods and data scope.
- Avoid misleading totals or double counting between parent church and sub-branch.

Test totals against known fixture data and test access restrictions. Document report definitions and aggregation rules.
