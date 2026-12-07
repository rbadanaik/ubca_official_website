# UBCA POC – Role and Permission Matrix (Template)

Complete and approve this matrix before implementing authorization. Do not infer permission from role rank alone.

Legend: `A` = Admin full control; `R` = read; `C` = create; `U` = update; `D` = deactivate; `—` = no access; `OPEN` = decision required.

| Capability | Admin | Mandali Samilani office bearer | Other Samilani office bearer | Pastor/Deacon | Church office bearer |
|---|---:|---:|---:|---:|---:|
| Manage users and roles | A | OPEN | — | — | — |
| Manage churches/sub-branches | A | OPEN | — | OPEN | OPEN |
| View church directory | A | OPEN | OPEN | Scoped | Scoped |
| Manage Samilani appointments | A | OPEN | Scoped/OPEN | — | — |
| Manage pastor/deacon assignments | A | OPEN | — | OPEN | OPEN |
| Manage church office bearers | A | OPEN | — | OPEN | OPEN |
| Enter collections | A | OPEN | — | OPEN | OPEN |
| Edit collections | A | OPEN | — | OPEN | OPEN |
| View financial summaries | A | OPEN | OPEN | OPEN | OPEN |
| Enter expenses | A | OPEN | — | OPEN | OPEN |
| Edit expenses | A | OPEN | — | OPEN | OPEN |
| Publish announcements | A | OPEN | OPEN | OPEN | OPEN |
| Create/publish events | A | OPEN | OPEN | OPEN | OPEN |
| View audit history | A | OPEN | — | — | — |
| View association-wide reports | A | OPEN | — | — | — |

## Required scope rules
For each non-Admin permission, specify whether it applies to:
- all UBCA
- assigned church only
- assigned sub-branch only
- assigned committee only
- a combination

## Approval checklist
- [ ] Mandali Samilani role capabilities approved.
- [ ] Other committee role capabilities approved.
- [ ] Pastor/deacon permissions approved.
- [ ] Church office-bearer permissions approved.
- [ ] Financial entry/edit/view permissions approved.
- [ ] Announcement/event publishing permissions approved.
- [ ] Scope inheritance from church to sub-branch explicitly defined.
- [ ] Backend authorization tests mapped to every permission.
