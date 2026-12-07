# UBCA – Public Website & Management Portal UI Enhancement Prompt
## Use this prompt in the existing UBCA repository with GitHub Copilot Agent Mode

You are working on an existing UBCA application. The POC has already been developed using earlier approved prompts. This is an enhancement of the current project, not a greenfield rebuild.

I have supplied a reference screenshot showing the expected public-facing UBCA website layout. Use that screenshot as the primary visual and structural reference. Inspect the current repository and implementation before making changes.

## 1. Primary objective

Evolve the existing UBCA application into one integrated platform with two connected experiences:

1. **Public UBCA website** – visitor-facing website inspired by the supplied reference layout.
2. **Secure UBCA management portal** – the existing authenticated application for Admin, Mandali Samilani, church leadership, committee users, finance, events, and administration.

Both experiences must use the same application/backend and shared data where appropriate. Do not create two disconnected applications or duplicate event/church/news records.

The reference screenshot is a design guide, not a request to reproduce every pixel exactly. Build a polished, responsive, maintainable website that follows its visual hierarchy, colors, content arrangement, and navigation.

## 2. Mandatory first step – inspect before changing

Before writing code:

1. Inspect the entire existing repository, including frontend, backend, routing, database models, APIs, authentication, authorization, existing dashboards, and tests.
2. Read `.github/copilot-instructions.md` and all relevant `docs/` files.
3. Identify the current framework, design system, routing conventions, reusable components, API patterns, and existing features.
4. Identify which of the required public website functions already exist and which are missing.
5. Prepare an implementation plan that maps each reference-layout section to existing or new components, APIs, data models, and admin management screens.
6. Identify any schema/API changes required. Do not make destructive changes or replace stable modules.
7. Present the plan and list assumptions before implementation. Then implement incrementally, preserving all working functionality.

Do not restart the project, change the technology stack, or rewrite the backend simply to match the screenshot.

## 3. Public website – expected visual structure

Build the public home page with the following sections, in this order.

### A. Top contact and social strip

A slim dark navy strip at the top containing:
- UBCA tagline: “Together in Christ... For His Glory...”
- Email contact
- Phone contact
- Facebook link
- YouTube link
- WhatsApp link

All contact values and social URLs must come from editable application settings/CMS data. The reference screenshot contains example contact details; do not assume they are verified or hardcode them as permanent values. Seed them only as clearly marked editable sample content if needed.

### B. Main association identity header

A prominent header containing:
- UBCA logo/emblem on the left.
- Association name: “Utkal Baptist Churches Association (UBCA)”.
- Tagline: “Proclaiming Christ • Building Churches • Transforming Lives”.
- A subtle Odisha map/association visual if an appropriate project asset is available.
- A scripture/faith message on the right, configurable by Admin.

Use the actual approved logo and assets from the repository if available. Do not redraw, replace, or invent an official logo. If no approved asset exists, use a clearly identified temporary placeholder that can be replaced later.

### C. Main navigation bar

Create a prominent dark navy navigation bar with these items:

1. Home
2. About UBCA
3. Our Churches
4. Ministries
5. Mission & Outreach
6. Projects
7. Events
8. Resources
9. Gallery
10. Contact Us
11. Search

Use dropdown menus for sections with subpages where appropriate. Navigation must work on desktop and collapse into an accessible mobile menu on smaller screens.

Suggested page/submenu structure (adapt to current content and avoid inventing unapproved organizational facts):

- **About UBCA:** Overview, History, Vision & Mission, Leadership, Governance.
- **Our Churches:** Church Directory, Church Details, Sub-branches (where published).
- **Ministries:** Mandali, Youth, Sundayschool, Mahila, and other approved ministry/committee information.
- **Mission & Outreach:** Mission activities, outreach initiatives, Go or Send information.
- **Projects:** Project list and project details.
- **Events:** Upcoming Events, Past Events, Event Details.
- **Resources:** Reports, Publications, Downloads, useful documents.
- **Gallery:** Photo Gallery and album details.
- **Contact Us:** Contact details and contact form.

Do not fabricate history, leadership, church counts, ministry activities, projects, or official statements. Use approved content, existing records, or clearly labelled placeholders pending Admin input.

### D. Hero/banner carousel

A large full-width hero area directly below the navigation:
- High-quality banner images.
- Main heading and supporting text.
- Highlight selected words with a contrasting accent color, similar to the reference.
- A primary CTA such as “Know More”.
- Multiple slides with dots/indicators and accessible previous/next controls.
- Each slide can link to a relevant public page.
- Images must be optimized, responsive, and have meaningful alternative text.

