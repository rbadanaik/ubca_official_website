# UBCA Public Website Enhancement – Stage 1: Content Audit

**Date:** December 3, 2026  
**Status:** Audit only – no code changes  
**Execution Stage:** 1 of 5  
**Source Document:** `docs/source-content/website-documents.docx`

---

## Overview

This Stage 1 audit maps the officially supplied UBCA content (from `website documents.docx`) to the proposed public website structure, analyzes current API/entity capabilities, identifies missing features, and produces a prioritized implementation plan for Stages 2–5.

**Key Principle:** Do not invent, shorten, or modify official UBCA content. Preserve exact wording from the source; flag discrepancies for editorial review before publication.

---

## 1. Content Inventory & Page Mapping

### 1.1 Home Page

**Components to Display:**
- Logo and association name
- Tagline (from WebsiteSettings)
- Welcome message: "A Message from the President"
- General Secretary's greeting
- Vision statement excerpt
- About UBCA summary excerpt with "Learn more" link to full About page
- Featured churches (small selection, e.g., 3–4 published main-line churches)
- Featured ministries (small selection, e.g., 2–3)
- Upcoming public events (if any exist and are published)
- Latest public announcements/news (if any exist and are published)
- Quick-link tiles to About, Churches, Ministries, Mission & Outreach, Projects, Events, Resources, Gallery, Contact

**Source Content Supplied:**
✓ President's message (Rev. Hazael Pani) – Full text provided
✓ General Secretary's message (Rev. Lalit Kumar Bardhan) – Full text provided
✓ Mission statement – Full text provided
✓ Vision statement excerpt – Provided ("To build a spiritually strong, united, and mission-oriented Baptist fellowship...")

**Data Models Required:**
- `LeadershipMessage` (for President and General Secretary messages)
- `WebsiteSettings` (for logo, tagline, association name)
- `PublicPage` (for About summary on home)
- `Church` entity with `isPublished` flag
- `Ministry` entity with `isPublished` flag
- `Event` entity with `isPublished` flag (shared from admin portal)
- `Announcement` entity with `isPublished` flag and `audience` filtering (shared from admin portal)

**Admin Functions Required:**
- Edit President/General Secretary messages
- Manage featured churches/ministries selection
- Publish/unpublish events and announcements

**APIs Required:**
- `GET /api/v1/public/home` – Composite response with all home components
- `GET /api/v1/public/messages` – President and General Secretary messages

---

### 1.2 About UBCA Page

**Components to Display:**

#### History Section
- **Heading:** "History quotation" → "Tell your children about it, let your children tell their children, and their children the next generation." — Joel 1:3
- **Full history text:** Complete original source text (provided in prompt)
  - Begins: "The Utkal Baptist Churches Association (UBCA), also known as Utkal Baptist Mandali Sammilani..."
  - Includes founding date: 1922
  - Registration: Regd. No-7404/403, Dated on 5-Dec-1973 | 5-Dec-1974 ✅ [UBCA confirmed]
  - Key dates: First baptism 17.03.1907, First Mandali 7th March 1910, First association 19.02.1922
  - Historical names and spelling variations (all confirmed as correct by UBCA)
  - Final statement: "35 main line churches and more than 120 branch churches" ✅ [UBCA confirmed: both historical and current accurate]

#### Vision Section
- **Title:** "Vision"
- **Text:** "To build a spiritually strong, united, and mission-oriented Baptist fellowship that transforms lives and communities through the love of Jesus Christ."

#### Mission Section
- **Title:** "Mission"
- **Text:** "To proclaim Christ, make disciples, strengthen local churches, equip leaders, and extend God's Kingdom through evangelism, church planting, education, and compassionate service."

**Source Content Supplied:**
✓ Full history text with Joel quotation
✓ Vision statement
✓ Mission statement

**Data Models Required:**
- `PublicPage` entity with:
  - `slug = "about"`
  - `titleEnglish = "About UBCA"`
  - `contentEnglish` = full history (HTML or Markdown)
  - `contentOdia` = (to be supplied/translated by UBCA)
  - `visionEnglish`, `visionOdia`
  - `missionEnglish`, `missionOdia`
  - `isPublished`, `publishedAt`

**Admin Functions Required:**
- Edit About/History/Vision/Mission content
- Manage Odia translations
- Preview before publishing

**APIs Required:**
- `GET /api/v1/public/association` – Returns association overview, history, vision, mission

---

### 1.3 Our Churches (Church Directory)

**Components to Display:**
- Searchable directory with two tabs: "Main Line Churches" (35) and "Branch Churches" (54+)
- Search by church name
- Filters for church type
- Church list with name, status, location (if available)
- Detail pages for each church with:
  - Full name (English and Odia if available)
  - Church type
  - Location
  - Public contact details (if Admin marks as public)
  - Description (if provided by Admin)
  - Images (if Admin uploads)
  - Parent church (if sub-branch)

**Source Content Supplied:**
✓ Main-line church names (35 entries, but see data-quality warning below)
✓ Branch church names (54 entries provided)

**Data-Quality Items – UBCA Confirmed:**
✅ **DUPLICATE ENTRIES – RESOLVED:** The 35 main-line churches include:
  - **Gumma Baptist Church** – Two churches in the same village, both part of UBCA
  - **New Kekesing Baptist Church** – Two distinct churches
  - Result: All 35 entries are valid; no duplicates to remove

