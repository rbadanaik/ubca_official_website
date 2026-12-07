# UBCA Copilot Prompt Pack

This pack is the working prompt set for the **Utkal Baptist Church Association (UBCA)** POC.

## How to use it

1. Open your UBCA repository in VS Code.
2. Copy `.github/copilot-instructions.md` and `.github/prompts/` into the repository. Merge with existing files rather than blindly overwriting valuable project-specific instructions.
3. Start GitHub Copilot Chat in **Agent mode**.
4. Run the prompts in numerical order, one at a time.
5. Review Copilot's proposed documents and code before approving changes.
6. Do not skip the approval gates in the prompts.

### Handling open decisions during discovery

Prompt 01 asks that business decisions be listed before Prompt 02. Prompt 02 also allows requirements to be marked `Open`. These instructions are reconciled as follows: Prompt 02 may produce a reviewable, conditional requirements baseline while decisions remain open, but every affected requirement must cite its blocking decision and must not encode a recommendation as an approved default. Requirements and design remain subject to user approval; do not begin implementation, finalize affected schema constraints, or select identity/hosting options until the relevant decisions are explicitly approved.

Start with:

- `.github/prompts/00-master-project-context.prompt.md`
- Then `.github/prompts/01-repository-assessment-and-discovery.prompt.md`

After reviewing the output, continue with prompts 02–13.

## Prompt execution rules

- Prompts 00–05 are primarily planning and design. Do not permit implementation before the requirements, permissions, architecture, and data model are reviewed.
- Prompts 06–13 implement the POC incrementally.
- Use a new Copilot Chat session when useful, but keep the repository instructions and approved `docs/` files current. The repository—not chat history—is the source of truth.
- Ask Copilot to summarize changed files, decisions, tests, and unresolved items after every prompt.

## POC scope at a glance

Included:
- One Admin super-administrator account.
- Association, churches, and church sub-branches.
- Mandali, Youth, Sundayschool, and Mahila Samilani committees.
- Six committee positions for each Samilani.
- Church pastors, deacons, and four church office-bearer positions.
- Monthly church/sub-branch collections and expenses.
- Notifications/announcements.
- Events and calendar.
- Role- and scope-based access, audit trail, English/Odia localization, dashboards and basic reports.

Excluded from the POC:
- Family records and family relationships.
- General congregation/member registry.
- Member self-registration or membership approval.
- Membership lifecycle and transfers.
- Full/double-entry accounting, bank reconciliation, payment gateways.
- Event ticketing/registration.
- SMS/WhatsApp/push-provider integration.
- Unapproved district/region hierarchy.

## Important unresolved decisions

Do not invent answers for these:
1. Whether each of the four Samilani committees exists at every church, every sub-branch, only at association level, or in a combination.
2. Exact permissions of Mandali Samilani office bearers beyond their second-highest role rank.
3. Who may enter, edit, review, and view church/sub-branch financial records.
4. Whether church/sub-branch leadership positions are mandatory or optional, and whether multiple appointments to a position are allowed.
5. Whether sub-branches have independent financial records or roll up to the parent church.
6. Whether notifications/events can be created by authorized church/committee users or Admin only.
7. Hosting provider, budget, and identity-provider choice.

Copilot must document options and ask for decisions where these materially affect implementation. For a POC prototype, it may propose a clearly labelled temporary default, but must not treat it as an approved business rule.
