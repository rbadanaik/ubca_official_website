# UBCA Public Website Enhancement – Phase A: Audit and Design Mapping

**Date:** December 3, 2026  
**Status:** Discovery audit – design review required before Phase B implementation  
**Phase:** A (Audit and mapping only; no code changes)

---

## Executive Summary

The existing UBCA Management System is a local-only Admin-focused application with a minimal React/Spring Boot foundation. This enhancement adds a public-facing website while preserving the existing authenticated management portal. Phase A identifies the gaps, proposes architecture, and maps the reference layout to implementation components.

**Key Finding:** The project has solid documentation and bilingual foundations but no actual persistent data models, public routes, or content management yet. All current functionality is demo/fictional data served by a single `DemoController`.

---

## 1. Current State Summary

### Architecture (Approved)
- **Frontend:** React 18, TypeScript, Vite 5, single-page application
- **Backend:** Spring Boot 3.5.7, Java 21, modular monolith
- **Database:** PostgreSQL 17 (local dev); no migrations with actual schemas yet
- **Authentication:** Spring Security configured with HttpBasic; local credentials approved
- **Hosting:** Local-only development; no cloud resources
- **Localization:** English/Odia support already integrated in UI

### Current Implementation Status

#### Backend (Minimal)
| Component | Status | Details |
|-----------|--------|---------|
| Project structure | ✓ Complete | Maven monolith, Spring Boot starter parent configured |
| Health/Status endpoints | ✓ Complete | `/api/v1/status`, `/actuator/health` (public) |
| Demo data controller | ✓ Complete | `/api/v1/demo/dashboard` returns fictional bilingual data |
| Security config | ✓ Skeleton | HttpBasic configured; admin-only matrix approved |
| Actual entity models | ✗ Absent | No JPA entities, repositories, or persistent data yet |
| Public API routes | ✗ Absent | No public church/event/news endpoints |
| Admin API routes | ✗ Absent | No management endpoints for content creation |
| Content management | ✗ Absent | No website settings, banner, or resource management |

#### Frontend (Minimal)
| Component | Status | Details |
|-----------|--------|---------|
| Project structure | ✓ Complete | React + TypeScript + Vite configured |
| Single dashboard page | ✓ Complete | App.tsx loads `/api/v1/demo/dashboard` |
| Bilingual toggle | ✓ Complete | English/Odia language switcher |
| Responsive CSS | ✓ Complete | Base styles with topbar, sidebar, panels |
| Component library | ✗ Absent | No reusable public/private layout components |
| Public routes | ✗ Absent | No React Router; single entry point only |
| Public pages | ✗ Absent | No About, Churches, Events, Gallery, Contact pages |
| Navigation system | ✗ Absent | Hardcoded sidebar links; no public nav structure |
| CMS integration | ✗ Absent | No content editing UI for public website |

#### Database (Intentionally Minimal)
| Aspect | Status | Details |
|--------|--------|---------|
| Flyway migrations | ✓ Structure | `V1__initial_schema.sql` exists but intentionally sparse |
| Persistent entities | ✗ Absent | No tables yet; schema deferred pending decision approval |
| Sample data | ✗ Absent | No seed data; demo data is generated in Java |

#### Documentation (Comprehensive)
| Document | Status | Details |
|----------|--------|---------|
| Architecture | ✓ Complete | Modular monolith, component diagrams, data flows |
| Database design | ✓ Sketch | Conceptual entity groups and relationships |
| Security design | ✓ Draft | Trust boundaries, auth/authz, audit |
| Business decisions | ✓ Partial | 12 decisions; key items (Admin-only, local auth, finance-deferred) approved |
| Product requirements | ✓ Draft | Functional and non-functional requirements |
| Navigation map | ✓ Sketch | Proposed admin portal info architecture |
| UI/UX guidelines | ✓ Draft | Wireframe patterns, role-aware screens |
| Role-permission matrix | ✓ Approved | Admin-only for initial POC |

---

## 2. Screenshot-to-Feature Mapping