✅ **BRANCH CHURCH COUNT – RESOLVED:** Source states "more than 120 branch churches." Currently 54 names supplied; additional names will be provided in future updates. Proceed with 54 for now.

✅ **SPELLING VARIATIONS – CONFIRMED:** All historical spellings in source document are correct and official:
  - Glandening/Glandning (both correct as used)
  - Buruding/Ashraygarh (both correct as used)
  - Badpada/Badapada (both correct as used)
  - Paralakhemundi/Parlakhemundi (both correct as used)
  - Titlagada/Titlagarh (both correct as used)

✅ **REGISTRATION DATE – RESOLVED:** Changed format to 5-Dec-1973 | 5-Dec-1974 (year options: 1973 or 1974)

**Data Models Required:**
- `Church` entity with:
  - `name`, `nameOdia`
  - `churchType` = enum("MAIN_LINE", "BRANCH")
  - `parentChurchId` (FK, optional)
  - `location`, `locationOdia`
  - `description`, `descriptionOdia`
  - `phone`, `email` (optional, public-only if `isPublicVisible=true`)
  - `imageUrl`
  - `isPublished`, `publishedAt`
  - `isPublicVisible` (for contact details)

**Admin Functions Required:**
- Create/edit church records
- Classify as main-line or branch
- Set parent-child relationships
- Upload church images
- Control public visibility of contact details
- Publish/unpublish individual churches
- Bulk import from source list

**APIs Required:**
- `GET /api/v1/public/churches?type=main_line&search=...` – Paginated, filterable church directory
- `GET /api/v1/public/churches/{slug}` – Church detail page
- Validation: Must not expose internal contact info unless `isPublicVisible=true`

---

### 1.4 Ministries & Committees

**Components to Display:**
- Ministry overview page with tiles for:
  1. Youth Ministry (Khristiya Udjogo Samiti Sammilani)
  2. Sunday School Ministry (Sunday School Samiti Sammilani)
  3. Women Ministry (Mahila Samiti Sammilani)
  4. Prayer Meeting Committee
- Detail page for each ministry showing full description

**Source Content Supplied:**
✓ **Youth Ministry** – Full description provided
✓ **Sunday School Ministry** – Full description provided
✓ **Women Ministry** – Full description provided (established 12th October 1984)
✓ **Prayer Meeting Committee** – Full description provided
✗ **Mandali Samilani** – No narrative provided (do not invent)

**Data Models Required:**
- `Ministry` entity with:
  - `slug` = ministry identifier
  - `titleEnglish`, `titleOdia`
  - `descriptionEnglish`, `descriptionOdia` (full text)
  - `category` = enum or display type
  - `displayOrder`, `isPublished`, `publishedAt`
  - **Note:** Separate from internal `SamilaniCommittee` office-bearer structure

**Admin Functions Required:**
- Edit ministry descriptions
- Manage Odia translations
- Reorder display
- Publish/unpublish

**APIs Required:**
- `GET /api/v1/public/ministries` – Ministry list
- `GET /api/v1/public/ministries/{slug}` – Ministry detail

**Important Separation:**
- Public ministry **descriptions** are content entities
- Internal committee **structure, office-bearers, appointments, permissions** remain private
- Public API must expose only the descriptive narratives, not office-bearer names/contact/roles/permissions

---

### 1.5 Mission & Outreach

**Components to Display:**
- **Heading:** "Go or Send" Gospel Mission of UBCA
- **Description:** Complete supplied text
- **Mission fields:** Gosani, Gunupur, Mohana
- **Evangelist count:** Nine paid evangelists
- **Results summary:** As described in source

**Source Content Supplied:**
✓ Full mission narrative provided
✓ Mission field names (Gosani, Gunupur, Mohana)
✓ Evangelist count: 9 paid evangelists ✅ [As of December 2026]
✗ Evangelist identities/personal details – Not supplied (do not invent)

**Data Models Required:**
- `MissionInitiative` or `PublicPage` with:
  - `slug = "mission-outreach"`
  - `titleEnglish`, `titleOdia`
  - `descriptionEnglish`, `descriptionOdia` (full text)
  - `missionFields` (list or relationship)
  - `isPublished`, `publishedAt`

**Admin Functions Required:**
- Edit mission description
- Manage mission field list
- Publish/unpublish

**APIs Required:**
- `GET /api/v1/public/mission-outreach` – Mission description and details

---

### 1.6 Projects

**Components to Display:**
Two projects with full descriptions:

#### Project 1: Education Support Project – UBCA (Supported by CBM India)
- **Title:** Education Support Project – UBCA
- **Supporting Partner:** CBM India
- **Full description:** Provided in source
- **Status:** Complete program description; no current metrics supplied
- **Locations:** Implied (served UBCA-affiliated churches)

#### Project 2: Computer Education and Skill Development Project – UBCA (Supported by CBM India)
- **Title:** Computer Education and Skill Development Project – UBCA
- **Supporting Partner:** CBM India
- **Full description:** Provided in source
- **Training centres:** Paralakhemundi, Gumma, Nuagada, Badapada, Talada, Andarsing, Rayagada
- **Reported metrics:** "more than 400 students successfully completing computer training" ⚠️ [Requires date/verification]

**Source Content Supplied:**
✓ Full descriptions for both projects
✓ Training centre locations (7 centres listed)
✓ Reported metrics: "More than 400 students" ✅ [As of December 2026]
✗ Project dates, current status, photos – Not supplied