Hero content, images, order, CTA text, and target links should be manageable by Admin through the management portal. If a carousel is not accessible or appropriate on mobile, use a simpler responsive banner presentation.

### E. Quick-link tiles

Immediately below the hero, show a row/grid of icon-based shortcuts similar to the reference:

- Our History
- Our Churches
- Ministries & Committees
- Mission & Outreach / Go or Send
- Upcoming Events
- Reports & Publications
- Photo Gallery
- Contact Us

Each tile must navigate to a working page. Use consistent icons, concise labels, responsive layout, and clear hover/focus states.

### F. Home page content panels

Create a responsive content grid with the following panels:

**1. About UBCA**
- Association introduction/summary.
- Approved association/group photograph if available.
- “Read More” link to About UBCA.
- Content editable by Admin.

**2. Our Vision**
- Vision statement, with optional scripture or supporting image.
- Content editable by Admin.
- Do not invent an official vision statement; use approved text or a placeholder marked for review.

**3. Upcoming Events**
- Display the next few published events, with date, title, venue, and short description.
- “View All Events” link.
- Populate from the shared Events module, not a separate hardcoded list.
- Only show published events whose visibility settings permit public display.

**4. Latest News**
- Show latest published news/announcements, with title, short summary, and link.
- “View All News” link.
- Use shared announcements/news data where possible.
- Distinguish public announcements from internal-only notifications. Internal committee or financial notifications must never appear on the public website.

### G. Footer

Create a full-width dark navy footer containing:
- UBCA headquarters/address.
- Contact phone and email.
- Social media links.
- Short association slogan such as “For His Glory, Forever...”.
- Copyright line with current year generated dynamically.
- Website credit text if approved.

All contact/address/social/footer content must be editable through Admin settings. Do not hardcode unverified details from the screenshot.

## 4. Public pages and expected functionality

Implement functional pages, not just decorative navigation links.

### About UBCA
- Overview.
- History.
- Vision and mission.
- Leadership/governance information, if approved for public display.
- Bilingual content support.

### Our Churches
- Searchable church directory.
- Church cards or list with name, location, and approved public contact details.
- Church detail page with description, location/address, images, and published information.
- Show sub-branches only according to approved publication settings.
- Do not expose private contact details or internal records.

### Ministries & Committees
- Public information about Mandali, Youth, Sundayschool, and Mahila Samilani.
- Display committee descriptions and approved public office-bearer information only.
- Do not expose personal phone numbers, emails, or private committee records unless explicitly marked public by an authorized Admin.
- Do not infer that every committee exists at every church or sub-branch; use the approved committee data model.

### Mission & Outreach
- Public pages describing approved mission/outreach activities.
- Support photos, text, and relevant links.
- Include “Go or Send” as a configurable section/CTA if approved content exists.

### Projects
- Project listing and detail pages.
- Optional project status, location, description, photos, and updates.
- Only publish information approved for public visibility.

### Events
- Upcoming and past event views.
- Event details with date, time, venue, description, and relevant public image.
- Public events must come from the existing shared Events module.
- Only published/public events should appear.
- Do not expose internal events or restricted audience details.

### Resources
- List and categorize approved reports, publications, documents, and downloads.
- Include document title, type, date, language, description, and download action.
- Secure files must not be publicly accessible through guessable URLs.
- Admin should be able to mark resources as public or internal.

### Gallery
- Album/category-based photo gallery.
- Responsive image grid and accessible image viewer/lightbox.
- Captions and alternative text.
- Admin upload, edit, reorder, publish/unpublish, and delete/deactivate controls.
- Validate file types and sizes; use safe storage.

### Contact Us
- Display approved contact information and address.
- Social links.
- Optional contact form with server-side validation, spam protection, and safe handling.
- Do not expose internal email addresses or personal contact information unintentionally.

### Search
- Search public pages, churches, public events, news, and resources.
- Return only public/published records.
- Include useful empty and error states.
- Do not search or expose internal finance, user, or committee administration data.

## 5. Secure management portal integration

The existing authenticated management portal must remain intact and continue to support the approved POC scope.

The public website and management portal should share data where appropriate:

| Public website section | Management source |
|---|---|
| Association identity/contact/footer | Admin-managed website settings |
| Hero carousel | Banner/slider content management |
| About/vision/history | Public page/content management |
| Our Churches | Existing church and sub-branch module, with public visibility controls |
| Ministries & Committees | Existing Samilani/committee module, with public visibility controls |
| Events | Existing Events module |
| Latest News | Announcements/news module, with public visibility controls |
| Projects | Project content management |
| Resources | Resource/document management |
| Gallery | Media/album management |
| Contact Us | Website settings and optional contact submissions |

Add only the missing lightweight content-management capabilities required to maintain the public website. Do not introduce a large third-party CMS unless there is a compelling documented reason.

### Management portal navigation

Keep the internal management navigation separate from public website navigation. After login, users should see navigation based on their role and permissions.

Potential Admin sections:
- Dashboard
- Organization / Churches / Sub-branches
- Samilani Committees
- Pastors and Deacons
- Church Office Bearers
- Collections
- Expenses
- Events
- Announcements / News
- Website Content
- Hero Banners
- Projects
- Resources
- Gallery
- Contact / Website Settings
- Users and Permissions
- Audit History

Only expose modules permitted by the approved role-permission matrix. Do not give every role access to all website content controls.

## 6. Preserve the existing UBCA business scope

This UI enhancement must not silently expand or remove the existing POC business rules.

Confirmed POC:
- One Admin super-administrator with end-to-end application control.
- Mandali Samilani office bearers have the second-highest access rank after Admin; exact capabilities must follow the approved permission matrix.
- Other Samilani office bearers, pastors, deacons, and church office bearers have scoped permissions.
- UBCA → Church → optional Sub-branch is the initial organization structure.
- Samilani placement at association/church/sub-branch level remains subject to the approved business decision.
- Four Samilani types: Mandali, Youth, Sundayschool, Mahila.
- Six Samilani positions: President, Vice-president, Secretary, Additional Secretary, Cashier, Additional Cashier.
- Church/sub-branch pastor and deacon information.
- Church office-bearer positions: Secretary, Additional Secretary, Cashier, Additional Cashier.
- Monthly collections and expenses only; no full accounting.
- Notifications/announcements and events/calendar.
- English and Odia from day one.
- Audit trail and server-side authorization.

Explicitly out of scope:
- Family-member management and relationship mapping.
- General congregation/member registry.
- Member self-registration and membership approval.
- Membership lifecycle and transfers.
- Double-entry accounting, bank reconciliation, payment gateway, payroll, or full accounting.
- Event ticketing/registration.
- External SMS/WhatsApp/push provider integration unless separately approved.

## 7. Visual design direction from the supplied screenshot

Use the screenshot as the design reference for the public website:

- Primary color: deep/navy blue.
- Secondary color: white and very light blue/grey backgrounds.
- Accent: warm yellow/gold for active navigation, highlighted hero words, CTA buttons, and small highlights.
- Typography: elegant serif-style headings paired with a highly readable body font. Ensure both support Odia properly; use a suitable Odia font fallback.
- Header: layered contact strip, identity masthead, and navigation.
- Hero: wide photographic banner with strong text overlay and CTA.
- Content: clean cards/panels with navy title bars and restrained shadows/borders.
- Footer: dark navy with clear contact and social groups.
- Overall feel: formal, welcoming, faith-centered, institutional, clean, and trustworthy.

Do not use excessive gradients, animation, glassmorphism, or generic SaaS dashboard styling on the public website. Keep the internal management portal professional and consistent with the brand, but optimize it for administrative usability rather than forcing the public-site layout into every internal screen.

### Responsive behavior
- Desktop: reproduce the wide multi-column composition from the reference.
- Tablet: collapse columns and quick links gracefully.
- Mobile: compact identity header, accessible menu, stacked home panels, readable hero text, touch-friendly controls, and no horizontal overflow.
- Ensure navigation, search, forms, carousel controls, and gallery are keyboard accessible.

## 8. Content, media, and data rules

- Do not hardcode event dates, news, church counts, committee members, contact details, or official statements into UI components.
- Use database/API-backed content and Admin-managed settings.
- Use realistic fictional seed data only for local development/demo.
- Clearly mark placeholder content as sample content.
- Do not use the reference screenshot as a full-page background.
- Use existing approved project images/assets first.
- If assets are missing, use neutral placeholders and document which official assets/content are required from UBCA.
- Optimize image sizes, responsive variants, lazy loading, and caching.
- Provide alt text and captions.
- Do not expose private or internal data on public routes.
- Public API endpoints must return only published and public records.