### Reference Layout Sections → Current State

| Section | Reference Layout | Current Implementation | Gap |
|---------|------------------|----------------------|-----|
| **A. Contact & Social Strip** | Dark navy, tagline, email, phone, social links | None | Need editable website settings, public API |
| **B. Identity Header** | Logo, association name, tagline, Odisha map, scripture | Partial (title bar only) | Need logo asset, map visual, settings |
| **C. Main Navigation** | 11 items + dropdown menus | Hardcoded sidebar (admin only) | Need public nav, mobile menu, routing |
| **D. Hero Carousel** | Full-width banner, text overlay, yellow CTA, slides | None | Need banner entity, carousel component |
| **E. Quick Links** | 8 tiles (history, churches, ministries, etc.) | None | Need tile component, routing to pages |
| **F. Home Panels** | About, Vision, Upcoming Events, Latest News | Demo data exists but no real data | Need CMS entities and public data filtering |
| **G. Footer** | Dark navy, address, contact, social, copyright, tagline | None | Need editable footer settings |

**Conclusion:** The reference layout covers 7 major sections; 1 (F) has demo data, the rest are absent.

---

## 3. Gap Analysis

### Data Model Gaps
| Entity | Required | Current | Blocking Decision |
|--------|----------|---------|-------------------|
| WebsiteSettings | Yes | None | BD-012 (identity), hosting approval |
| Church | Yes | Demo only | Schema and permissions (BD-006) |
| SubBranch | Yes | Demo only | Schema and permissions |
| SamilaniCommittee | Yes | Demo only | Schema and scope approval (BD-005) |
| Event | Yes | Demo only | Publishing permissions (BD-011) |
| Announcement | Yes | Demo only | Publishing permissions (BD-010) |
| BannerSlide | Yes | None | New; needs approval |
| ResourceDocument | Yes | None | New; needs approval |
| GalleryAlbum | Yes | None | New; needs approval |
| ContactSubmission | Yes | None | New; needs approval |
| PublicPage | Yes | None | New; needs approval |

### API Gaps
| Endpoint Family | Purpose | Current | Need |
|-----------------|---------|---------|------|
| `/api/v1/public/*` | Public church, event, news | None | 10+ endpoints for each section |
| `/api/v1/admin/churches` | Church CRUD | None | Admin management endpoints |
| `/api/v1/admin/settings` | Website settings | None | CRUD for contact, footer, banners |
| `/api/v1/admin/content` | Public page content | None | CMS endpoints |
| `/api/v1/admin/resources` | Document/resource management | None | Upload, list, delete, publish |
| `/api/v1/admin/gallery` | Album/photo management | None | Upload, organize, publish |

### Frontend Route Gaps
| Route | Purpose | Current | Need |
|-------|---------|---------|------|
| `/` | Public home | None | Hero, quick links, panels |
| `/public/*` | Public pages | None | 10+ pages (About, Churches, Events, etc.) |
| `/public/search` | Public search | None | Search component |
| `/admin/*` | Admin portal | Partial | Reorganize as `/admin/dashboard` |
| `/login` | Sign-in | None | Login form |

### UI Component Gaps
| Component | Purpose | Current | Status |
|-----------|---------|---------|--------|
| PublicLayout | Outer frame with header/nav/footer | None | Needed for public pages |
| AdminLayout | Outer frame with sidebar/top bar | Partial | Existing; needs reorganization |
| HeroCarousel | Full-width banner with slides | None | New carousel library needed |
| QuickLinkTile | Icon + label shortcut | None | New tile component |
| ChurchCard | Church summary with link | Demo partial | Adapt from demo, make interactive |
| EventCard | Event summary | Demo partial | Adapt, make interactive |
| NewsCard | Announcement summary | Demo partial | Adapt, make interactive |
| ContactForm | Contact submission | None | Form + backend handler |
| SearchForm | Public search box | None | Search component + API |
| GalleryLightbox | Photo viewer | None | Image gallery component |
| BannerSettingsForm | Admin banner editor | None | CMS form |

