# UBCA POC – Acceptance Criteria (Discovery Draft)

**Status:** Proposed checklist for review; not a release approval. Functional behavior dependent on unresolved decisions remains blocked until those decisions are approved.

## Product scope and exclusions

- [ ] POC supports one initial Admin super-administrator, UBCA settings, churches, and optional sub-branches.
- [ ] POC supports the four Samilani types and their six named positions, using only an approved committee placement rule. (Blocked by BD-005; role-dependent actions by BD-006.)
- [ ] POC supports pastor/deacon and four church office-bearer positions with approved appointment/cardinality rules and preserved history. (Blocked by BD-009; permissions by BD-006.)
- [ ] POC supports basic monthly collections/expenses and summaries only; it is not represented as full accounting or audited profit. (Blocked by BD-007, BD-008, BD-014, BD-015.)
- [ ] POC supports announcements, events/calendar, role/scope-aware dashboards and reports. (Publisher/audience behavior blocked by BD-010 and BD-011; visibility by BD-006.)
- [ ] English and Odia work from initial release in UI and appropriate business fields/reports.
- [ ] No family/relationship management, general member registry, membership lifecycle, District/Region entities, full accounting, ticketing, external SMS/WhatsApp/push, or native mobile app is introduced.

## Authorization and privacy

- [ ] An approved role-permission matrix specifies actions and scopes for every role and protected module. (Blocked by BD-006, BD-007, BD-010, BD-011 and unresolved role-matrix cells.)
- [ ] Every protected API/action verifies both permission and assigned organization/committee scope server-side.
- [ ] Direct API attempts cannot bypass UI restrictions; cross-church/sub-branch access is denied.
- [ ] Inactive users and unauthorized privilege changes are handled safely; users cannot self-assign elevated roles.
- [ ] The single initial Admin is provisioned securely without a hardcoded credential.
- [ ] Sensitive data and secrets are not exposed in logs, responses, or source control.

## Organization, committees, and leadership

- [ ] Organization hierarchy is limited to UBCA → Church → optional Sub-branch.
- [ ] Church/sub-branch data has stable identifiers and bilingual names where required.
- [ ] Committee instance placement follows the approved BD-005 rule; unsupported scopes cannot be created. (Blocked by BD-005.)
- [ ] Appointment history and effective dates are retained; overlapping/duplicate assignments follow approved BD-009 rules. (Blocked by BD-009.)
- [ ] A person/contact record does not automatically grant login access or permissions.

## Finance

- [ ] Finance scope, roles/actions, record granularity, currency, and sub-branch roll-up rules are approved before implementation. (Blocked by BD-007, BD-008, BD-014, BD-015.)
- [ ] Amounts use precise decimal storage and approved validation rules.
- [ ] Monthly/yearly totals and balance match known fictional fixture data and never double-count parent/sub-branch records.
- [ ] Balance is labelled as a basic operational summary (collections minus expenses), not audited accounting profit.
- [ ] Create/update metadata is preserved and corrections to finalized records are traceable.
- [ ] Unauthorized finance access and cross-organization visibility are denied.

## Communications and events

- [ ] Publisher permissions, audience types, and draft/publish/edit/archive/cancel behavior are approved. (Blocked by BD-010 and BD-011; scope by BD-006.)
- [ ] Audience targeting and date/time validation are enforced on the backend.
- [ ] Unauthorized users cannot create, edit, publish, or view restricted content.
- [ ] English/Odia content renders correctly; no excluded external provider or event-ticketing workflow is present.

## Usability, reliability, and operations

- [ ] Responsive web layouts support desktop, tablet, and mobile viewports.
- [ ] Forms and workflows expose accessible labels, keyboard navigation, validation, loading, empty, success, and error states.
- [ ] Odia text can be entered, stored, searched, displayed, exported/printed where approved, without corruption.
- [ ] Developer setup, configuration, migration, test, and secure Admin-provisioning instructions are documented.
- [ ] Backup/recovery, logging, health checks, and hosting decisions are documented to the approved operational expectations.
- [ ] Automated tests cover business rules, authorization/scope boundaries, data integrity, localization, and key user journeys.
- [ ] Exact test commands/results and known defects are reported; no unrun test is claimed as passing.

## Required approvals before design/implementation gates

- [ ] Business decisions BD-005 through BD-015 resolved or explicitly deferred/excluded from the current phase, with affected requirements gated.
- [ ] Role-permission matrix and scope inheritance rules approved. (Blocked by BD-006, BD-007, BD-010, BD-011.)
- [ ] Product requirements and non-functional requirements approved; expected scale and numerical targets confirmed rather than invented.
- [ ] Architecture/technology recommendation and identity/hosting choices approved before Prompt 06.
- [ ] Data model, committee placement, finance granularity, and roll-up behavior approved before schema/migrations. (Blocked by BD-005, BD-008, BD-009, BD-014, BD-015.)
- [ ] UI navigation and permission-driven screen behavior reviewed before any optional prototype.

## Decision blockers requiring owner input

The current 11 open decisions are BD-005 through BD-015. They are not all required to be resolved for every documentation activity, but each must be approved before implementing or finalizing the affected behavior: BD-005 committee placement; BD-006 Mandali capabilities/scope; BD-007 finance permissions; BD-008 sub-branch finance roll-up; BD-009 leadership cardinality; BD-010 announcement publishing; BD-011 event publishing; BD-012 identity provider; BD-013 hosting/budget/operations; BD-014 finance granularity; BD-015 currency/amount rules. See `development-readiness-gate.md` for phase-specific gates and approval log.

Before a pilot, a backup restoration must be exercised and the exact result recorded; the requirement does not assert an unapproved numerical recovery target.
