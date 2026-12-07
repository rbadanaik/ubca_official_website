# UBCA POC – Development Readiness Gates

**Status:** Active gate checklist; no gate is considered passed until the project owner records approval in the decision register and permission matrix.

This document consolidates phase prerequisites. A draft, recommendation, or `OPEN` decision is not approval. No implementation or cloud resource creation is authorized by this checklist alone.

## Current readiness snapshot (2026-11-30)

- Repository contains prompt-pack and documentation only; no application source/build/test structure exists.
- Prompt 02 requirements are a conditional review draft (29 unique requirement IDs).
- Prompt 03 architecture is proposed; ADR-001/002 require approval. ADR-003 remains open for identity/hosting. ADR-004 is a proposed interpretation of workflow gates.
- Prompt 04 data model is conceptual; no migrations or entities are authorized.
- Prompt 05 UX materials are text-level drafts, including screen inventory, navigation map, guidelines, and text wireframes; not a visual prototype.
- Business decisions BD-005 through BD-015 remain open (11 decisions). The role-permission matrix template remains unapproved with unresolved cells.
- Prompt 06 foundation and all feature development are not started.

## Gate A – Requirements review (Prompt 02)

- [ ] Owner reviews `product-requirements.md` and `business-rules.md`.
- [ ] Requirement statuses and BD blockers are accepted; unresolved items remain Open.
- [ ] Acceptance criteria and traceability coverage are accepted.
- [ ] Non-functional unknowns (expected scale, recovery targets, exports) remain unknown until supplied.

**Can proceed while decisions are Open:** review/edit conditional documentation. Do not mark dependent behavior approved.

## Gate B – Architecture decision (Prompt 03)

- [ ] Project owner selects/revises the stack in ADR-001 after confirming maintainer capability.
- [ ] Project owner approves/revises the modular-monolith direction and boundaries in ADR-002.
- [ ] BD-012 identity provider and account lifecycle are selected.
- [ ] BD-013 hosting/deployment mode, provider/region if applicable, budget, operator, pilot vs demo-only, and expected scale are recorded.
- [ ] Security design and deployment overview are reviewed against these selections.

**Blocks:** executable foundation scaffolding that commits to a stack/provider and all deployment-specific configuration. Design comparison may continue before approval.

## Gate C – Data model (Prompt 04)

- [ ] BD-005 committee placement is approved by committee type/scope.
- [ ] BD-008 sub-branch finance independence and roll-up/no-double-counting policy is approved.
- [ ] BD-009 leadership requiredness, multiplicity, vacancy, and date-overlap policy is approved.
- [ ] BD-014 finance record granularity, categories, duplicates, and correction/finalization rules are approved.
- [ ] BD-015 currency, precision, and allowed amount rules are approved.
- [ ] Role/scope model and audience targeting dependencies are resolved sufficiently for referential integrity.
- [ ] Database design, dictionary, constraints, indexes, migration and seed strategy are reviewed and approved.

**Blocks:** schema, migrations, persistence entities, constraints, seed data, and finance/appointment persistence behavior.

## Gate D – UI/UX (Prompt 05)

- [ ] Owner reviews screen inventory, navigation map, UI guidelines, and text wireframes.
- [ ] Role-dependent navigation/actions remain provisional until the permission matrix is approved.
- [ ] Finance forms/reports remain provisional until BD-007/008/014/015 are approved.
- [ ] Samilani roster scope and appointment controls remain provisional until BD-005/009 are approved.
- [ ] Publishing workflows remain provisional until BD-010/011 are approved.
- [ ] Odia font, input, search, and approved print/export path are validated before promising report formats.

**Blocks:** production UI implementation of decision-dependent flows. A visual prototype would require explicit architecture approval and must show unresolved controls as placeholders.

## Gate E – Foundation (Prompt 06)

All of the following must be true before starting implementation:

- [ ] Gates A–D are reviewed; architecture and the applicable foundation decisions are explicitly approved.
- [ ] Stack and build/runtime versions are selected.
- [ ] Identity integration and local development configuration approach are selected; secrets remain external.
- [ ] Database engine and migration strategy are approved.
- [ ] Developer setup, test tooling, localization approach, CI, logging, and health-check scope are agreed.
- [ ] User explicitly authorizes implementation to begin.

Prompt 06 may implement foundation only; no business feature modules. Run and report the exact available checks.

## Gate F – Feature implementation (Prompts 07–11)

- [ ] Approved `role-permission-matrix.md` covers every role × action × scope, including church/sub-branch inheritance.
- [ ] BD-005 and BD-009 approved before Samilani/leadership features.
- [ ] BD-007, BD-008, BD-014, BD-015 approved before finance persistence, workflows, or reports.
- [ ] BD-010/011 and relevant audience/scope policy approved before announcement/event workflows.
- [ ] BD-006 and BD-012 approved before access-control/account administration implementation.
- [ ] Module-specific API contracts and tests are reviewed before their implementation.

## Gate G – QA and handover (Prompts 12–13)

- [ ] Requirements and acceptance criteria are approved and traceable to executed tests.
- [ ] Authorization coverage verifies every matrix action and scope, including direct API attempts.
- [ ] Functional, integrity, bilingual rendering, and security findings are reported with exact results.
- [ ] Critical/high defects are resolved or explicitly accepted by the owner; acceptance report records the decision.
- [ ] Hosting/operations, identity, Admin provisioning, backup and restore, monitoring, rollback, and demo data are approved.
- [ ] Backup restoration is exercised before any pilot; report exact test result. RPO/RTO targets are set only if the owner supplies them.
- [ ] No real personal/financial data or paid/production resources are used without explicit approval.
- [ ] Owner completes final go/no-go approval.

## Approval log

| Gate / decision | Approver | Date | Evidence or rationale | Status |
|---|---|---|---|---|
| Requirements baseline (Gate A) | Open | Open | Review `product-requirements.md` | Pending |
| ADR-001 technology stack | Open | Open | Review ADR-001 | Pending |
| ADR-002 application architecture | Open | Open | Review ADR-002 | Pending |
| Identity provider (BD-012) | Open | Open | Review ADR-003 | Pending |
| Hosting and operations (BD-013) | Open | Open | Review ADR-003 | Pending |
| Data model (Gate C) | Open | Open | Review database docs and BD-005/008/009/014/015 | Pending |
| Role-permission matrix | Open | Open | Complete and review matrix | Pending |
| UI/UX (Gate D) | Open | Open | Review UI docs | Pending |
| Implementation authorization (Gate E) | Open | Open | Explicit owner authorization | Pending |
