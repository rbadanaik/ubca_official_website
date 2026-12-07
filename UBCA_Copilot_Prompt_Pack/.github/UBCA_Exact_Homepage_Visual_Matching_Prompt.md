# Copilot Agent Prompt — Correct UBCA Homepage to Match the Expected Reference Design

You are enhancing the **existing UBCA application**. The application already exists. Do not rebuild it, replace its framework, or redesign it into a generic template.

I am providing two screenshots in this Copilot conversation:
- **Image 1: EXPECTED DESIGN** — the first screenshot. This is the visual target.
- **Image 2: CURRENT IMPLEMENTATION** — the second screenshot. This is what the application currently renders.

You must compare these two screenshots and correct the existing implementation so the desktop homepage closely matches Image 1 in layout, scale, proportions, imagery, spacing, alignment, typography, and visual hierarchy.

The current implementation is substantially too narrow and too small. It looks like a small website preview centered inside a large blank page. The target is a nearly full-browser-width institutional website.

## 1. Non-negotiable instructions

1. Inspect the existing frontend, styles, layout components, routing, assets, and responsive breakpoints before changing code.
2. Identify the exact CSS/layout rule causing the page content to render as a narrow centered column. Fix the root cause. Do not compensate by arbitrarily enlarging individual cards.
3. Do not introduce a new framework or replace the current UI architecture.
4. Reuse existing working components and API integrations.
5. Do not hardcode official content or duplicate API data in the UI.
6. Do not create a fake UBCA logo. Use the actual approved logo asset already in the project. If no suitable logo asset exists, stop and report that the original logo file is required; do not substitute a tiny generic icon or redraw the emblem.
7. Do not replace the photographic hero with CSS triangles, geometric shapes, gradients, SVG scenery, or a generic illustration.
8. Do not use either full-page screenshot as the actual website background. They are visual references only.
9. Do not invent official UBCA photographs. Search the existing project assets for the intended landscape/cross hero image and association photographs. If the actual hero image is unavailable, report the missing asset and request it rather than pretending a gradient or illustration matches.
10. Preserve all existing working pages, API calls, authentication, role permissions, and management portal behavior.
11. Implement the desktop target first, then ensure responsive tablet/mobile layouts.
12. Do not claim that the design matches until you have run the application and compared a fresh screenshot against Image 1.

## 2. First diagnose the current layout width

The current screenshot is 2048 pixels wide, but the useful page content is squeezed into approximately the central 500-pixel region in several sections. The expected design uses almost the full available width.

Inspect and correct:
- `max-width` on the app shell, page wrapper, root layout, and homepage sections;
- fixed pixel widths on content containers;
- nested containers that each apply their own `max-width`;
- grid/flex children with unintended width constraints;
- percentage widths inherited from a narrow parent;
- global CSS affecting `main`, `section`, `.container`, `.content`, or equivalent;
- viewport meta tag and responsive breakpoints;
- accidental scaling, transform, browser zoom assumptions, or small base font sizing.

### Required desktop width behavior

- Public website shell: `width: 100%`.
- Header strips, masthead, navigation, hero, quick-link band, and footer: full viewport width.
- Main content inner wrapper: approximately `calc(100% - 56px)` on wide desktop, centered, with a sensible maximum around 1900px. At a 1500px viewport it should occupy approximately 1440px, not 500px.
- Do not set the entire website to a narrow `max-width: 600px`, `700px`, or similar.
- The four home-page feature panels must span the available content width in four desktop columns.
- Use consistent horizontal gutters and alignment between the quick links, content panels, and footer inner content.

Use the project's existing design tokens if present. The values below are visual targets, not a reason to duplicate CSS declarations or create conflicting styles.

## 3. Match the expected desktop page structure

Implement the following full-width structure in this exact order.

### A. Top contact strip

Target appearance:
- Full-width deep navy background.
- Approximately 42–48px high on a typical 1440–1600px desktop viewport.
- One horizontal row.
- Left: italic white tagline, “Together in Christ... For His Glory...”.
- Right: email, phone, Facebook, YouTube, WhatsApp icons/links.
- Vertically centered content and subtle separators.
- Text and icons must be readable at normal desktop viewing size.