**Data Models Required:**
- `Project` entity with:
  - `slug`, `titleEnglish`, `titleOdia`
  - `descriptionEnglish`, `descriptionOdia` (full text)
  - `supportingPartner` (text field or relationship)
  - `locations` (list)
  - `imageUrl` (optional)
  - `startDate`, `endDate` (optional, only if Admin provides)
  - `metrics` (text, e.g., "more than 400 students")
  - `metricsDate` (optional, to track when metric was current)
  - `isPublished`, `publishedAt`

**Admin Functions Required:**
- Create/edit project records
- Add/remove locations
- Upload project images
- Update metrics with dates
- Publish/unpublish

**APIs Required:**
- `GET /api/v1/public/projects` – Project list
- `GET /api/v1/public/projects/{slug}` – Project detail

---

### 1.7 Events

**Components to Display:**
- Upcoming public events (if published)
- Past public events (optional)
- Event detail pages

**Source Content Supplied:**
✗ **No event records provided** – Source only states "Conferences, conventions and training programmes"

**Implementation:**
- Use existing shared `Event` entity from admin portal
- Filter: `isPublished=true` AND `audience` includes "public"
- Do not create placeholder/example events
- Show "No upcoming events have been published yet" state if empty

**Data Models Required:**
- Reuse existing `Event` entity with additions:
  - `isPublished`, `publishedAt` (if not already present)
  - `audience` field or relationship (if not already present)

**Admin Functions Required:**
- Publish/unpublish events (using existing admin portal)
- Set audience visibility (using existing admin portal)

**APIs Required:**
- `GET /api/v1/public/events?upcomingOnly=true&limit=5` – Featured upcoming events
- `GET /api/v1/public/events?all=true` – Full public event list (with pagination)
- `GET /api/v1/public/events/{slug}` – Event detail

---

### 1.8 Resources

**Components to Display:**
- Categorized resources: Annual Reports, Publications, Downloads
- Resource list with title, category, language, publication date
- Download links (secure, public-only)

**Source Content Supplied:**
✗ **No resource records or files provided** – Source only states "Annual reports, publications and documents"

**Implementation:**
- Do not create placeholder documents
- Show "Resources coming soon" state if empty
- When Admin uploads resources, display with proper metadata

**Data Models Required:**
- `PublicResource` entity with:
  - `titleEnglish`, `titleOdia`
  - `descriptionEnglish`, `descriptionOdia`
  - `category` = enum("ANNUAL_REPORTS", "PUBLICATIONS", "DOWNLOADS")
  - `language` = enum("ENGLISH", "ODIA", "BILINGUAL")
  - `fileUrl` (secure, not directly exposed in public response)
  - `fileType` (PDF, DOC, etc.)
  - `publicationDate`
  - `isPublished`, `publishedAt`

**Admin Functions Required:**
- Upload resources
- Categorize and tag
- Publish/unpublish
- Manage file storage

**APIs Required:**
- `GET /api/v1/public/resources?category=...` – Resource list with filtering
- `GET /api/v1/public/resources/{slug}` – Resource detail
- `GET /api/v1/public/resources/{slug}/download` – Secure download (must enforce public visibility)

---

### 1.9 Gallery

**Components to Display:**
- Album list
- Album detail pages with image gallery/lightbox
- Captions and alt text for accessibility

**Source Content Supplied:**
✗ **No gallery images or albums provided** – Source only states "Photos and videos"

**Implementation:**
- Do not use stock images or placeholder photos
- Show "Gallery coming soon" state if empty
- When Admin uploads albums, display with proper metadata

**Data Models Required:**
- `GalleryAlbum` entity with:
  - `titleEnglish`, `titleOdia`
  - `descriptionEnglish`, `descriptionOdia`
  - `coverImageUrl`
  - `displayOrder`
  - `isPublished`, `publishedAt`

- `GalleryMedia` entity with:
  - `albumId` (FK)
  - `mediaUrl` (image or video)
  - `mediaType` = enum("IMAGE", "VIDEO")
  - `captionEnglish`, `captionOdia`
  - `altText` (for accessibility)
  - `displayOrder`

**Admin Functions Required:**
- Create albums
- Upload images/videos
- Add captions and alt text
- Reorder media
- Publish/unpublish albums

**APIs Required:**
- `GET /api/v1/public/gallery/albums` – Album list
- `GET /api/v1/public/gallery/albums/{slug}` – Album detail with media

---

### 1.10 Contact Us

**Components to Display:**
Two office locations with contact information:

#### Register Office
```
Mission Bungalow,
Talada,
Post- Chheligada,
Via- R. Udayagiri,
Dist. Gajapati,
Odisha-761016,
India

Email: ubca1922@yahoo.co.in
Contact: +91 9704281507, +91 9078529750
```

#### Administrative Office
```
UBCA's New Administrative Office,
Near Old District Court,
Paralakhemundi,
Dist. Gajapati,
Odisha-761200,
India

Email: ubca1922@yahoo.co.in
Contact: +91 9704281507, +91 9078529750
```

**Components:**
- Contact form (name, email, phone, subject, message)
- Both office addresses
- Phone numbers (actionable `tel:` links)
- Email addresses (actionable `mailto:` links)
- Optional: Map pins (only if verified coordinates approved)