---

## 4. Proposed Public Routes

```
PUBLIC WEBSITE (No authentication required)
├── / (Home)
│   ├── Hero carousel (data-driven)
│   ├── Quick-link tiles
│   ├── About UBCA panel
│   ├── Vision panel
│   ├── Upcoming events (3–5 items)
│   └── Latest news (3–5 items)
├── /about
│   ├── Overview
│   ├── History
│   ├── Vision & Mission
│   ├── Leadership (if approved public)
│   └── Governance
├── /churches
│   ├── Church directory (searchable list)
│   └── /churches/:id (church detail)
├── /churches/:churchId/sub-branches
│   └── /:subBranchId (sub-branch detail)
├── /ministries
│   ├── Ministry index
│   └── /:type (Mandali, Youth, Sundayschool, Mahila)
├── /mission-outreach
├── /projects
│   └── /:id (project detail)
├── /events
│   ├── Upcoming events
│   ├── Past events
│   └── /:id (event detail)
├── /resources
│   ├── Reports
│   ├── Publications
│   └── Downloads
├── /gallery
│   ├── Album list
│   └── /:id (album detail with lightbox)
├── /contact
│   ├── Contact form
│   └── Map (if approved)
└── /search
    └── Results (churches, events, news, resources)

AUTHENTICATED ADMIN PORTAL
├── /login (unauthenticated)
├── /admin
│   ├── /admin/dashboard (authenticated)
│   ├── /admin/organization (churches, sub-branches)
│   ├── /admin/leadership (pastor, deacon, office-bearers)
│   ├── /admin/samilani (committees, appointments)
│   ├── /admin/announcements (create, publish, manage)
│   ├── /admin/events (create, publish, manage)
│   ├── /admin/website-content
│   │   ├── /admin/website-content/settings (contact, footer, identity)
│   │   ├── /admin/website-content/banners (hero carousel)
│   │   ├── /admin/website-content/pages (About, Vision, etc.)
│   │   ├── /admin/website-content/resources (documents)
│   │   └── /admin/website-content/gallery (albums, photos)
│   ├── /admin/users (identity, roles, scopes)
│   └── /admin/audit (access history)
```

---

## 5. Proposed Component Hierarchy

### Frontend Component Structure
```
App.tsx (router)
├── <PublicLayout>
│   ├── <ContactStrip /> (top dark bar)
│   ├── <IdentityHeader /> (logo, name, tagline, map, scripture)
│   ├── <PublicNavBar /> (11-item navigation + search)
│   ├── <Outlet /> (page content)
│   └── <Footer /> (address, contact, social, copyright)
│
├── <AdminLayout> (preserve existing)
│   ├── <TopBar /> (existing)
│   ├── <Sidebar /> (reorganized for admin sections)
│   ├── <Outlet /> (admin page content)
│   └── [optional footer]
│
└── <LoginPage /> (unauthenticated)

PUBLIC PAGES
├── <HomePage>
│   ├── <HeroCarousel slides={banners} />
│   ├── <QuickLinkGrid tiles={quickLinks} />
│   ├── <FeaturePanels>
│   │   ├── <AboutPanel content={} image={} />
│   │   ├── <VisionPanel content={} />
│   │   ├── <EventsPanel events={upcoming} />
│   │   └── <NewsPanel announcements={latest} />
│   └── </FeaturePanels>
│
├── <AboutPage> (sections: Overview, History, Vision, Leadership, Governance)
├── <ChurchDirectoryPage> (search/filter + list)
├── <ChurchDetailPage> (name, location, contact, sub-branches, image)
├── <MinistryPage> (description, committee info, office-bearers)
├── <MissionOutreachPage> (content, images, links)
├── <ProjectsPage> (list + detail)
├── <EventsPage> (upcoming, past, detail pages)
├── <ResourcesPage> (categories: Reports, Publications, Downloads)
├── <GalleryPage> (albums, lightbox viewer)
├── <ContactPage> (form + map)
└── <SearchResultsPage> (unified results)

ADMIN PAGES (reorganized under /admin)
├── <DashboardPage> (existing, moved to /admin/dashboard)
├── <OrganizationPage> (churches, sub-branches CRUD)
├── <LeadershipPage> (appointments, history)
├── <SamilaniPage> (committees, positions, office-bearers)
├── <AnnouncementsPage> (create, publish, manage)
├── <EventsPage> (admin version: create, publish, manage)
├── <WebsiteContentPage>
│   ├── <SettingsForm /> (contact, footer, identity)
│   ├── <BannerEditor /> (hero carousel management)
│   ├── <PageContentEditor /> (About, Vision, etc.)
│   ├── <ResourceManager /> (upload, organize, publish)
│   └── <GalleryManager /> (albums, photos, publish)
├── <UsersPage> (identity, roles, scopes)
└── <AuditPage> (access logs)
```

