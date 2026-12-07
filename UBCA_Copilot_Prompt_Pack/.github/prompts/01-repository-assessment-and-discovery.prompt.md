# Prompt 01 – Repository Assessment and POC Discovery

Act as a senior business analyst and solution architect.

Inspect the repository, current documentation, source code, tests, and configuration. Do not implement application features.

## Tasks
1. Summarize the current repository state and identify any existing work worth preserving.
2. Compare existing requirements against the current UBCA POC scope in `.github/copilot-instructions.md`.
3. Create a scope-gap table with: area, current state, required POC state, action (retain/change/remove/defer), and rationale.
4. Identify conflicting or obsolete requirements, especially:
   - family and relationship management
   - general member registry
   - member registration and membership approvals
   - membership lifecycle/transfers
   - full accounting
   - assumed District/Region hierarchy
5. List all business decisions still open and explain why each affects product behavior, permissions, or data design.
6. Propose a small set of POC user journeys for Admin, Mandali Samilani office bearer, other Samilani office bearer, pastor/deacon, and church office bearer.
7. Recommend a POC acceptance checklist.

## Business questions that must remain open until approved
- Where are the four Samilani committees established: association, church, sub-branch, or a combination?
- What exact read/write/manage capabilities should Mandali Samilani office bearers have?
- Who can enter, edit, review, and view monthly collections and expenses?
- Do sub-branches have separate financial records, and how do they roll up to the parent church?
- Are pastor/deacon and church office-bearer positions mandatory? Can there be multiple people in a position?
- Who can create/publish notifications and events?
- What are hosting, operating budget, and identity-provider preferences?

## Deliverables
Create/update:
- `docs/scope-gap-analysis.md`
- `docs/business-decisions.md`
- `docs/poc-user-journeys.md`
- `docs/poc-acceptance-criteria.md`

Do not silently resolve open questions. Mark each as `OPEN`, include options and a recommendation, and ask the user to approve it.

Finish with a concise review summary and list of decisions needed before Prompt 02.
