# ADR-004: Proposed Discovery and Design Gates

- **Status:** Proposed clarification; pending project-owner review
- **Date:** 2026-11-30

## Context

Prompt 01 asks for decisions needed before Prompt 02. Prompt 02 requires requirements to carry `Approved/Open` status, which permits a conditional requirements draft while some decisions remain unresolved. The existing instruction set did not state explicitly whether the analyst should pause all work or document conditional requirements.

## Proposed interpretation

1. Prompt 02 may produce a reviewable requirements baseline with explicit Open status, blocker IDs, and traceability. It does not approve any open choice.
2. Prompt 03 may compare architecture options and record a proposed recommendation, but identity/hosting and stack selections remain pending owner approval.
3. Prompt 04 may document conceptual entity alternatives and constraints blocked by open decisions; no schema/migrations are approved.
4. Prompt 05 may develop a conditional screen inventory and text-level design; no role-specific action is treated as approved.
5. Prompt 06 and later implementation prompts remain blocked until architecture, data model, and relevant role/finance/publishing choices are approved.

## Consequences

- Documentation can advance without silently turning a recommendation into policy.
- Requirements, ADRs, and designs must label decisions and blockers explicitly.
- Implementation cannot proceed on a decision-dependent requirement until an approval is recorded in the business decision register and permission matrix.

## Approval

- [ ] Project owner confirms that this is the intended interpretation of the prompt sequence.
- [ ] Project owner reviews/approves the Prompt 02 requirements baseline.
- [ ] Project owner approves/revises architecture recommendations before Prompt 04/06 gates.