---

## 6. Shared Data & API Mapping

### Data Sources for Public Website

| Public Section | Backend API | Current Status | Shared with Admin | Notes |
|----------------|-------------|-----------------|------------------|-------|
| **About UBCA** | `/api/v1/public/association/about` | None | Admin can edit | Stored in WebsiteSettings or PublicPage entity |
| **Vision** | `/api/v1/public/association/vision` | None | Admin can edit | Stored in WebsiteSettings or PublicPage entity |
| **Churches** | `/api/v1/public/churches?published=true` | Demo only | Admin manages Church entities | Filter by published status and public visibility flag |
| **Sub-branches** | `/api/v1/public/churches/:id/sub-branches` | Demo only | Admin manages SubBranch entities | Filter by published status |
| **Ministries** | `/api/v1/public/ministries/:type?published=true` | Demo only | Admin manages SamilaniCommittee | Filter by type and public visibility |
| **Committee Leaders** | `/api/v1/public/ministries/:id/office-bearers` | Demo only | Linked to Appointment entity | Only public-approved office-bearers |
| **Events** | `/api/v1/public/events?status=published&date>=today` | Demo only | Admin-managed Event entity | Filter by published status and future dates |
| **Announcements/News** | `/api/v1/public/announcements?published=true&audience=public` | Demo only | Admin-managed Announcement entity | Filter by published + public audience |
| **Hero Banners** | `/api/v1/public/banners?active=true` | None | Admin-managed BannerSlide entity | Carousel data, images, links, CTA text |
| **Resources** | `/api/v1/public/resources?published=true` | None | Admin uploads/organizes ResourceDocument | Filter by published, categorized |
| **Gallery** | `/api/v1/public/gallery/albums?published=true` | None | Admin manages GalleryAlbum and GalleryPhoto | Hierarchical: Album → Photo |
| **Contact Info** | `/api/v1/public/contact` | None | Admin edits in WebsiteSettings | Phone, email, address, social URLs |
| **Website Settings** | `/api/v1/public/settings` | None | Admin-only CRUD at `/api/v1/admin/website-settings` | Tagline, logo, copyright, colors (future) |

### API Design Pattern (Draft)

**Public endpoints** (no auth, filtered for published/public records):
```
GET /api/v1/public/churches
GET /api/v1/public/churches/:id
GET /api/v1/public/events
GET /api/v1/public/announcements
GET /api/v1/public/settings
POST /api/v1/public/contact (form submission)
GET /api/v1/public/search?q=...&type=...
```

**Admin endpoints** (Auth required, Admin role, CRUD):
```
POST /api/v1/admin/churches
GET /api/v1/admin/churches
PUT /api/v1/admin/churches/:id
DELETE /api/v1/admin/churches/:id

POST /api/v1/admin/website-settings/banners
GET /api/v1/admin/website-settings
PUT /api/v1/admin/website-settings

POST /api/v1/admin/resources
GET /api/v1/admin/resources
DELETE /api/v1/admin/resources/:id

POST /api/v1/admin/gallery/albums
POST /api/v1/admin/gallery/albums/:id/photos (upload)
DELETE /api/v1/admin/gallery/albums/:id
```

