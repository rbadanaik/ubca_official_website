# UBCA POC – Business Decisions Register

This register must be maintained as decisions are made. `OPEN` means no implementation assumption is approved.

| ID | Decision | Current status | Notes/options |
|---|---|---|---|
| BD-001 | Initial Admin count | APPROVED | One Admin super-administrator with end-to-end application control. |
| BD-002 | Mandali Samilani rank | APPROVED | Mandali Samilani office bearers are second-highest after Admin. Exact capabilities remain separate. |
| BD-003 | Other user access | APPROVED | Other committee members, pastors, deacons, and church office bearers receive scoped permissions, not Admin-equivalent access. |
| BD-004 | POC hierarchy | APPROVED | UBCA → Church → optional Sub-branch. No District/Region levels in POC. |
| BD-005 | Samilani committee placement | OPEN | Decide association-level, church-level, sub-branch-level, or a combination. Do not assume one committee instance per church. |
| BD-006 | Mandali capabilities | OPEN | Define read/create/update/manage permissions and association-wide vs scoped visibility. |
| BD-007 | Finance entry permissions | OPEN | Define who can enter, edit, review, and view collections/expenses. |
| BD-008 | Sub-branch finance | OPEN | Separate records vs parent roll-up; define aggregation and avoid double counting. |
| BD-009 | Leadership appointment cardinality | OPEN | Define mandatory/optional positions and whether multiple active pastors/deacons or office bearers per position are allowed. |
| BD-010 | Announcement publishing | OPEN | Admin-only or delegated to approved roles. |
| BD-011 | Event publishing | OPEN | Admin-only or delegated to approved roles. |
| BD-012 | Authentication provider | OPEN | Evaluate local auth vs OIDC provider. |
| BD-013 | Hosting and budget | OPEN | Select after cost and operational comparison. |
| BD-014 | Finance record granularity | OPEN | Monthly aggregate only vs multiple entries per month; decide categories and correction policy. |
| BD-015 | Currency | PROPOSED | INR; confirm before implementation. |
| BD-016 | Language | APPROVED | English and Odia from day one. |
| BD-017 | Family/relationship management | EXCLUDED | Not part of POC. |
| BD-018 | General congregation/member registry | EXCLUDED | Not part of POC. |
| BD-019 | Membership registration/lifecycle | EXCLUDED | Not part of POC. |
| BD-020 | Full accounting | EXCLUDED | Basic monthly collections and expenses only. |
| BD-021 | External notification providers | DEFERRED | No SMS/WhatsApp/push integration in POC. |
| BD-022 | Event registration/ticketing | EXCLUDED | Not part of POC. |

When a decision is approved, record the date, decision owner, selected option, rationale, and affected requirements/schema/API/permissions.
