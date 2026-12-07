# UBCA POC – Text Wireframes

**Status:** Conceptual wireframes only. Not a visual prototype and not final interaction approval. Role-dependent controls are conditional on the approved permission matrix.

## Global application shell

```text
┌─────────────────────────────────────────────────────────────────────┐
│ UBCA  | Current scope: [Association / Church / Sub-branch] | EN / ଓଡ଼ିଆ | Profile │
├──────────────────┬──────────────────────────────────────────────────┤
│ Dashboard        │ Page title                                       │
│ Organization     │ Scope breadcrumb / period where relevant         │
│ Leadership       │                                                  │
│ Samilani         │ Main content                                     │
│ Finance*         │                                                  │
│ Announcements*   │                                                  │
│ Events*          │                                                  │
│ Reports*         │                                                  │
│ Admin / Audit*   │                                                  │
└──────────────────┴──────────────────────────────────────────────────┘
* Only shown for usability when approved; server remains enforcement.
```

## Dashboard

```text
[Dashboard]                                      [Current scope] [Period]
[Permitted summary] [Permitted summary] [Permitted summary]
[Relevant upcoming events]     [Recent announcements]
[Scoped work shortcuts, only when authorized]
[Empty/loading/error states shown in the same scope]
```

No specific finance metrics appear until the viewer's finance-view permission and aggregation rules are approved. Admin and Mandali dashboards must not assume equivalent scope or content.

## Organization directory

```text
[Organization]     [Search bilingual name/code] [Status filter] [Search]
Scope: Association > Church (optional) > Sub-branch
┌ Name (EN/Odia) ┬ Code ┬ Parent church ┬ Status ┬ Authorized actions ┐
│ ...            │ ...  │ ...           │ ...    │ View / Edit*       │
└────────────────┴──────┴───────────────┴────────┴────────────────────┘
[Pagination]     [No results / loading / access error]
* Based on approved permissions.
```

## Leadership and Samilani appointments

```text
[Leadership / Committee] [Approved scope selector] [Active | History]
[Position roster: position | person/office bearer | effective dates | status]
[Add / edit appointment*]
Validation feedback and confirmation; prior appointment history remains visible.
* Required positions, multiplicity, committee placement, and available actions are not finalized.
```

## Finance views (blocked details)

```text
[Finance] [Approved organization scope] [Month/year]
[Collections] [Expenses] [Basic balance: collections - expenses]
[Record list or aggregate form - TBD by BD-014]
[Correction/history indicator] [Save / cancel*]
* Amount format/currency, categories, edit/review rights, sub-branch roll-up are TBD.
```

The balance must be labelled a basic operational summary, not audited profit. Do not show totals beyond authorized scope or combine parent/child values without the approved rule.

## Announcement / event editor

```text
[Draft content] English title/body | Odia title/body
[Approved audience scope selector] [Status/date/time controls - TBD]
[Preview] [Save draft / Publish / Cancel - available actions TBD]
```

Publisher roles, workflow states, scheduling, and target types remain open under BD-010 and BD-011.

## Accessibility/localization notes

- Inputs have programmatic labels and visible, keyboard-accessible validation feedback.
- Scope and date/period context remain visible on narrow screens.
- Language selection changes UI resources without changing access.
- Verify Odia fonts and text shaping on actual target browsers and any approved print/export path.
- Use safe, non-disclosing access-denied states for out-of-scope records.