---

## 7. Proposed Admin Content-Management Additions

### New Admin Screens (Under `/admin/website-content`)

| Screen | Purpose | Entities | Capabilities |
|--------|---------|----------|--------------|
| **Website Settings** | Edit global site config | WebsiteSettings | Edit contact (email, phone), address, tagline, social URLs, copyrightText, logo URL |
| **Banner Carousel** | Manage hero slides | BannerSlide | Create/reorder/delete slides; upload/replace image; edit heading, subheading, CTA text, target link; publish/unpublish; preview |
| **Public Pages** | Edit static content | PublicPage | Edit About, Vision, History, etc.; bilingual rich text; upload hero image; publish/archive; preview |
| **Resources Manager** | Upload documents | ResourceDocument | Upload PDF/DOC; categorize (Reports, Publications, Downloads); edit title, description, language, publish date; publish/unpublish |
| **Gallery Manager** | Manage photos | GalleryAlbum, GalleryPhoto | Create albums; bulk upload photos; reorder; edit captions, alt text; publish albums; delete photos |
| **Announcements** | Create announcements | Announcement (existing) | Create bilingual announcement; set audience (public, internal, church-specific); publish/schedule/archive; view on site |
| **Events** | Create events | Event (existing) | Create bilingual event; set date, time, location; set audience visibility (public/internal); publish; view on site |

### New Entities Required

```java
// WebsiteSettings – singleton or first-record pattern
{
  id: UUID,
  taglineEnglish: String,
  taglineOdia: String,
  phoneNumber: String,
  emailAddress: String,
  addressEnglish: String,
  addressOdia: String,
  copyrightText: String,
  logoUrl: String, // or base64
  facebookUrl: String,
  youtubeUrl: String,
  whatsappNumber: String,
  createdAt: Timestamp,
  updatedAt: Timestamp
}

// BannerSlide – for hero carousel
{
  id: UUID,
  title: String,
  titleOdia: String,
  subtitle: String,
  subtitleOdia: String,
  imageUrl: String, // or base64
  ctaText: String,
  ctaTextOdia: String,
  targetLink: String,
  displayOrder: Integer,
  isActive: Boolean,
  publishedAt: Timestamp,
  createdAt: Timestamp,
  updatedAt: Timestamp
}

// PublicPage – for About, Vision, etc.
{
  id: UUID,
  slug: String, // "about", "vision", "history", "governance"
  titleEnglish: String,
  titleOdia: String,
  contentEnglish: String, // HTML or Markdown
  contentOdia: String,
  heroImageUrl: String,
  isPublished: Boolean,
  publishedAt: Timestamp,
  createdAt: Timestamp,
  updatedAt: Timestamp
}

// ResourceDocument – for Reports, Publications, Downloads
{
  id: UUID,
  titleEnglish: String,
  titleOdia: String,
  descriptionEnglish: String,
  descriptionOdia: String,
  category: Enum, // REPORTS, PUBLICATIONS, DOWNLOADS
  documentUrl: String,
  documentType: String, // "PDF", "DOC", etc.
  language: Enum, // ENGLISH, ODIA, BILINGUAL
  publishedDate: LocalDate,
  isPublished: Boolean,
  createdAt: Timestamp,
  updatedAt: Timestamp
}

// GalleryAlbum – for photo albums
{
  id: UUID,
  titleEnglish: String,
  titleOdia: String,
  descriptionEnglish: String,
  descriptionOdia: String,
  coverImageUrl: String,
  displayOrder: Integer,
  isPublished: Boolean,
  publishedAt: Timestamp,
  createdAt: Timestamp,
  updatedAt: Timestamp
}

// GalleryPhoto – individual photos in album
{
  id: UUID,
  albumId: UUID, // FK to GalleryAlbum
  imageUrl: String,
  captionEnglish: String,
  captionOdia: String,
  altText: String,
  displayOrder: Integer,
  createdAt: Timestamp,
  updatedAt: Timestamp
}

// ContactSubmission – for contact form
{
  id: UUID,
  nameEnglish: String,
  emailAddress: String,
  phoneNumber: String,
  subjectEnglish: String,
  messageEnglish: String,
  submittedAt: Timestamp,
  isRead: Boolean,
  readAt: Timestamp
}
```

