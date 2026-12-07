# Prompt 02 Gate Specification

This note clarifies how to complete the product requirements prompt while business decisions are unresolved. It does not modify the source prompt pack or approve any business option.

## Safe continuation

Prompt 02 may produce a reviewable requirements baseline with conditional/Open items, because it requires each requirement to carry an Approved/Open status. This work does not resolve the wording in Prompt 01 that asks for decisions needed before Prompt 02; it interprets that as requiring blockers be explicit before requirements are finalized or implementation begins.

## Required handling

1. Every requirement has a unique ID, actor, preconditions, behavior, validation/error cases, authorization scope, acceptance criteria, priority, and status.
2. Mark as Open any behavior affected by an unresolved business decision and cite its BD ID in the status/blocker column.
3. Recommendations are not selected defaults. Do not write conditional options as though one were approved.
4. Capture requirements common to all options where safe (for example: history must be traceable, money must not use floating-point representation, and access must be checked server-side).
5. Keep concrete schema entities, uniqueness rules, API permissions, workflow states, and UI actions conceptual until architecture/data/permission approvals.
6. Use fictional data only in examples and tests. Do not invent numerical SLA, scale, RPO/RTO, or budget targets.
7. Do not create implementation tasks, application code, migrations, cloud resources, or real provider configuration in Prompt 02.

## Decision-dependent requirements

- Samilani instance scope/uniqueness: BD-005.
- Mandali/other role capabilities, organization scope and inheritance: BD-006 plus the permission matrix.
- Finance actions/visibility/review: BD-007; sub-branch roll-up: BD-008; record granularity: BD-014; currency and amount rules: BD-015.
- Leadership position requirements, multiplicity, vacancy, and overlap: BD-009.
- Announcement publishing and audience rules: BD-010.
- Event publishing, cancellation and audience rules: BD-011.
- Authentication lifecycle/provider: BD-012.
- Hosting, operational ownership, budget, scale, backup/recovery targets: BD-013.

Trace requirement IDs to modules, conceptual APIs/entities, test areas, and blockers in `decision-to-requirement-traceability.md` and `product-requirements.md`.