Do not hide this strip on desktop. On mobile it may wrap or collapse gracefully, but retain access to contact and social links.

All values must come from the existing website settings/content API. Do not add unverified hardcoded contact details.

### B. Association identity masthead

Target appearance:
- Full-width white/light-blue sky background, approximately 145–155px high on desktop.
- Three visual zones:
  1. Left: large circular UBCA emblem, approximately 125–140px square, with a vertical divider after it.
  2. Center: large dark-navy serif association title, “Utkal Baptist Churches Association (UBCA)”, with the association tagline below: “Proclaiming Christ • Building Churches • Transforming Lives”.
  3. Right: prominent scripture message: “Thus far the LORD has helped us. — 1 Samuel 7:12”, in an elegant script/serif treatment.
- The association title must be visually dominant, not tiny.
- Use the real UBCA logo asset and preserve its aspect ratio. Never stretch or crop the logo.
- If the repository contains an approved Odisha map image/graphic, use it subtly as part of the masthead background. Do not create a fake map from arbitrary shapes.
- Keep the title, logo, and scripture visually balanced with generous spacing.

At desktop widths, the masthead must remain a single composed horizontal identity area. At tablet/mobile widths, reflow it without shrinking the logo and title to unreadable sizes.

### C. Main navigation

Target appearance:
- Full-width deep navy horizontal bar, approximately 42–46px high.
- Items in a single row on desktop.
- White serif or compatible readable text.
- Yellow/gold active Home item.
- Dropdown indicators for relevant items.
- Search icon at far right.
- Clear hover, active, and keyboard-focus states.

Navigation labels:
Home | About UBCA | Our Churches | Ministries | Mission & Outreach | Projects | Events | Resources | Gallery | Contact Us | Search

Use the existing routes and real navigation. Do not create dead links. Use accessible dropdown behavior. On mobile, replace the desktop row with a proper menu toggle and touch-friendly navigation.

### D. Hero banner — most important visual correction

The expected hero is a **wide, full-bleed photographic landscape**, not a vector illustration.

Target composition:
- Full viewport width.
- Approximately 275–290px high on a 1500px desktop viewport; maintain a wide cinematic aspect ratio.
- A real landscape photograph with green hills/mountains and blue sky.
- A wooden cross positioned prominently on the RIGHT side, with a white cloth draped over it and warm sunlight behind/around it.
- Text placed on the LEFT side, vertically centered with sufficient contrast.
- Keep the cross and text in their respective zones; text must not cover the cross.
- Use a dark, subtle left-side overlay only if required for text readability. Do not put a heavy overlay across the whole image.
- Background image should use `background-size: cover` (or an equivalent responsive image strategy) and a carefully selected `background-position` so the cross remains visible.
- Use a separate responsive image asset if required for mobile cropping.

Hero text:
- Large, bold/italic white serif heading on two lines:
  “United in Faith,
   Committed to Mission”
- Highlight “Faith” and “Mission” in warm yellow/gold.
- Supporting text:
  “Empowering Churches, Strengthening Communities,
   Sharing the Love of Christ”
- Yellow/gold “Know More” CTA with right arrow.
- Four small slide indicators near the bottom center, matching the reference style.
- If the current banner carousel is API-driven, preserve it and render the configured banner data. The first slide should use the approved image and text above if that is the approved content.
- If no actual photographic hero asset exists in the repository, do not simulate it with shapes. Report the exact missing asset requirement and leave a clearly documented asset slot.

The hero must not become a small centered card. It is a full-width horizontal banner directly below navigation.

### E. Quick-link tiles band

Target appearance:
- Full-width very light blue/grey background.
- Approximately 85–95px high on desktop.
- Eight evenly distributed tiles across the page.
- Tiles should fill the available horizontal space with consistent widths and separators or subtle borders.
- Each tile has a dark navy icon and compact readable label, centered vertically.
- Avoid tiny icons and tiny text.