**Source Content Supplied:**
✓ Both office addresses (exact text provided)
✓ Email address (ubca1922@yahoo.co.in)
✓ Phone numbers (+91 9704281507, +91 9078529750)
✗ GPS coordinates – Not provided (do not invent)

**Data Models Required:**
- `WebsiteSettings` entity with:
  - `registerOfficeAddress`, `registerOfficeAddressOdia`
  - `registerOfficeEmail`, `registerOfficePhone`
  - `adminOfficeAddress`, `adminOfficeAddressOdia`
  - `adminOfficeEmail`, `adminOfficePhone`

- `ContactSubmission` entity with:
  - `submitterName`, `submitterEmail`, `submitterPhone`
  - `subject`, `message`
  - `submittedAt`, `isRead`, `readAt`

**Admin Functions Required:**
- Edit office addresses and contact details
- View/manage contact form submissions
- Respond to contact submissions (optional, out of scope for MVP)

**APIs Required:**
- `GET /api/v1/public/contact` – Office addresses and contact info
- `POST /api/v1/public/contact` – Submit contact form
  - Input validation
  - Rate limiting
  - No authentication required
  - Response: 201 Created with submission confirmation

---

## 2. Current API & Entity Mapping

### 2.1 Existing Backend Structure

**Current Controllers:**
1. `HealthController.java` – `/api/v1/status` (public, returns `{"status": "ok", "application": "UBCA Management POC"}`)
2. `DemoController.java` – `/api/v1/demo/dashboard` (public, returns fictional bilingual demo data)

**Current Entities (Inferred from Demo Data):**
- No persistent entities yet
- Demo data is hardcoded in Java Maps and Lists
- No actual database schema beyond initial migration `V1__initial_schema.sql` (intentionally minimal)

**Current Repositories:**
- None; demo data is not from database

**Current Services:**
- None dedicated to public content

**Security:**
- `SecurityConfig.java` permits public access to `/api/v1/status`, `/api/v1/demo/**`, actuator endpoints
- Other endpoints require authentication (not yet implemented for real auth)
- Admin-only baseline matrix approved; no non-Admin users in POC

### 2.2 Database Status

**Current Schema (V1__initial_schema.sql):**
- Intentionally minimal
- No finance entities (deferred)
- No public content entities yet
- Ready for extension

**Flyway Migrations:**
- Only V1 exists; ready for V2 (public website schema)

---

## 3. Missing APIs & CMS Features

### 3.1 Public Read APIs (Not Implemented)

| Endpoint | Purpose | Current | Required |
|----------|---------|---------|----------|
| `GET /api/v1/public/home` | Home page composition | ✗ | ✓ |
| `GET /api/v1/public/association` | UBCA overview, vision, mission | ✗ | ✓ |
| `GET /api/v1/public/messages` | President/General Secretary messages | ✗ | ✓ |
| `GET /api/v1/public/churches` | Searchable church directory | ✗ | ✓ |
| `GET /api/v1/public/churches/{slug}` | Church detail | ✗ | ✓ |
| `GET /api/v1/public/ministries` | Ministry list | ✗ | ✓ |
| `GET /api/v1/public/ministries/{slug}` | Ministry detail | ✗ | ✓ |
| `GET /api/v1/public/mission-outreach` | Mission description | ✗ | ✓ |
| `GET /api/v1/public/projects` | Project list | ✗ | ✓ |
| `GET /api/v1/public/projects/{slug}` | Project detail | ✗ | ✓ |
| `GET /api/v1/public/events?...` | Public event list | ✗ | ✓ |
| `GET /api/v1/public/events/{slug}` | Event detail | ✗ | ✓ |
| `GET /api/v1/public/resources?...` | Resource list | ✗ | ✓ |
| `GET /api/v1/public/gallery/albums` | Gallery album list | ✗ | ✓ |
| `GET /api/v1/public/gallery/albums/{slug}` | Album detail | ✗ | ✓ |
| `GET /api/v1/public/contact` | Contact information | ✗ | ✓ |
| `POST /api/v1/public/contact` | Submit contact form | ✗ | ✓ |
| `GET /api/v1/public/search?q=` | Unified public search | ✗ | ✓ |

**Total:** 18 public endpoints required

### 3.2 Admin Management APIs (Not Implemented)

| Endpoint Family | Purpose | Current | Required |
|---|---|---|---|
| `POST/PUT/GET /api/v1/admin/website-settings` | UBCA identity, contact details | ✗ | ✓ |
| `POST/PUT/GET /api/v1/admin/messages` | Leadership messages | ✗ | ✓ |
| `POST/PUT/GET /api/v1/admin/churches` | Church CRUD | ✗ | ✓ |
| `POST/PUT/GET /api/v1/admin/ministries` | Ministry CRUD | ✗ | ✓ |
| `POST/PUT/GET /api/v1/admin/projects` | Project CRUD | ✗ | ✓ |
| `POST/PUT/GET /api/v1/admin/resources` | Resource upload & management | ✗ | ✓ |
| `POST/PUT/GET /api/v1/admin/gallery` | Album & media management | ✗ | ✓ |
| `GET /api/v1/admin/contacts` | Contact form submissions | ✗ | ✓ |

**Total:** 8 admin endpoint families (each with CREATE, READ, UPDATE, DELETE operations)

---

## 4. Data Model & Schema Changes Required

### 4.1 New Entities to Create

