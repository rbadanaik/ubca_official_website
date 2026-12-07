# Prompt 04 – Database and Data Model Design

Act as a senior data architect. Use only approved requirements and business decisions.

Design a normalized, maintainable relational data model for the UBCA POC.

## Required concepts
- application users and authentication identity references
- roles, permissions, role-permission assignments
- user-to-organization/committee scope assignments
- association settings
- churches
- church sub-branches
- Samilani committee types and committee instances
- Samilani office-bearer positions and appointment history
- pastors and deacons, with assignment history
- church office-bearer positions and appointment history
- monthly collection records
- monthly expense records and categories
- announcements and audience targeting
- events and audience targeting
- audit events
- localization resources or bilingual business fields as appropriate

## Critical modeling constraints
- Do not create family, relationship, general congregation-member, or membership-lifecycle tables.
- Do not hardcode District/Region levels.
- Do not assume Samilani committee placement until the user has approved it. Model the selected scope explicitly and explain trade-offs.
- Preserve appointment history with effective-from/effective-to dates and status.
- Avoid storing role permissions only as frontend logic.
- Financial entries must have creator/updater timestamps and traceable correction behavior.
- Decide whether collections/expenses are entered per transaction or as one monthly aggregate only after checking approved requirements. Document the chosen model.
- Use stable IDs, foreign keys, unique constraints, indexes, and appropriate deletion rules.
- Store monetary values using a precise decimal type, never floating point.
- Use Unicode-capable text fields for Odia.

## Deliverables
Create/update:
- `docs/database-design.md`
- `docs/data-dictionary.md`
- `docs/database-constraints-and-indexes.md`
- ER diagram (Mermaid is acceptable)
- migration strategy
- seed/reference-data strategy

For every entity explain purpose, key fields, relationships, constraints, and sensitive fields. Include sample records using fictional data only.

Do not generate migrations or application entities until the data model is reviewed and approved.
