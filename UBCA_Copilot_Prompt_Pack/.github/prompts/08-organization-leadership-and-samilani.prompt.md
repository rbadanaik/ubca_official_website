# Prompt 08 – Organization, Church, Leadership, and Samilani Management

Implement the approved organization and leadership modules.

## Organization
- UBCA association configuration.
- Church create/view/update/deactivate.
- Church sub-branch create/view/update/deactivate.
- Parent-child relationship between church and sub-branch.
- Church and sub-branch bilingual names, code, address/contact, and status.
- Search, filtering, pagination, and detail views.

Do not add District or Region entities.

## Samilani committees
Support:
1. Mandali Samilani
2. Youth Samilani
3. Sundayschool Samilani
4. Mahila Samilani

Each committee has:
1. President
2. Vice-president
3. Secretary
4. Additional Secretary
5. Cashier
6. Additional Cashier

Use the approved committee placement rule. If still unresolved, stop before enforcing a scope rule and ask for clarification. Do not assume each committee exists at every church/sub-branch.

## Church/sub-branch leadership
Maintain pastor and deacon profiles and assignment history.

Maintain these church office-bearer positions:
- Secretary
- Additional Secretary
- Cashier
- Additional Cashier

Support approved rules for multiple appointments, vacant positions, and appointment dates. Preserve historical appointments.

## User access
Allow an authorized administrator to associate a login identity with an office-bearer appointment. Do not automatically grant access merely because a person is entered as a contact. Apply approved role/scope assignments.

## Validation and tests
- duplicate/overlapping appointments
- required vs optional positions according to approved rules
- historical assignment preservation
- cross-church access denial
- sub-branch scope behavior
- bilingual fields and search
- role-specific CRUD restrictions

Create/update API documentation and user guidance. Do not add family, general member, or relationship functionality.
