# Prompt 10 – Notifications, Announcements, and Event Calendar

Implement the POC communication and event modules.

## Notifications and announcements
- bilingual title and content (English/Odia)
- draft/published/archived or approved status model as appropriate
- publish date/time and optional scheduling if supported by approved scope
- audience targeting by association, church, sub-branch, committee, and/or role
- visibility based on the user's permissions and assigned scope
- creator and update history
- list, detail, search, and filters

Only authorized users may create or publish. If publisher permissions are unresolved, Admin-only publishing may be used as a clearly labelled temporary prototype default, not an approved policy.

## Events
- bilingual title and description
- start/end date and time
- venue/location
- association/church/sub-branch/committee association
- status (draft/published/cancelled/completed as appropriate)
- creator and updater
- calendar month view, list view, and upcoming events
- role- and scope-aware visibility

## Exclusions
Do not implement event registration, ticketing, payment, SMS, WhatsApp, or paid push-provider integration. Keep integration points extensible without adding external dependencies now.

## Tests
Test audience targeting, visibility, date/time validation, cancellation, language rendering, and unauthorized create/edit/publish attempts.

Update API contracts and `docs/communication-and-events.md`.
