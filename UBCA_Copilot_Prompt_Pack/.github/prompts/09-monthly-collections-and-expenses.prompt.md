# Prompt 09 – Monthly Collections and Expenses (POC Finance)

Implement only the approved basic financial tracking module.

## Collections
Capture the approved fields for church/sub-branch, month/year, amount, category if required, description/remarks, entry date, creator, and updater.

## Expenses
Capture church/sub-branch, month/year, expense category, description, amount, transaction date, remarks, optional supporting attachment, creator, and updater.

## Reporting
- monthly collections total
- monthly expenses total
- monthly balance (collections minus expenses)
- yearly summaries
- church-wise and sub-branch-wise summaries
- category-wise expense breakdown
- filters by organization and period

Clearly label the balance as a basic operational summary, not audited profit or a complete accounting result.

## Rules
- Use precise decimal monetary storage and validate currency/amount rules.
- Financial records must be scoped to the correct church/sub-branch.
- Enforce the approved role-permission matrix for create, view, edit, and review.
- Preserve who created and changed records.
- Corrections to finalized/closed records must be traceable.
- Prevent unauthorized cross-church visibility.
- Do not silently overwrite financial history.
- Do not invent approval thresholds or approval workflows.

## Explicit exclusions
No double-entry ledger, chart of accounts, bank reconciliation, tax engine, payment gateway, payroll, or full accounting package.

## Tests
Cover totals, month/year boundaries, decimal precision, negative/zero amount rules, duplicate handling, scope authorization, audit trail, correction behavior, and report filters.

Update `docs/finance-business-rules.md` and API documentation. Explain any unresolved policy before implementing it.