```java
// 1. WebsiteSettings (singleton or first-record pattern)
@Entity
@Table(name = "website_settings")
public class WebsiteSettings {
  @Id UUID id;
  String taglineEnglish;
  String taglineOdia;
  String phoneNumber;
  String emailAddress;
  String registerOfficeAddressEnglish;
  String registerOfficeAddressOdia;
  String adminOfficeAddressEnglish;
  String adminOfficeAddressOdia;
  String copyrightText;
  String logoUrl;
  String facebookUrl;
  String youtubeUrl;
  String whatsappNumber;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
}

// 2. LeadershipMessage (for President/General Secretary messages)
@Entity
@Table(name = "leadership_message")
public class LeadershipMessage {
  @Id UUID id;
  @Enumerated MessageType messageType; // PRESIDENT, GENERAL_SECRETARY
  String personName;
  String designation;
  String messageEnglish;
  String messageOdia;
  String scriptureReference;
  Integer displayOrder;
  LocalDateTime publishedAt;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
}

// 3. PublicPage (for About, Vision, Mission, etc.)
@Entity
@Table(name = "public_page")
public class PublicPage {
  @Id UUID id;
  String slug; // "about", "vision", "history", etc.
  String titleEnglish;
  String titleOdia;
  String contentEnglish; // HTML or Markdown
  String contentOdia;
  String heroImageUrl;
  Boolean isPublished;
  LocalDateTime publishedAt;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
}

// 4. Church (extend existing or create if not present)
@Entity
@Table(name = "church")
public class Church {
  @Id UUID id;
  String nameEnglish;
  String nameOdia;
  @Enumerated ChurchType churchType; // MAIN_LINE, BRANCH
  @ManyToOne @JoinColumn(name = "parent_church_id") Church parentChurch; // optional
  String location;
  String locationOdia;
  String description;
  String descriptionOdia;
  String phoneNumber;
  String emailAddress;
  Boolean isPublicVisible; // for contact details
  String imageUrl;
  Boolean isPublished;
  LocalDateTime publishedAt;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
}

// 5. Ministry (new entity for public ministries)
@Entity
@Table(name = "ministry")
public class Ministry {
  @Id UUID id;
  String slug;
  String titleEnglish;
  String titleOdia;
  String descriptionEnglish;
  String descriptionOdia;
  String category;
  Integer displayOrder;
  String imageUrl;
  Boolean isPublished;
  LocalDateTime publishedAt;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
}

// 6. MissionInitiative (for "Go or Send" mission)
@Entity
@Table(name = "mission_initiative")
public class MissionInitiative {
  @Id UUID id;
  String titleEnglish;
  String titleOdia;
  String descriptionEnglish;
  String descriptionOdia;
  Set<String> missionFields; // as JSON or separate table
  String evangelistCount; // "nine paid evangelists"
  Boolean isPublished;
  LocalDateTime publishedAt;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
}

// 7. Project (for education and computer training projects)
@Entity
@Table(name = "project")
public class Project {
  @Id UUID id;
  String slug;
  String titleEnglish;
  String titleOdia;
  String descriptionEnglish;
  String descriptionOdia;
  String supportingPartner; // "CBM India"
  Set<String> locations; // as JSON or separate table
  String imageUrl;
  String metrics; // "more than 400 students"
  LocalDate metricsDate; // when metric was current
  LocalDate startDate;
  LocalDate endDate;
  Boolean isPublished;
  LocalDateTime publishedAt;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
}

// 8. PublicResource (for reports, publications)
@Entity
@Table(name = "public_resource")
public class PublicResource {
  @Id UUID id;
  String slug;
  String titleEnglish;
  String titleOdia;
  String descriptionEnglish;
  String descriptionOdia;
  @Enumerated ResourceCategory category; // ANNUAL_REPORTS, PUBLICATIONS, DOWNLOADS
  @Enumerated LanguageType language; // ENGLISH, ODIA, BILINGUAL
  String fileUrl;
  String fileType; // PDF, DOC, etc.
  Long fileSizeBytes;
  LocalDate publicationDate;
  Boolean isPublished;
  LocalDateTime publishedAt;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
}

// 9. GalleryAlbum (for photos/videos)
@Entity
@Table(name = "gallery_album")
public class GalleryAlbum {
  @Id UUID id;
  String slug;
  String titleEnglish;
  String titleOdia;
  String descriptionEnglish;
  String descriptionOdia;
  String coverImageUrl;
  Integer displayOrder;
  Boolean isPublished;
  LocalDateTime publishedAt;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
}

// 10. GalleryMedia (individual photos/videos)
@Entity
@Table(name = "gallery_media")
public class GalleryMedia {
  @Id UUID id;
  @ManyToOne @JoinColumn(name = "album_id") GalleryAlbum album;
  String mediaUrl;
  @Enumerated MediaType mediaType; // IMAGE, VIDEO
  String captionEnglish;
  String captionOdia;
  String altText;
  Integer displayOrder;
  LocalDateTime createdAt;
  LocalDateTime updatedAt;
}

// 11. ContactSubmission (for contact form)
@Entity
@Table(name = "contact_submission")
public class ContactSubmission {
  @Id UUID id;
  String submitterName;
  String submitterEmail;
  String submitterPhone;
  String subject;
  String message;
  LocalDateTime submittedAt;
  Boolean isRead;
  LocalDateTime readAt;
  String adminNotes;
  LocalDateTime createdAt;
}
```

### 4.2 Flyway Migration Required