### Publish/Draft Workflow

Add `isPublished` / `publishedAt` to existing entities:
- **Church** – Allow publishing only specific churches publicly
- **SubBranch** – Allow publishing only specific sub-branches
- **SamilaniCommittee** – Allow publishing committee info (not all internal details)
- **Announcement** – Already supports (keep existing)
- **Event** – Already supports (keep existing)
- **Appointment** (pastor, deacon, office-bearer) – Add `isPublicVisible` flag for public display

---

## 8. Public/Private Data Boundaries

### Data Visibility Rules

| Entity/Field | Public API | Admin API | Rules |
|--------------|-----------|-----------|-------|
| **Church** | Name, location, contact (if public), sub-branches (if published) | Full record | Filter `isPublished=true` on public API; do not expose internal notes |
| **SubBranch** | Name, location, parent church | Full record | Filter `isPublished=true`; not exposed if parent church is private |
| **SamilaniCommittee** | Name, description, public office-bearers | Full record + appointments | Only return committees marked public; only show office-bearers with `isPublicVisible=true` |
| **Appointment** (pastor, deacon) | Name, position, effective dates (if public) | Full record | Add `isPublicVisible` flag; never expose phone/email unless explicitly marked |
| **Announcement** | Only if audience includes "public" or status="published" | Full record | Never expose internal-only announcements; validate audience on API |
| **Event** | Only if `isPublished=true` and audience includes "public" | Full record | Filter on API; do not expose internal events |
| **User** | Never | Never (Admin only) | Finance entries, internal-only records must never leak to public |
| **Finance** | Never | Deferred | Out of scope for this phase |
| **Contact/Phone/Email** | Only if explicitly marked public in WebsiteSettings | Full record | Admin controls what contact info is public |

### Authorization Matrix for Public Endpoints

| Endpoint | Auth Required | Filter Applied | Example Query |
|----------|---------------|-----------------|----------------|
| `GET /api/v1/public/churches` | No | `isPublished=true` | Public, active churches only |
| `GET /api/v1/public/churches/:id` | No | `isPublished=true` | 404 if not published |
| `GET /api/v1/public/events` | No | `isPublished=true AND date >= TODAY` | Future published events only |
| `GET /api/v1/public/announcements` | No | `isPublished=true AND audience IN ('public', 'all')` | No internal announcements |
| `GET /api/v1/public/settings` | No | Public fields only (not secrets) | Phone, email, social URLs only |
| `POST /api/v1/public/contact` | No | Input validation + rate limit | Form submission, no auth |
| `GET /api/v1/public/search` | No | Only public/published records | Search filtered results |

---

## 9. Implementation Sequence (Recommended)

### Phase B: Public Website Shell
1. Create `PublicLayout` component with header, nav, footer structure
2. Add public routes (React Router setup)
3. Create website settings admin screen and API
4. Create contact strip, identity header, navigation bar, footer components
5. Implement responsive mobile menu
6. Create placeholder pages for all public routes

### Phase C: Home Page
1. Implement hero carousel component and admin banner management
2. Create quick-link tile grid
3. Create home page panels (About, Vision, Upcoming Events, Latest News)
4. Connect to demo data initially; refine UI/styling

### Phase D: Public Information Pages
1. Implement About UBCA page (sections: Overview, History, Vision, Leadership)
2. Implement Church Directory (search, list, detail pages)
3. Implement Ministries (Mandali, Youth, Sundayschool, Mahila) pages
4. Implement Mission & Outreach, Projects, Events (public list), Resources, Gallery, Contact pages
5. Ensure bilingual rendering on all pages

