# UBCA POC – User Journeys

**Status:** Discovery draft. Journeys describe intended POC outcomes, not approved permissions. Any action marked permission-dependent must be mapped to the approved role-permission matrix before implementation.

## 1. Admin – configure the association and oversee records

1. Sign in through the selected identity mechanism.
2. Review an Admin dashboard showing only implemented, well-defined counts and reports.
3. Configure association settings and create/update/deactivate churches and optional sub-branches.
4. Provision a user identity and assign an approved role and organization/committee scope; avoid granting access merely because a person record exists.
3. Maintain committee and leadership appointments when authorized, preserving effective dates and history. **[BLOCKED: BD-005, BD-006, BD-009]**
4. Review permitted monthly collection/expense summaries and audit activity. **[BLOCKED: BD-007, BD-008, BD-014, BD-015; role matrix]**
5. Create or publish announcements/events only under the approved publisher rules. **[BLOCKED: BD-010, BD-011; role matrix]**

**Open dependencies:** Identity provider (BD-012); appointment cardinality (BD-009); finance rules (BD-007/008/014/015); publisher rules (BD-010/011).

## 2. Mandali Samilani office bearer – perform approved scoped duties

1. Sign in and see navigation/dashboard limited to assigned permissions and scope.
2. Review only the association/church/committee information explicitly granted by the approved matrix.
3. Perform an allowed read or management action on a relevant committee, church, leadership, or report record. **[BLOCKED: BD-005, BD-006; role matrix]**
4. Receive a clear denial for an action or organization outside assigned permissions; the denial must also be enforced by the backend/API.

**Open dependencies:** Exact capabilities and scope are unresolved (BD-006). Second-highest rank does not mean unrestricted administration.

## 3. Other Samilani office bearer – work within committee assignment

1. Sign in and view the assigned committee and relevant announcements/events.
2. Review or update only committee information for which an explicit permission exists. **[BLOCKED: BD-005, BD-006; role matrix]**
3. Do not access unrelated churches, committees, finance, or user administration unless specifically authorized.

**Open dependencies:** Committee placement (BD-005), other committee permissions and scope in the role matrix.

## 4. Pastor or deacon – view/manage approved local leadership information

1. Sign in with an identity linked to an approved assignment and church/sub-branch scope.
2. View local information, announcements, and events permitted for that role.
3. If approved, maintain only specified pastor/deacon assignment details; a profile/contact record alone does not grant system access. **[BLOCKED: BD-006, BD-009; role matrix]**
4. Be denied access to another church/sub-branch or protected finance/user functions when not authorized.

**Open dependencies:** Assignment cardinality/date rules (BD-009) and role permissions/scope.

## 5. Church office bearer – perform approved church administration

1. Sign in and view the assigned church/sub-branch and the relevant role-specific dashboard.
2. Perform only approved office-bearer actions for leadership, committee, finance, announcements, or events. **[BLOCKED: BD-005–BD-011; role matrix]**
3. Where authorized, enter or correct monthly finance data with creator/updater history and traceable correction behavior. **[BLOCKED: BD-007, BD-008, BD-014, BD-015; role matrix]**
4. View reports only for explicitly granted scope; no cross-church leakage or double-counted roll-up.

**Open dependencies:** Role-specific permissions and scope; finance entry/edit/review/view (BD-007); sub-branch roll-up (BD-008); granularity/currency (BD-014/015); publisher permissions (BD-010/011).

## Cross-cutting behavior

- English and Odia must be supported without machine-translating official names or religious terminology.
- Protected actions must be authorized on the server, not only hidden in navigation.
- Appointment and finance corrections must preserve traceable history.
- Organization hierarchy is UBCA → Church → optional Sub-branch; no District/Region journey is included.
- These journeys deliberately do not include family/member registry, membership workflows, full accounting, ticketing, or external notification providers.