**New migration:** `V2__public_website_schema.sql`
- Create all 11 new tables above
- Add `isPublished`, `publishedAt` columns to existing `Event`, `Announcement` entities (if not already present)
- Add `audience` field to `Announcement` entity
- Create indexes on `slug`, `isPublished`, `publishedAt`, `church.churchType`

---

## 5. Public/Private Data Boundaries

### 5.1 Mandatory Data Separation

**Public APIs MUST NOT expose:**
- User accounts, passwords, tokens, authentication metadata
- Internal committee permissions and access scopes
- Private phone numbers or email addresses (unless explicitly marked public by Admin)
- Non-public office-bearer profiles
- Church monthly collections and expenses
- Internal finance reports or attachments
- Internal announcements/notifications
- Audit logs
- Draft/unpublished/archived content
- Private event details
- Non-public documents/media

**Public APIs SHOULD expose:**
- Published church names, locations, public contact (if marked)
- Published ministry descriptions
- Published project descriptions
- Published events (marked with public audience)
- Published announcements (marked with public audience)
- Published gallery albums and media
- Published resources
- Association overview, mission, vision
- Leadership messages (President, General Secretary)

### 5.2 Filtering Strategy

**All public endpoints MUST enforce:**
```
WHERE isPublished = true 
  AND publishedAt <= NOW() 
  AND (isPublicVisible = true OR isPublicVisible IS NULL for non-contact fields)
  AND audience IN ('public', 'all') // for announcements/events
```

**Service layer must enforce visibility**, not just API layer:
```java
// In repository or service, not in controller
public List<Church> getPublicChurches() {
  return churchRepository.findAll((root, query, cb) -> cb.and(
    cb.isTrue(root.get("isPublished")),
    cb.lessThanOrEqualTo(root.get("publishedAt"), LocalDateTime.now())
  ));
}
```

---

## 6. Source Content Discrepancies & Editorial Review Items

### 6.1 High-Priority Items Requiring UBCA Verification

| Item | Issue | Action Required |
|------|-------|-----------------|
| Main-line church count | 35 entries listed, but Gumma and New Kekesing are duplicated; only 33 distinct names identifiable | Confirm: Are there really 35 unique main-line churches? Or is 33 the accurate count? |
| Branch church count | Source states "more than 120 branch churches" but only 54 names supplied | Confirm: Provide full list of 120+, or clarify that 54 is the current list |
| Registration date | "05.12.1973/74" format is ambiguous; year unclear | Confirm: Exact registration date and document number |
| Spelling variations | Multiple historical names with inconsistent spellings throughout source document | Provide: Approved spellings for all names (Glandening/Glandning, Buruding/Ashraygarh, Badpada/Badapada, etc.) |
| Paralakhemundi spelling | Spelled both "Paralakhemundi" and "Parlakhemundi" in source | Confirm: Official current spelling |
| Titla spelling | Spelled both "Titlagada" and "Titlagarh" in source | Confirm: Official current spelling |
| "35 main line and 120+ branch" claim | Source states this count, but current supplied data differs | Clarify: Is this historical statement or current count? Should it be displayed with a date/era? |
| Nine evangelists | Source claims UBCA "supports nine paid evangelists" | Confirm: Is this current as of when? Should date be displayed? |
| "More than 400 students" | Computer training projects report "more than 400 students successfully completing computer training" | Confirm: When was this metric current? Should date be displayed? |

### 6.2 Medium-Priority Items

| Item | Issue | Action Required |
|------|-------|---|
| Odia translations | No Odia translations provided in source; only English | Provide: Odia translations for all official content (or specify which content is English-only) |
| Church locations | Main-line and branch church names supplied; no addresses or parent relationships | Provide: Locations and parent-child relationships as available |
| Church contact details | No church-specific contact details provided | Clarify: Will Admin manually add contact details per church, or use centralized contact? |
| Project images | No project images provided | Provide: Images for Education Support and Computer Training projects (or confirm Admin will upload) |
| Project dates/metrics | Projects described as ongoing or completed with historical metrics | Confirm: Current status, start/end dates, and metric currency for each project |
| Ministry office-bearers | Ministry descriptions provided but no office-bearer names/contacts | Clarify: Should public ministry pages include office-bearer names? If yes, provide current office-bearers |
| Map for Contact page | Contact page design shows map of area | Confirm: Should map be included? If yes, provide verified GPS coordinates or map URL |
| CBM India link | Projects mention support from CBM India | Provide: CBM India website URL or link (if appropriate to display) |
| Social media links | Reference layout shows social icons (Facebook, YouTube, WhatsApp) | Provide: Official UBCA social media URLs for each platform |

---

## 7. Implementation Plan – Tasks Breakdown

### Stage 2: Content Model & API (Estimated 60–80 hours)

**Task 2.1: Create Entity Classes**
- [ ] `WebsiteSettings`
- [ ] `LeadershipMessage`
- [ ] `PublicPage`
- [ ] `Church` (extend if exists, create if not)
- [ ] `Ministry`
- [ ] `MissionInitiative`
- [ ] `Project`
- [ ] `PublicResource`
- [ ] `GalleryAlbum`
- [ ] `GalleryMedia`
- [ ] `ContactSubmission`

**Task 2.2: Create Flyway Migration V2**
- [ ] Generate schema DDL for all entities
- [ ] Add indexes on slug, isPublished, publishedAt, type
- [ ] Seed initial WebsiteSettings record (placeholder)
- [ ] Seed LeadershipMessage records for President/General Secretary