## 9. Security and publication workflow

Add a simple content publication model where needed:
- Draft
- Published
- Archived/Unpublished

Use authorization to control who can create, edit, publish, archive, or delete content. If the existing application does not define these permissions, document options and ask before assigning non-Admin publication privileges.

Public visibility must be explicit. A record being present in the database does not automatically make it public.

Ensure:
- public APIs filter by published/public status on the server;
- internal announcements remain private;
- financial records are never exposed publicly;
- private personal contact details are hidden;
- uploaded media and documents are validated and safely stored;
- audit history records important content changes and publication actions.

## 10. SEO, accessibility, and quality

Implement appropriate foundations:
- page titles and meta descriptions
- semantic headings and landmarks
- shareable page URLs
- sitemap and robots configuration where appropriate
- social sharing metadata
- image alt text
- keyboard navigation and visible focus
- accessible color contrast
- form labels and validation messages
- loading, empty, and error states
- responsive image loading and performance optimization

Do not claim accessibility or SEO compliance without checking the implementation.

## 11. Required implementation phases

Work incrementally. Do not attempt the entire enhancement in one unreviewed change.

### Phase A – Audit and design mapping
- Inspect existing project.
- Map screenshot sections to current functionality.
- Identify missing pages, data, APIs, and admin content controls.
- Propose route structure and component hierarchy.
- Document required database/API changes.
- Confirm unresolved decisions.

### Phase B – Public website shell
- Add public layout, contact strip, identity header, navigation, search, and footer.
- Implement responsive behavior.
- Preserve existing authenticated portal routes and layout.

### Phase C – Home page
- Hero/banner carousel.
- Quick-link tiles.
- About UBCA and vision panels.
- Upcoming events and latest news panels.
- Connect to approved public data sources.

### Phase D – Public information pages
- About UBCA.
- Church directory/detail.
- Ministries/committees.
- Mission & Outreach.
- Projects.
- Events.
- Resources.
- Gallery.
- Contact Us.
- Public search.

### Phase E – Content management integration
- Admin-managed website settings.
- Banners.
- Public page content.
- Public visibility controls for churches/committees/events/announcements.
- Projects/resources/gallery management.
- Publication workflow and audit history.

### Phase F – Validation
- Test public routes and authenticated routes.
- Test role/scope permissions.
- Verify public/private content separation.
- Verify English and Odia.
- Test desktop/tablet/mobile.
- Test image upload, gallery, search, and forms.
- Run existing and new tests.

## 12. Required documentation

Update:
- `docs/public-website-requirements.md`
- `docs/public-site-navigation-and-routes.md`
- `docs/website-content-model.md`
- `docs/public-private-data-boundaries.md`
- `docs/ui-ux-guidelines.md`
- `docs/role-permission-matrix.md` (only if approved permissions change)
- `docs/architecture.md` and API documentation if architecture/API changes

Document:
- route map
- component map
- public vs private data rules
- CMS/content entities
- API changes
- publication permissions
- asset requirements
- responsive behavior
- tests and known gaps

## 13. Acceptance criteria

The enhancement is complete only when:

1. A visitor can open the public home page without logging in.
2. The home page follows the supplied reference's structure and visual identity.
3. All navigation items lead to working pages or clearly identified not-yet-published states.
4. Churches, events, news, resources, and gallery content are data-driven.
5. Admin can manage the public content that is included in the POC.
6. Public events and news are connected to the existing shared modules where appropriate.
7. Internal-only announcements and financial information are never publicly accessible.
8. Existing Admin, Mandali Samilani, church leadership, committee, finance, and event functionality remains operational.
9. Public and internal navigation are clearly separated.
10. English and Odia work throughout the public site and relevant management screens.
11. The site is responsive and accessible at common desktop, tablet, and mobile widths.
12. No unapproved business rules, fake official content, or real personal data have been introduced.
13. Automated tests cover public/private boundaries and role permissions.
14. Existing tests continue to pass.

## 14. Final instructions for this task

Start with **Phase A only**.

Inspect the current project and produce:
- current-state summary
- screenshot-to-feature mapping
- gap analysis
- proposed public routes
- proposed component hierarchy
- shared-data/API mapping
- proposed Admin content-management additions
- public/private data-boundary analysis
- implementation sequence
- risks and decisions requiring approval

Do not modify application code during Phase A. Wait for review/approval before moving to Phase B.

After each approved phase, summarize changed files, behavior, tests run and results, data/API changes, and remaining work.