Tiles:
1. Our History
2. Our Churches (35+ Congregations)
3. Ministries & Committees
4. Mission & Go or Send
5. Upcoming Events
6. Reports & Publications
7. Photo Gallery
8. Contact Us

Each tile must navigate to the correct existing public route.

### F. Four-column homepage content row

This section must use almost the full page width with four aligned columns, as in Image 1.

Desktop:
- Four columns in one row.
- Approximately 30–40px gutters between columns, adjusted to available width.
- Each column has a dark navy title bar with white bold serif text.
- Panels must have comparable visual weight and aligned top edges.
- Do not render these as four tiny cards in a narrow centered strip.

Column 1 — About UBCA:
- Navy title bar: “About UBCA”.
- Approved association/group photo on the left side of the panel where available.
- Short text excerpt on the right.
- “Read More” CTA.
- Use public API content and a real approved image. Do not use a generic stock photo as if it depicts UBCA members.

Column 2 — Our Vision:
- Navy title bar: “Our Vision”.
- Soft warm cream/yellow content area.
- Centered vision statement in elegant italic serif typography.
- Optional approved Bible image/illustration at the bottom if available.
- Do not invent or alter the approved vision statement.

Column 3 — Upcoming Events:
- Navy title bar: “Upcoming Events”.
- Display a small number of upcoming public events.
- Date tile at left; title, venue, and relevant summary at right.
- “View All Events” CTA.
- Data must come from the existing public Events API.
- If no public events exist, show a well-designed empty state rather than fake sample events.

Column 4 — Latest News:
- Navy title bar: “Latest News”.
- Compact list with small gold arrow/bullet.
- Show only published public announcements/news.
- “View All News” CTA.
- If no published public news exists, show an appropriate empty state. Never display internal notifications.

At tablet widths, transition to two columns. At mobile widths, stack panels vertically. Do not use a fixed narrow width for the row.

### G. Footer

Target appearance:
- Full-width deep navy background.
- Main footer content arranged horizontally on desktop in four zones:
  1. Location pin, UBCA headquarters label and address.
  2. Phone and email.
  3. Social links with Facebook, YouTube and WhatsApp.
  4. Large script slogan, “For His Glory, Forever...”, with a subtle gold underline.
- Use vertical dividers between major zones.
- A separate bottom copyright strip with a thin top border.
- Copyright year must be generated dynamically.
- Footer text/icons must be readable and aligned, not tiny.
- On mobile, stack the footer zones cleanly.

Use approved Admin-managed contact and social settings. Do not hardcode screenshot sample values.

## 4. Typography and visual identity

The expected site has a formal, established association identity.

Use:
- Deep navy blue as the primary color.
- White and pale sky blue for masthead/backgrounds.
- Warm yellow/gold for active navigation, hero highlights, CTA buttons, and small accents.
- Elegant serif headings similar in character to the reference.
- Readable body font with adequate line-height.
- A suitable Odia-capable font fallback for localized content.

Avoid:
- tiny typography;
- generic SaaS dashboard appearance on the public site;
- excessive rounded cards;
- large blank white areas caused by narrow containers;
- overuse of shadows;
- flat geometric hero illustrations;
- emoji in place of the supplied logo or social icons;
- randomly chosen stock images presented as official UBCA photos.

## 5. Asset audit — do this before styling the hero/header

Search the entire existing repository for:
- UBCA logo/emblem in SVG, PNG, WebP or other image formats;
- hero/banner images;
- landscape/cross image;
- Odisha map graphic;
- association/church group photographs;
- social icons;
- Bible/vision supporting image;
- any existing brand assets or public website images.

Create an asset mapping table:
- UI location
- asset file path
- dimensions/aspect ratio
- whether it is suitable
- whether a replacement is required

Use the approved UBCA emblem exactly as supplied. Preserve transparency and aspect ratio.