**Task 2.3: Create Repositories**
- [ ] `WebsiteSettingsRepository`
- [ ] `LeadershipMessageRepository`
- [ ] `PublicPageRepository`
- [ ] `ChurchRepository` (with public/published filters)
- [ ] `MinistryRepository`
- [ ] `MissionInitiativeRepository`
- [ ] `ProjectRepository`
- [ ] `PublicResourceRepository`
- [ ] `GalleryAlbumRepository`
- [ ] `GalleryMediaRepository`
- [ ] `ContactSubmissionRepository`

**Task 2.4: Create DTOs**
- [ ] `WebsiteSettingsDto`, `LeadershipMessageDto`, `PublicPageDto`, etc.
- [ ] Response wrappers (e.g., `HomePageResponse` with all components)

**Task 2.5: Create Public API Controllers & Services**
- [ ] `PublicApiController` with 18 endpoints listed in Section 3.1
- [ ] Service layer for fetching public, published content
- [ ] Bilingual support (`?lang=en` or `?lang=or`)
- [ ] Fallback to English if Odia not provided
- [ ] Pagination and search filtering

**Task 2.6: Create Admin API Controllers & Services**
- [ ] `AdminChurchController` (CRUD)
- [ ] `AdminMinistryController` (CRUD)
- [ ] `AdminProjectController` (CRUD)
- [ ] `AdminResourceController` (upload, CRUD)
- [ ] `AdminGalleryController` (CRUD)
- [ ] `AdminWebsiteSettingsController` (edit)
- [ ] `AdminMessageController` (edit President/General Secretary messages)
- [ ] `AdminContactSubmissionController` (view submissions)

**Task 2.7: Create Seed/Import Mechanism**
- [ ] `ContentImportService` – Idempotent import for official UBCA content
- [ ] Load from source document
- [ ] Seed Leadership Messages, Churches, Ministries, Projects, MissionInitiative
- [ ] Keep records in DRAFT status until Admin reviews
- [ ] Generate import report (inserted, updated, skipped, review-required)

**Task 2.8: Add Tests**
- [ ] Public endpoint tests (each API returns correct published content)
- [ ] Bilingual tests (English/Odia selection and fallback)
- [ ] Visibility tests (no draft/unpublished/private content leaks)
- [ ] Security tests (no user/finance/audit data exposed)
- [ ] Search/filter tests
- [ ] Contact form submission test
- [ ] Repository tests for filtering logic

---

### Stage 3: Admin Content Management (Estimated 40–60 hours)

**Task 3.1: Create Admin CRUD Forms**
- [ ] Church management (create, edit, delete, bulk import)
- [ ] Ministry management (edit descriptions, Odia translations)
- [ ] Project management (edit, add locations, update metrics)
- [ ] Resource manager (upload, categorize, publish)
- [ ] Gallery manager (create albums, upload media, reorder)
- [ ] Website settings form (edit contact, footer, identity)
- [ ] Leadership messages form (edit President/General Secretary messages)

**Task 3.2: Add Bilingual Editing**
- [ ] Bilingual form fields for all content entities
- [ ] Odia text input fields
- [ ] Translation progress tracking
- [ ] Fallback warnings (if Odia not provided, English will be shown)

**Task 3.3: Add Publish/Unpublish Workflow**
- [ ] Draft → Published state machine
- [ ] Scheduled publishing (optional, MVP may skip)
- [ ] Unpublish/archive capability
- [ ] Publish date/time picker

**Task 3.4: Add Preview & Audit Trail**
- [ ] Preview published content before saving
- [ ] Audit log: who edited what, when, what changed
- [ ] Revision history (optional, MVP may skip)

**Task 3.5: Create Admin UI Pages**
- [ ] Admin dashboard with quick links to CMS
- [ ] Church directory management page
- [ ] Ministry management page
- [ ] Project management page
- [ ] Resource management page
- [ ] Gallery management page
- [ ] Website settings page
- [ ] Contact submissions page

**Task 3.6: Add Admin API Tests**
- [ ] CRUD tests for each entity
- [ ] Authorization tests (only Admin can edit)
- [ ] Publish/unpublish tests
- [ ] Audit trail tests
- [ ] File upload tests

---

### Stage 4: Public UI Integration (Estimated 60–80 hours)

**Task 4.1: Create Public Layout Component**
- [ ] `PublicLayout` with header, navigation, footer
- [ ] Logo and association identity
- [ ] Contact strip (top)
- [ ] Navigation bar (11 items + search)
- [ ] Language switcher

**Task 4.2: Create Public Pages**
- [ ] Home page (messages, featured content, quick links, home panels)
- [ ] About page (history, vision, mission)
- [ ] Church directory page (search, filter, pagination)
- [ ] Church detail page
- [ ] Ministries page (tiles + details)
- [ ] Mission & Outreach page
- [ ] Projects page (tiles + details)
- [ ] Events page (upcoming/past)
- [ ] Resources page (categorized list)
- [ ] Gallery page (albums + lightbox)
- [ ] Contact page (form + offices)
- [ ] Search results page

