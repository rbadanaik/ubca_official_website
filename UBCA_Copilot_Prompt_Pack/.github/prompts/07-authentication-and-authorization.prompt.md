# Prompt 07 – Authentication, Roles, Permissions, and Audit Foundation

Implement secure authentication and authorization based on approved `docs/role-permission-matrix.md`.

## Roles
- Admin: one initial super-administrator account with full application control.
- Mandali Samilani office bearer: second-highest access rank; exact permissions and scope as approved.
- Other Samilani office bearers.
- Pastor.
- Deacon.
- Church Secretary.
- Church Additional Secretary.
- Church Cashier.
- Church Additional Cashier.

Avoid creating redundant roles if the permission model can represent the same role safely. Keep committee/organization assignment separate from global role rank.

## Implement
- secure login/logout
- password hashing or approved identity-provider integration
- account activation/deactivation
- secure session/token lifecycle
- role and permission management
- user scope assignments to church/sub-branch/committee
- backend authorization middleware/policies
- least-privilege defaults
- audit events for login/security and administrative changes
- initial Admin provisioning through a secure documented process

## Security rules
- Never rely on frontend route hiding as authorization.
- Check permissions and scope for every protected API/action.
- Prevent privilege escalation and self-assignment of elevated roles.
- Do not expose secrets, password hashes, or unnecessary personal data.
- Do not hardcode the Admin password.
- Do not allow more than one Admin unless the user approves changing the single-Admin rule.

## Tests
Test role boundaries, organization scope, denied access, inactive users, privilege escalation, and unauthorized record access. Update `docs/role-permission-matrix.md` and `docs/security-design.md` to match the implementation.