For the hero, use the exact intended landscape/cross image if it exists. If it does not, stop and list the image specification needed:
- wide landscape photo;
- mountains/green hills and blue sky;
- wooden cross on the right;
- white cloth draped over cross;
- sunlight behind the cross;
- uncluttered darker/quiet area on the left for heading;
- high enough resolution for full-width desktop use.

Do not claim the hero is complete if this image is missing.

## 6. Technical implementation requirements

- Use the existing frontend framework and component conventions.
- Prefer shared reusable components: `ContactStrip`, `AssociationMasthead`, `PrimaryNavigation`, `HeroCarousel`, `QuickLinks`, `HomeFeatureGrid`, and `PublicFooter` (adapt names to existing conventions).
- Keep API calls and content data-driven.
- Reuse the existing public content APIs.
- Do not duplicate official content in hardcoded frontend arrays if it already comes from the backend.
- Ensure all sections use consistent full-width and inner-container layout rules.
- Remove conflicting or obsolete CSS only after confirming it is not used elsewhere.
- Avoid broad global CSS changes that break authenticated portal screens.
- Scope public website styles to the public-site layout/root class.
- Preserve accessibility, semantic HTML, keyboard navigation, alt text, and visible focus.
- Keep carousel controls usable and accessible.
- Ensure image loading states and sensible fallbacks.

## 7. Responsive layout requirements

Desktop (>= 1200px):
- Full contact strip.
- Horizontal masthead.
- Full horizontal navigation.
- Full-width photographic hero.
- Eight quick links in one row.
- Four home panels in one row.
- Horizontal four-zone footer.

Tablet (768–1199px):
- Masthead may compact/reflow.
- Navigation may become a menu.
- Quick links use four columns/two rows.
- Home panels use two columns.
- Footer zones wrap into two columns.
- Hero text and image remain balanced.

Mobile (<768px):
- Compact contact details and accessible social links.
- Logo and association title remain legible.
- Hamburger/menu button with accessible expanded state.
- Hero image uses a mobile-appropriate crop; keep the cross visible.
- Hero text scales but remains prominent and readable.
- Quick links use two columns.
- Home panels stack vertically.
- Footer sections stack.
- No horizontal page overflow.

## 8. Screenshot-based verification is mandatory

After implementation:
1. Run the application using the existing project instructions.
2. Capture a fresh screenshot at the same viewport dimensions as the supplied expected screenshot (approximately 1504 × 1004, or use the exact dimensions of Image 1 if available).
3. Capture a second screenshot at 2048px width if possible.
4. Compare the fresh screenshot against Image 1 section by section:
   - overall content width;
   - contact strip height;
   - masthead height and logo size;
   - title scale and alignment;
   - navigation height and spacing;
   - hero height, image crop, cross position, text position;
   - quick-link band height and tile distribution;
   - four-column content row width and proportions;
   - footer height and four-zone alignment.
5. Fix discrepancies. Do not stop after the first CSS pass.
6. Check mobile and tablet layouts after desktop is close.
7. Verify that public APIs still supply the displayed content and private data remains protected.

Do not say “pixel-perfect” unless an actual screenshot comparison has been performed.

## 9. Execution sequence

### Step 1 — Audit only
Before modifying code, report:
- root cause of the narrow centered layout;
- current component and CSS files responsible for each section;
- available and missing logo/hero/photo assets;
- current page dimensions and breakpoints;
- proposed changes and risks.

### Step 2 — Implement desktop layout
Fix the page width and build the contact strip, masthead, navigation, photographic hero, quick links, four-column content row, and footer to match Image 1.

### Step 3 — Verify and refine
Run the app, capture screenshots, compare against Image 1, and refine spacing, dimensions, typography, image crop, and alignment.

### Step 4 — Responsive implementation
Validate tablet and mobile without compromising the desktop design.

### Step 5 — Regression checks
Verify existing public routes, API integration, management portal, authentication, permissions, and existing tests.

Start with Step 1 only. Do not modify application code until the audit identifies the actual causes and missing assets. After I review the audit, implement the changes in small, reviewable steps.
