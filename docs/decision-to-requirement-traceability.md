# Business Decision to Requirement Traceability

**Status:** Working trace for Prompt 02. `OPEN` is unapproved. Requirement IDs refer to `product-requirements.md` and `business-rules.md`.

| Decision | Decision status | Affected requirement(s) | Blocking prompts / gate |
|---|---|---|---|
| BD-001 – Initial Admin count | APPROVED | FR-ADM-001, FR-IAM-003, FR-AUD-001 | Prompts 02–07; implementation still awaits architecture/data approvals. |
| BD-002 – Mandali rank | APPROVED | FR-IAM-002, FR-DASH-001 | Prompts 02–07, 11; does not determine permissions. |
| BD-003 – Other-user access principle | APPROVED | FR-ORG-002, FR-SAM-002, FR-LEAD-001–002, FR-IAM-002, FR-FIN-001–003, FR-COM-001, FR-EVT-001, FR-DASH-001 | Prompts 02–12; concrete matrix is a blocker. |
| BD-004 – POC hierarchy | APPROVED | FR-ORG-001–002, FR-LEAD-001–002, FR-FIN-001–003 | Prompts 02–11; no District/Region levels. |
| BD-005 – Samilani placement | OPEN | FR-SAM-001–002, FR-IAM-002, FR-DASH-001; BR-O-001 | Prompts 02, 04, 05, 07, 08, 11. No schema scope/uniqueness constraints until approved. |
| BD-006 – Mandali capabilities and scope | OPEN | FR-ORG-002, FR-SAM-002, FR-LEAD-001–002, FR-IAM-002–003, FR-COM-001, FR-EVT-001, FR-DASH-001 | Prompts 02–12; complete role-permission matrix before authorization implementation. |
| BD-007 – Finance entry/edit/review/view | OPEN | FR-FIN-001–003, FR-IAM-002, FR-AUD-001, FR-DASH-001 | Prompts 02, 04, 05, 07, 09, 11, 12. Do not assign finance capabilities to roles. |
| BD-008 – Sub-branch financial records/roll-up | OPEN | FR-FIN-001–003, FR-DASH-001, NFR-AUD-001 | Prompts 02, 04, 09, 11, 12. Blocks schema and aggregation logic. |
| BD-009 – Leadership appointment cardinality | OPEN | FR-SAM-002, FR-LEAD-001–002 | Prompts 02, 04, 08, 12. Preserve history but do not assume mandatory/multiplicity/overlap rules. |
| BD-010 – Announcement publishing | OPEN | FR-COM-001, FR-IAM-002, FR-DASH-001 | Prompts 02, 05, 07, 10–12. Publisher/audience workflow not selected. |
| BD-011 – Event publishing | OPEN | FR-EVT-001, FR-IAM-002, FR-DASH-001 | Prompts 02, 05, 07, 10–12. Publisher/audience workflow not selected. |
| BD-012 – Authentication provider | OPEN | FR-IAM-001, FR-IAM-003, FR-ADM-001, NFR-SEC-001 | Prompts 02–03, 06–07, 12–13. Compare options; no provider configuration before approval. |
| BD-013 – Hosting, budget, operations | OPEN | FR-ADM-001, NFR-PERF-001, NFR-BCP-001, NFR-OBS-001, NFR-MNT-001 | Prompts 02–03, 06, 12–13. No paid deployment/resources or numerical targets without approval. |
| BD-014 – Finance granularity | OPEN | FR-FIN-001–003, FR-DASH-001, NFR-AUD-001 | Prompts 02, 04–05, 09, 11–12. Blocks entity cardinality and entry UX. |
| BD-015 – Currency and amount rules | OPEN | FR-FIN-001–003, FR-DASH-001 | Prompts 02, 04–05, 09, 11–12. INR remains unconfirmed. |
| BD-016 – English and Odia | APPROVED | FR-LOC-001, NFR-LOC-001, FR-COM-001, FR-EVT-001 | Prompts 02–13. Translation/content details still need design. |
| BD-017 – Family/relationship management | EXCLUDED | FR scope boundaries; BR-010 | Prompts 02–13. Must not be added. |
| BD-018 – General congregation/member registry | EXCLUDED | FR scope boundaries; FR-LEAD-001–002; BR-010 | Prompts 02–13. Leadership records do not imply a member registry. |
| BD-019 – Membership registration/lifecycle | EXCLUDED | FR-IAM-001; BR-010 | Prompts 02–13. No self-registration or membership workflow. |
| BD-020 – Full accounting | EXCLUDED | FR-FIN-001–003; BR-007, BR-010 | Prompts 02–13. Only approved basic monthly finance tracking. |
| BD-021 – External notification providers | DEFERRED | FR-COM-001, FR-EVT-001; BR-010 | Prompts 02, 03, 10, 13. No external provider integration in POC. |
| BD-022 – Event ticketing/registration | EXCLUDED | FR-EVT-001; BR-010 | Prompts 02–13. Events remain informational/calendar records. |

## Cross-cutting matrix blockers

The supplied role-permission template contains unresolved cells. These map primarily to FR-IAM-002/003 and the affected module requirements above. Before Prompt 07, approve every action and scope for Admin, Mandali, other Samilani office bearers, pastor, deacon, and church office-bearer roles. Also approve church-to-sub-branch inheritance rules. BD references do not replace completing the matrix.