### Phase E: Content Management Integration
1. Create persistent data entities (Church, Event, Announcement, etc.) with `isPublished` flags
2. Build Flyway migrations for public website schema
3. Implement actual Spring Boot repositories and services
4. Create admin CRUD endpoints for website content (settings, banners, pages, resources, gallery)
5. Implement access control filters on public APIs
6. Build admin forms for each content type

### Phase F: Validation & Testing
1. Test all public routes without authentication
2. Test admin CRUD and permission enforcement
3. Verify public/private content separation
4. Test English and Odia rendering
5. Test mobile responsiveness
6. Run existing backend tests; add new public API tests

---

## 10. Required Schema/API Changes

### New Flyway Migration
Create `V2__public_website_schema.sql`:
```sql
-- WebsiteSettings
CREATE TABLE website_settings (
  id UUID PRIMARY KEY,
  tagline_english VARCHAR(255),
  tagline_odia VARCHAR(255),
  phone_number VARCHAR(20),
  email_address VARCHAR(100),
  address_english TEXT,
  address_odia TEXT,
  copyright_text VARCHAR(255),
  logo_url TEXT,
  facebook_url VARCHAR(255),
  youtube_url VARCHAR(255),
  whatsapp_number VARCHAR(20),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- BannerSlide
CREATE TABLE banner_slide (
  id UUID PRIMARY KEY,
  title VARCHAR(255),
  title_odia VARCHAR(255),
  subtitle TEXT,
  subtitle_odia TEXT,
  image_url TEXT NOT NULL,
  cta_text VARCHAR(100),
  cta_text_odia VARCHAR(100),
  target_link VARCHAR(500),
  display_order INTEGER,
  is_active BOOLEAN DEFAULT true,
  published_at TIMESTAMP,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- [Similar for PublicPage, ResourceDocument, GalleryAlbum, GalleryPhoto, ContactSubmission]
-- [Add isPublished flags to Church, SubBranch, Event, Announcement]
-- [Add isPublicVisible to Appointment entities]
```

### New Spring Boot Controllers
```java
// Public endpoints (no @PreAuthorize)
@RestController
@RequestMapping("/api/v1/public")
public class PublicApiController {
  GET /churches
  GET /churches/:id
  GET /events
  GET /announcements
  GET /settings
  POST /contact
  GET /search
}

// Admin endpoints (require authorization)
@RestController
@RequestMapping("/api/v1/admin")
public class AdminApiController {
  POST /website-settings
  GET /website-settings
  PUT /website-settings/:id
  POST /banners
  GET /banners
  DELETE /banners/:id
  // ... and 20+ more for pages, resources, gallery, etc.
}
```

---

## 11. Risks & Decisions Requiring Approval

### Business/Content Risks
1. **Logo Asset:** Reference screenshot shows UBCA logo; confirm actual approved logo exists and usage rights
2. **Odisha Map:** Reference shows regional map; source and usage rights must be verified
3. **Official Content:** Confirm all text (tagline, vision, mission) is approved; do not invent official statements
4. **Hardcoded Contact Details:** Reference screenshot contains example contact details; clarify which are real
5. **Copyright Year:** Auto-generate in footer; confirm current year is acceptable or if fixed year needed

### Technical Decisions
1. **Image Storage:** Use hardcoded URLs, base64, or blob storage for uploaded images?
2. **Search Implementation:** Simple substring match, full-text search, or Elasticsearch?
3. **Form Spam Protection:** Rate limiting, CAPTCHA, or admin-only review workflow?
4. **Gallery Lightbox Library:** React-specific library (react-medium-image-zoom, react-photo-gallery) or custom?
5. **Carousel Library:** Swiper, React Slick, or build custom?
6. **Rich Text Editor:** For public page content (About, Vision), use markdown or WYSIWYG editor?
7. **Document Upload:** Max file size, allowed types, virus scan requirement?

### Scope Clarifications
1. **Ministry Committees:** Should committee details be fully public, or only office-bearer names/positions?
2. **Church Sub-branches:** Always published with parent, or independently controllable?
3. **Finance Reports:** Out of scope for Phase A, but should public resources category include any finance reports?
4. **Internal Announcements:** How to distinguish internal (e.g., finance meeting) from public announcements in UI?
5. **Pagination/Search:** Define page size, search result limit, sorting order
6. **SEO/Meta Tags:** Need meta descriptions, Open Graph tags, schema.org markup?