**Task 4.3: Create Reusable Components**
- [ ] HeroCarousel (for home banner)
- [ ] QuickLinkTile (for home quick links)
- [ ] ChurchCard (for directory list/grid)
- [ ] MinistryCard, ProjectCard, EventCard, ResourceCard
- [ ] ContactForm (with validation, submission handling)
- [ ] SearchForm, SearchResults
- [ ] GalleryLightbox

**Task 4.4: Implement Bilingual Support**
- [ ] Language toggle on all public pages
- [ ] Dynamic content switching
- [ ] Fallback to English if Odia not available
- [ ] Language state persistence

**Task 4.5: Responsive Design**
- [ ] Mobile-first responsive layout
- [ ] Mobile menu for navigation
- [ ] Responsive images
- [ ] Touch-friendly interactions

**Task 4.6: Add Pagination & Search**
- [ ] Church directory pagination
- [ ] Resource list pagination
- [ ] Unified search (churches, events, ministries, news, resources)

**Task 4.7: Create UI Tests**
- [ ] Component rendering tests
- [ ] Bilingual tests
- [ ] Responsive layout tests
- [ ] Form validation tests
- [ ] API integration tests

---

### Stage 5: Verification & Final Report (Estimated 20–40 hours)

**Task 5.1: Run Test Suite**
- [ ] All backend tests pass
- [ ] All frontend tests pass
- [ ] No regressions in existing admin portal
- [ ] Code coverage targets met

**Task 5.2: Manual Verification**
- [ ] Public pages render correctly on desktop/tablet/mobile
- [ ] Bilingual content displays correctly (English and Odia)
- [ ] Public APIs return only published, public content
- [ ] Admin can CRUD all content
- [ ] Contact form works and submissions appear in Admin
- [ ] Search works across all content types

**Task 5.3: Security Audit**
- [ ] No private/internal data leaks in public APIs
- [ ] Authentication enforced on admin endpoints
- [ ] File downloads respect public visibility
- [ ] No hardcoded credentials or secrets

**Task 5.4: Performance Check**
- [ ] Public API response times acceptable
- [ ] Search performance acceptable
- [ ] Image loading optimized
- [ ] No N+1 queries

**Task 5.5: Documentation**
- [ ] Update API docs (Swagger/OpenAPI)
- [ ] Create content-import-guide
- [ ] Create content-editorial-review document
- [ ] Create public-api-contracts document
- [ ] Create deployment guide

**Task 5.6: Final Report**
- [ ] Files changed summary
- [ ] APIs added/changed summary
- [ ] Database migrations applied
- [ ] Test results and coverage
- [ ] Known gaps or future work
- [ ] Approval checklist for UBCA

---

## 8. Summary of Changes Required

### Backend (Java/Spring)
- **New classes:** 11 entity classes, 11 repositories, 11 service classes, 2 controllers (Public API, Admin API), 1 import service
- **Modified files:** `SecurityConfig.java` (add public API routes), `pom.xml` (dependencies if needed)
- **New migration:** `V2__public_website_schema.sql`
- **New tests:** 20+ test classes

### Frontend (React/TypeScript)
- **New layout components:** `PublicLayout`, header, footer, navigation
- **New pages:** 12+ pages (Home, About, Churches, Ministries, etc.)
- **New reusable components:** 10+ components (cards, carousel, search, etc.)
- **Router setup:** `BrowserRouter` with public and admin routes
- **Language support:** Bilingual switcher and content selection

### Documentation
- **New files:** 6 doc files (content inventory, API contracts, boundaries, editorial review, import guide, deployment)

---

## 9. Next Steps – Awaiting Approval

### For UBCA to Confirm:
1. ✅ Confirm Stage 1 audit findings are accurate and complete
2. ⚠️ **Resolve all 9 high-priority review items** (Section 6.1)
3. ⚠️ **Resolve all 9 medium-priority review items** (Section 6.2)
4. ✅ Approve implementation plan (Stages 2–5)
5. ✅ Approve data model and schema changes
6. ✅ Approve public/private boundaries (Section 5)

### Next Execution (Once Approved):
- **Stage 2:** Create entity classes, repositories, public/admin APIs, seed mechanism
- **Stage 3:** Admin CMS forms and content management UI
- **Stage 4:** Public website pages and components
- **Stage 5:** Final testing, verification, and reporting

---

## Appendix A: Editorial Review Items – Checklist

**To be completed by UBCA before Stage 2:**

- [ ] Main-line church count: Confirm 35 unique vs. 33 from supplied list
- [ ] Branch church count: Provide full list or confirm 54 is current
- [ ] Registration date: Clarify "05.12.1973/74" format
- [ ] Spelling corrections: Provide approved spellings for all variants
- [ ] Paralakhemundi spelling: Confirm official form
- [ ] Titla spelling: Confirm official form
- [ ] Historical counts claim: Clarify if "35 main/120+ branch" is current or historical
- [ ] Evangelist count: Confirm "nine paid evangelists" is current; if not, add date
- [ ] Project metrics: Confirm "more than 400 students" date and current status
- [ ] Odia translations: Provide or confirm English-only approach
- [ ] Church locations/relationships: Provide as available
- [ ] Project images: Provide or confirm Admin will upload
- [ ] Ministry office-bearers: Confirm if public display needed; provide if yes
- [ ] Map for contact page: Confirm needed; if yes, provide GPS coordinates
- [ ] CBM India link: Provide URL if appropriate
- [ ] Social media URLs: Provide for Facebook, YouTube, WhatsApp

---

**End of Stage 1 Audit – Ready for Review**