### Authorization Clarifications
1. **Non-Admin Publishing:** Future phase?  For now, Admin-only confirmed.
2. **Draft/Pending Approval Workflow:** Just draft/published, or three-state (draft, pending, published)?
3. **Scheduled Publishing:** Support future-date publishing, or immediate only?
4. **Content Versioning:** Keep history of changes, or just current version?

---

## 12. Summary of Phase A Findings

### Strengths of Current Foundation
✓ React + TypeScript + Spring Boot + PostgreSQL stack is solid  
✓ Extensive documentation and business rules already captured  
✓ Bilingual (English/Odia) support established from start  
✓ Security framework (Spring Security) in place  
✓ Admin-only initial scope reduces initial complexity  

### Major Gaps
✗ No persistent data entities (Church, Event, Announcement)  
✗ No public routes or public API  
✗ No content management (CMS) UI  
✗ No hero carousel, quick-link, or public page components  
✗ Single admin dashboard; no public/private layout separation  
✗ Demo data only; no real database integration  

### Effort Estimate
- **Backend:** ~80–120 hours (entities, repositories, services, APIs, filters, auth checks)
- **Frontend:** ~100–150 hours (layout components, pages, forms, carousel, responsive design)
- **Database:** ~20 hours (schema design, Flyway migrations, seed data)
- **Testing:** ~40–60 hours (API tests, auth tests, public/private boundaries, mobile testing)
- **Total Phase A–F:** ~240–390 hours (depending on library choices, design system reuse, and approval speed)

---

## 13. Next Steps (Awaiting Approval)

### For Review
1. **Route Structure:** Confirm public route design and admin route reorganization
2. **New Entities:** Approve WebsiteSettings, BannerSlide, PublicPage, ResourceDocument, GalleryAlbum entities
3. **Publishing Model:** Confirm draft/published workflow and audience targeting rules
4. **Admin Screen Scope:** Prioritize which content-management screens to build first
5. **Search Scope:** Confirm whether full-text search or simple filter is needed
6. **Image Handling:** Decide on image storage strategy (URL, base64, or upload service)

### Design Approval Needed
1. Component hierarchy and layout structure
2. Responsive breakpoints and mobile behavior
3. Color palette and typography for public site (approve against reference screenshot)
4. Icon set for quick-link tiles
5. Hero carousel interaction (auto-scroll, manual controls, slides-per-view)

### Business Approval Needed
1. Which of the 7 reference layout sections have approved content vs. placeholder
2. Confirmation of real contact details, logo, and official text
3. Decision on internal vs. public announcements and visibility rules
4. Approval of any form submission handling (contact form email, storage, review workflow)

---

## Documents Ready for Review

| Phase | Document | File | Status |
|-------|----------|------|--------|
| A | Phase A Audit (this) | `phase-a-public-website-audit.md` | Ready |
| — | Current diagram (optional) | — | To create in Phase B |
| — | Component map | — | To create in Phase B |
| — | API specification | — | To create in Phase E |
| — | Test plan | — | To create in Phase F |

---

**End of Phase A Audit Document**

---

## Approval Checkpoint

### Phase A Sign-Off Required

Before proceeding to Phase B, confirm:

- [ ] Current state summary is accurate
- [ ] Screenshot-to-feature mapping is complete
- [ ] Gap analysis is comprehensive
- [ ] Proposed routes and components are acceptable
- [ ] Entity design aligns with existing approved schema decisions
- [ ] No conflicting decisions with existing POC scope (business-decisions.md, role-permission-matrix.md)
- [ ] Technical risks and open decisions are documented
- [ ] Next steps are clear

**Prepared by:** GitHub Copilot  
**Date:** December 3, 2026  
**Status:** Awaiting review and approval before Phase B begins
