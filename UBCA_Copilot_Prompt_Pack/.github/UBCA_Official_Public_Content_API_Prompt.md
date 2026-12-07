# UBCA Public Website – Official Content Integration & Public API Prompt

## How to use
Run this in GitHub Copilot Agent Mode inside the **existing UBCA repository**. This is an enhancement to the application already built. Do not recreate the project or replace working modules.

The official source content supplied by UBCA is the document **`website documents.docx`**. Before implementation, copy it into the repository at:

`docs/source-content/website-documents.docx`

If it is already present under another path, locate and use that file. Treat it as the source of truth for the content in this prompt. Do not silently rewrite, shorten, embellish, or invent official statements. Preserve the original English wording unless an editorial correction is explicitly approved.

---

# 1. Objective

Integrate the supplied UBCA website content into the existing public-facing website and expose it through secure, well-designed **public read APIs**. The public website must render its pages from API-backed content rather than hardcoded JSX/HTML constants.

The public content must be manageable by the existing Admin portal. Implement a simple content-management capability that supports draft, preview, publish, unpublish/archive, ordering, and English/Odia content fields. The POC has one end-to-end Admin; do not invent additional CMS roles.

The platform has two experiences:
1. Public UBCA website – anonymous visitors can read published public content.
2. Authenticated UBCA management portal – Admin and scoped committee/church users manage operational data.

Use the same backend and shared data where appropriate. Do not expose internal committee records, personal contact details, monthly collections/expenses, user information, or audit data through public APIs.

## Important scope exclusions
- Do not add family-member or relationship management.
- Do not add a general congregation/member registry.
- Do not expose internal committee or church management screens publicly.
- Do not expose church monthly collections or expenses publicly.
- Do not implement full accounting.
- Do not invent events, annual reports, publications, gallery photos/videos, news items, projects, office-bearer lists, or church details not supplied.
- Do not create fake public content to make pages look populated. Use an explicit “Content coming soon” state where the source has only a section heading and no records.

---

# 2. Required public website sections and content

Create public routes and API-backed pages for the sections below.

## 2.1 Home

The home page should include:

### Welcome / President's Message
**Heading:** A Message from the President  
**Name:** Rev. Hazael Pani  
**Designation:** President, Utkal Baptist Churches Association (UBCA)

Render the complete approved message from the source document:

> Greetings in the precious name of our Lord and Saviour Jesus Christ!
>
> It is my great joy and privilege to welcome you to the official website of the Utkal Baptist Churches Association (UBCA).
>
> Our Conference is a fellowship of churches united by a common faith in Jesus Christ, a shared commitment to the Gospel, and a vision to transform lives through Christian love, service, and mission. Throughout our journey, God has remained faithful, guiding our forefathers, strengthening our churches, and inspiring generations of pastors, leaders, and believers to carry forward His mission.
>
> As we move forward, our commitment remains to strengthen local churches, nurture spiritual growth, develop dedicated Christian leadership, empower youth and women, support children and families, and extend the Gospel to unreached communities through our missionary initiatives.
>
> This website is an important platform to share our history, ministries, activities, achievements, and vision for the future. It will also help strengthen communication and fellowship among our affiliated churches, partners, well-wishers, and the wider Christian community.
>
> I sincerely invite you to explore our website, learn about our ministries, and join us in our mission of proclaiming Christ, building churches, and transforming lives.
>
> May the Lord continue to guide and bless our Conference, its churches, leaders, and every member as we serve together for His Kingdom.
>
> “Thus far the LORD has helped us.” — 1 Samuel 7:12
>
> With prayers and blessings,
>
> Rev. Hazael Pani  
> President  
> Utkal Baptist Churches Association (UBCA)

### General Secretary's Message
**Heading:** A Message from the General Secretary  
**Name:** Rev. Lalit Kumar Bardhan  
**Designation:** General Secretary, Utkal Baptist Churches Association (UBCA)

Render the complete approved message from the source document:

> Warm greetings in the wonderful name of our Lord Jesus Christ!
>
> On behalf of the Utkal Baptist Churches Association (UBCA), I warmly welcome you to our official website.
>
> The Utkal Baptist Churches Association is committed to strengthening Christian fellowship, promoting the spiritual growth of believers, supporting local congregations, and advancing the mission of the Gospel throughout Odisha. Our journey is a testimony to God's unfailing grace and the dedication, sacrifices, and prayers of generations of missionaries, pastors, church leaders, and faithful believers.
>
> As the General Secretary, I believe that effective ministry requires unity, transparency, responsible leadership, active participation, and a shared commitment to God's calling. We continually strive to strengthen our organizational structure, encourage our affiliated churches, develop emerging leaders, and coordinate various ministries and mission programmes for the spiritual and social development of our communities.
>
> Through this website, we aim to provide updated information about our churches, organizational activities, upcoming events, missionary initiatives, educational support programmes, reports, and other important developments. We hope this digital platform will bring our churches closer together and create meaningful connections with our partners, supporters, and well-wishers.
>
> I encourage you to explore our website, stay connected with our ministries, and become part of our continuing journey of faith and service.
>
> Together, let us remain committed to proclaiming the Gospel, building strong churches, serving our communities, and preparing the next generation to carry forward the mission of Christ.
>
> May God bless you and make us fruitful in His service.
>
> “Not by might nor by power, but by My Spirit,” says the LORD Almighty. — Zechariah 4:6
>
> With gratitude and prayers,
>
> Rev. Lalit Kumar Bardhan  
> General Secretary  
> Utkal Baptist Churches Association (UBCA)

### Mission statement
> The mission of the Utkal Baptist Churches Association (UBCA) is to proclaim the Gospel of Jesus Christ, make disciples of all nations, strengthen and nurture local churches, and extend God's Kingdom through evangelism, missionary outreach, and church planting. We are committed to equipping pastors and Christian leaders, empowering youth and women, promoting Christian education, supporting children and vulnerable communities, and fostering unity and fellowship among affiliated churches. Through prayer, faithful stewardship, compassionate service, and active participation in God's mission, we strive to transform lives, strengthen communities, and prepare future generations to serve Christ faithfully.

Home page also displays:
- Association name and approved logo.
- Vision statement.
- A short About UBCA summary.
- A small selection of published churches.
- A small selection of published ministries.
- Upcoming published public events (from the shared Events module, only if events exist).
- Latest published public news (only if news records exist).
- Quick links to About, Churches, Ministries, Mission & Outreach, Projects, Events, Resources, Gallery, and Contact.

Do not make up news or event entries.

## 2.2 About UBCA

### History quotation
> “Tell your children about it, let your children tell their children, and their children the next generation.” — Joel 1:3

### Association overview and history
Use the following source content. Preserve wording and facts; make it editable in Admin:

> The Utkal Baptist Churches Association (UBCA), also known as Utkal Baptist Mandali Sammilani, is a Christian Baptist association registered under the Odisha society registration Act 1860 (Regd. No-7404/403, Dated on. 05.12.1973/74) established in 1922 to unite, strengthen, and support Baptist churches in Gajapati of Odisha. Rooted in the Gospel of Jesus Christ, UBCA is committed to proclaiming the Good News, nurturing believers, developing Christian leadership, and extending God’s Kingdom through evangelism, mission, and compassionate service.
>
> First, Dr. J. A. Glandening set foot in Paralakhemundi and started the work of preaching the gospel of Jesus Christ with the help of “Papaya” and “Gumana”. Believing in the said gospel, on 17.03.1907, the residents of Buruding (Ashraygarh), Late Vishwanath Edl, Late Madhav Pani, Late Jagannath Limma, Late Bhutudu Bebarta were baptized by Glandening Saheb at Paralakhemundi. Later, Swargatah Sridhar Pal, Swargatah Arama Parichha and many others from Buruding and Gumma villages were baptized by Glandening Saheb, believing in the gospel of the Lord Jesus. In this way, gradually, by believing in the gospel, the number of believers began to increase. Despite many persecutions and obstacles, due to the unwavering efforts of Rev. Dr. J.A. Glandening Saheb, the first Mandali (Church) was established in Buruding (Ashraygarh) village in our Malanchal (rural area) on 7th March 1910. As the number of Christians increased over time, the Badpada Mandali (Church) was established in 1913 and the Serango Mandali (Church) in 1918. These three Mandali (Churches) and some Sakha Mandali (Branch Churches) formed the first Oriya Association in Serango on 19.02.1922 and named it “Parlakhemundi Malo Christian Mandali Sammilani” and the first conference was held in that congregation. In the subsequent times, it was changed periodically and now it is called “Utkal Baptist Congregation Conference” and our conference is being conducted. Gradually, due to the increase in the number of Christian villages and the number of congregations, new congregations were established and by 1968, 11 congregations and 47 branch congregations were formed. So far UBCA have 35 main line churches and more than 120 branch churches in Gajapati, Konark and Titlagada of Odisha.

### Vision
> To build a spiritually strong, united, and mission-oriented Baptist fellowship that transforms lives and communities through the love of Jesus Christ.

### Mission
> To proclaim Christ, make disciples, strengthen local churches, equip leaders, and extend God’s Kingdom through evangelism, church planting, education, and compassionate service.

Important: the source uses varying spellings and date formats. Do not silently correct historical names, registration details, dates, or locations. Keep original source text and create an editorial-review list for Admin/UBCA to confirm corrections before changing published copy.

## 2.3 Our Churches

Create a searchable, filterable public directory with two groupings:
- Main Line Churches
- Branch Churches

### Main Line Churches – names supplied in source

1. Ashrayagada Baptist Church
2. Badapada Baptist Church
3. Serango Baptist Church
4. Rayagada Baptist Church
5. Chelligada Baptist Church
6. Narayanpur Baptist Church
7. R. Udayagiri Baptist Church
8. Gumma Baptist Church
9. Nuagada Baptist Church
10. New Kekesing Baptist Church
11. Bhramarapur Baptist Church
12. Puttasing Baptist Church
13. Tabarda Baptist Church
14. Marlaba Baptist Church
15. Ajayagada Baptist Church
16. Parida Baptist Church
17. Namanagada Baptist Church
18. Tarangada Baptist Church
19. Andarsingh Baptist Church
20. Kududa Baptist Church
21. Ranalai Baptist Church
22. Paralakhemundi Baptist Church
23. Gaiba Baptist Church
24. Jhalarsingh Baptist Church
25. Kekesing Baptist Church
26. Kumulasing Baptist Church
27. K.C.Pur Baptist Church
28. Jeerango Baptist Church
29. Antarba Baptist Church
30. Konark Baptist Church
31. Ramagiri Baptist Church
32. Parisal Baptist Church
33. Khola Baptist Church
34. Titlagarh Baptist Church
35. Badapur Baptist Church

### Branch Church names supplied in source

Preserve these names as supplied. Do not invent parent-church assignments, addresses, GPS coordinates, phone numbers, pastors, or detailed profiles.

- Lenge
- Gajapati Nagar
- Sardhapur
- Goda
- Talmunda
- Tikamal
- Bhogpur
- Dihudisahi
- Durjyanagar
- Ratan Talsing
- Chelagada
- Burujango
- K. Nuasahi
- Podagumma
- Rajpur
- Keredango
- Christapur
- Arkyuvelly
- Dambaguda
- Chandiput
- Tandiguda
- Mukundipur
- Jholasahi
- Sarada
- Jodipathara
- P. Sailang
- Bada Deula
- Benedik Nagar
- Lanjipadar
- Kharasanda
- Gandahati
- Raipur
- Kirimba
- Sarada Shanti Nagar
- Bisiring
- Khamari Sahi
- Ashirbadnagar
- Ambajhari
- Shanti Nagar
- Debodola
- Talada
- Golagaon
- Sogada
- Boldagumma
- Bomika
- Jhumpapur
- Bahadapada
- Gunupur Shantinagar
- Ghorani
- Kujasing
- Sargiasing
- Gunupur
- Dambo Guda Shantinagar

### Church directory behavior
- Display main-line and branch church tabs/filters.
- Search by church name.
- Allow Admin to edit spelling, classification, parent church, location, description, contact, images, and public visibility after verification.
- Public detail pages should show only fields explicitly marked public.
- Parent-child church relationships must be editable; do not infer them from the order in the source list.
- Provide pagination or progressive loading if needed.
- Include a note that the listed church information is being maintained/verified if Admin has not yet confirmed all records.

### Data-quality warning requiring human review
The source's tabular main-line list contains duplicate rows for **Gumma Baptist Church** and **New Kekesing Baptist Church**, while the list is numbered through 35. The prompt's normalized list above includes each name once, resulting in 33 distinct names. Do not fabricate two missing churches or claim that all 35 names have been verified. Record this discrepancy for Admin/UBCA confirmation before publishing a “35 main-line churches” count as a verified directory count.

The source states “more than 120 branch churches” but the supplied branch-name list is shorter than that stated total. Do not infer missing branch names. Treat the count as a historical/source statement pending confirmation, not a live count derived from the entered directory.

## 2.4 Ministries & Committees

Create a public landing page and detail page for each supplied ministry/committee. Preserve full descriptions below.

### Khristiya Udjogo Samiti Sammilani (Youth Ministry)

> The Khristiya Udjogo Samiti Sammilani (Youth Ministry) of the Utkal Baptist Churches Association (UBCA) is committed to nurturing spiritually mature, morally responsible, and socially responsible young people who are dedicated to serving God, the Church, and society. Its primary objective is to strengthen the faith, leadership abilities, and Christian values of young people through various spiritual and educational programmes.
>
> Every year, the Youth Association organizes Youth Seminars, Bible Study Programmes, Annual Youth Conferences, Leadership Development Programmes, Prayer Meetings, and Fellowship Gatherings to encourage young people to grow in their relationship with Jesus Christ and deepen their understanding of the Word of God. These programmes provide opportunities for young people to discover their spiritual gifts, develop leadership skills, share their experiences, and participate actively in church and community development.
>
> The Association also encourages unity, fellowship, discipline, and active participation among youth from all affiliated churches of UBCA. Through these regular activities, it seeks to inspire a generation of committed Christian leaders who will carry forward the mission of the Church, proclaim the Gospel, and become positive contributors to society.

### Sunday School Samiti Sammilani (Sunday School Ministry)

> The Sunday School Association of the Utkal Baptist Churches Association (UBCA) is committed to nurturing children and young minds in the knowledge, love, and teachings of Jesus Christ. It plays an important role in laying a strong spiritual foundation for the next generation by teaching biblical values, Christian principles, and the importance of living a Christ-centred life.
>
> The association brings together Sunday School teachers, children, and church leaders from UBCA-affiliated churches to promote effective Christian education and spiritual development. It encourages regular Sunday School programmes, Bible teaching, scripture memorization, prayer, singing, Bible quizzes, competitions, vacation Bible schools, and children's fellowship activities.
>
> A major focus of the association is to equip and train Sunday School teachers with effective teaching methods, biblical knowledge, and child-centred approaches so that they can guide children according to God's Word. It also seeks to provide suitable teaching materials, organize teachers' training programmes, and strengthen Sunday School ministries across all affiliated churches.
>
> Through its activities, the association aims to develop children who are spiritually strong, morally upright, compassionate, disciplined, and committed to following Jesus Christ. It believes that investing in children's Christian education today is essential for building a faithful and responsible Church tomorrow.

### Mahila Samiti Sammilani (Women Ministry)

> The Mahila Samiti Sammilani of the Utkal Baptist Churches Association (UBCA), established on 12th October 1984, is a Christian fellowship dedicated to empowering, equipping, and uniting women from all UBCA-affiliated churches for spiritual growth, Christian service, and mission-oriented ministry. Rooted in biblical teachings and guided by the love of Christ, the association provides a platform for women to grow in faith, develop their God-given gifts, and actively participate in the ministry and mission of the Church.

### Prayer Meeting Committee

> The Prayer Meeting Committee of the Utkal Baptist Churches Association (UBCA) plays an important role in strengthening the spiritual life and prayer fellowship of the Church. The committee organizes prayer meetings across different affiliated churches and branch congregations, encouraging believers to come together in unity, worship, intercede, and seek God's guidance and blessings. It also supports and encourages individual believers to organize prayer meetings in their homes and communities, creating opportunities for personal spiritual growth and collective intercession.
>
> Through regular prayer gatherings, fasting prayers, and special intercessory programmes, the committee seeks to promote a strong culture of prayer, deepen faith, strengthen Christian fellowship, and encourage spiritual revival throughout the UBCA family. Its ultimate purpose is to unite believers in prayer and build a spiritually strengthened Church committed to God's mission.

Important:
- The source provides descriptions for Youth, Sunday School, Mahila, and Prayer Meeting Committee.
- The earlier management POC includes Mandali Samilani, Youth, Sundayschool, and Mahila Samilani office-bearer structures. The source document does not provide a Mandali ministry narrative. Do not invent one.
- Do not publicly expose the names/contact details of current office bearers unless the Admin explicitly marks those profile fields as public and publishes them.
- The public ministry descriptions and internal committee/office-bearer records must be separate data concerns.

## 2.5 Mission & Outreach

### “Go or Send” Gospel Mission of UBCA

> The “Go or Send” Gospel Mission of the Utkal Baptist Churches Association (UBCA) is a dedicated mission initiative committed to sharing the Gospel of Jesus Christ among unreached people groups and communities. Through this ministry, UBCA supports nine paid evangelists who actively serve in different mission fields, particularly in Gosani, Gunupur, and Mohana, reaching diverse communities with the message of God's love and salvation.
>
> Through personal evangelism, house-to-house visits, prayer gatherings, Bible studies, and discipleship programmes, the evangelists are bringing many people to faith in Christ. As a result, several new believers have been added to the Christian fellowship, and new house churches have been established to nurture and strengthen their faith.
>
> The mission follows the principle of “Go or Send”—encouraging believers either to go and share the Gospel or to support those who are called to go. Its vision is to reach unreached communities, establish new fellowships, develop local Christian leaders, and expand God's Kingdom through faithful Gospel ministry.

Display the title, full description, and mission-field names as supplied. Do not expose evangelist identities or personal information; none are supplied. Do not add donation/payment functionality unless separately approved.

## 2.6 Projects

Create project cards and detail pages for the following two projects.

### Education Support Project – UBCA (Supported by CBM India)

> The Education Support Project of the Utkal Baptist Churches Association (UBCA), implemented with the support of CBM India, aims to improve the educational opportunities and academic performance of underprivileged students from different affiliated churches and branch congregations of UBCA.
>
> The project was initiated in response to the educational challenges faced by children from economically disadvantaged families. Due to financial difficulties, many parents are unable to afford quality private tuition for their children. Consequently, students often struggle to perform well in their Class 10 Board Examinations, resulting in poor academic outcomes, school dropouts, and limited opportunities to secure admission into reputed higher educational institutions.
>
> Through this project, UBCA provides quality supplementary tuition and academic guidance to students of Classes IX and X, helping them strengthen their subject knowledge, improve examination performance, and build confidence in their studies.
>
> The project has brought encouraging results. Many students have achieved improved academic performance and good marks in their board examinations. The dropout rate has decreased, and several students have successfully secured admission to good colleges for higher education.

### Computer Education and Skill Development Project – UBCA (Supported by CBM India)

> The Computer Education and Skill Development Project of the Utkal Baptist Churches Association (UBCA), with the support of CBM India, aims to empower college students and young people by providing practical computer education and professional skills to improve their employment opportunities and career prospects.
>
> The project was initiated to address the growing need for computer literacy and professional qualifications among rural and economically disadvantaged youth. Many students complete their general education but lack the necessary computer skills and qualifications to compete for government jobs, private-sector employment, and opportunities in various companies.
>
> Through this initiative, UBCA operates computer training centres in Paralakhemundi, Gumma, Nuagada, Badapada, Talada, Andarsing, and Rayagada, offering computer education, including the Post Graduate Diploma in Computer Applications (PGDCA). The centres provide students with essential computer knowledge, practical training, and technical skills required in today's digital employment environment.
>
> The project has achieved remarkable progress, with more than 400 students successfully completing their computer training. Many former students are now employed in government offices, private organizations, and companies. Some have also established Common Service Centres (CSCs) in different areas, providing digital services to local communities and creating self-employment opportunities.
>
> This initiative has significantly contributed to youth empowerment, digital literacy, employability, and economic self-reliance. It reflects UBCA's commitment to equipping rural youth with relevant skills and helping them build sustainable livelihoods and brighter futures.

Project pages should support:
- title and full description
- implementing organization/supporting partner
- project locations where supplied
- approved project images (not supplied in this document)
- optional status, dates, and updates only when Admin provides verified values

Do not imply that CBM India endorses any additional statement beyond the supplied wording.

## 2.7 Events

The source says:
> Conferences, conventions and training programmes.

No event records, dates, venues, or descriptions are included in the document.

Implement the public Events page and API using the existing shared Events module. Display only events explicitly marked public and published. If no events exist, show a clean “No upcoming events have been published yet” state. Do not seed fake events.

## 2.8 Resources

The source identifies:
> Annual reports, publications and documents.

No actual files or report metadata are supplied in the document.

Implement a public Resources page and API supporting:
- title
- description
- category/type
- publication date
- language
- file metadata and secure download URL
- public/published status

Do not create dummy reports or downloadable documents. Show an empty state until Admin uploads and publishes resources.

## 2.9 Gallery

The source identifies:
> Photos and videos.

No gallery images or videos are supplied as content in the document. Implement album and media management plus public listing/detail APIs. Use only approved media uploaded by Admin. Do not use random stock images as if they depict UBCA people, churches, or events.

## 2.10 Contact Us

Create two separate contact cards.

### Register Office
Mission Bungalow, Talada, Post- Chheligada, Via- R. Udayagiri, Dist. Gajapati, Odisha-761016, India  
Email: ubca1922@yahoo.co.in  
Contact: +91 9704281507, +91 9078529750

### Administrative Office
UBCA’s New Administrative Office, Near Old District Court, Paralakhemundi, Dist. Gajapati, Odisha-761200, India  
Email: ubca1922@yahoo.co.in  
Contact: +91 9704281507, +91 9078529750

Make phone and email actionable (`tel:` and `mailto:`). Do not add map coordinates or map pins unless verified. These contact details must be editable by Admin.

---

# 3. Public API requirements

Inspect the current backend conventions first. Reuse the existing API framework, naming style, DTO conventions, validation, error format, pagination, and versioning. Do not create a second API architecture.

If there is already an API version convention, follow it. Otherwise propose a consistent versioned public route prefix such as `/api/v1/public`.

Implement public read-only endpoints along these lines (adapt route naming to existing conventions):

| Endpoint | Purpose |
|---|---|
| `GET /api/v1/public/home` | Home page composition: messages, vision/mission, featured churches/ministries, upcoming public events, latest public news |
| `GET /api/v1/public/association` | UBCA identity, overview, registration details, vision and mission |
| `GET /api/v1/public/messages` | Published President and General Secretary messages |
| `GET /api/v1/public/churches` | Searchable/paginated public church directory |
| `GET /api/v1/public/churches/{slug}` | Public church detail |
| `GET /api/v1/public/ministries` | Published ministry/committee summaries |
| `GET /api/v1/public/ministries/{slug}` | Ministry detail and full description |
| `GET /api/v1/public/mission-outreach` | Published mission and outreach content |
| `GET /api/v1/public/projects` | Published project list |
| `GET /api/v1/public/projects/{slug}` | Project detail |
| `GET /api/v1/public/events` | Published public events, filterable by upcoming/past |
| `GET /api/v1/public/resources` | Published public resource metadata |
| `GET /api/v1/public/gallery/albums` | Published gallery albums |
| `GET /api/v1/public/gallery/albums/{slug}` | Album and published media |
| `GET /api/v1/public/contact` | Register office and administrative office details |
| `GET /api/v1/public/search?q=` | Search only public, published content |

The exact endpoints may be adjusted to match the existing API style, but the capabilities must be covered.

### API response standards
- Return DTOs, never expose database entities directly.
- Use stable IDs and URL-friendly slugs.
- Include `title`, `slug`, `summary`, `content`, `language`, `publishedAt`, `updatedAt` where relevant.
- For bilingual support, return explicit English and Odia content or accept a language parameter consistently, e.g. `?lang=en` and `?lang=or`.
- If Odia content has not yet been supplied/approved, return the English content and indicate that Odia translation is unavailable; do not machine-translate official religious/historical copy and publish it automatically.
- Support pagination and deterministic sorting for directory/list endpoints.
- Validate and constrain search query length and parameters.
- Return consistent 400/404/500 responses using existing project conventions.
- Add caching/ETag or cache headers for public read endpoints if compatible with the existing architecture.
- Avoid leaking internal IDs or sensitive fields unnecessarily.
- Public APIs must return only active, explicitly public, published records.
- A missing or unpublished record must not be exposed merely because its ID or slug is guessed.

### Public/private separation – mandatory
The following must never be included in public responses:
- user accounts, passwords, tokens, authentication metadata
- internal committee permissions and access scopes
- private personal phone numbers or email addresses
- non-public office-bearer profiles
- church monthly collections and expenses
- internal finance reports or attachments
- internal announcements/notifications
- audit logs
- draft/unpublished content
- private event details
- non-public documents/media

Enforce visibility on the server/service/repository layer, not only in the frontend. Add automated tests that attempt to access private or unpublished content through public endpoints.

---

# 4. Content data model / CMS requirements

Use the existing database and architecture. Extend only where needed.

Model the public content in a maintainable way. Suggested concepts (adapt to existing entities and avoid duplicate models):
- `WebsiteSettings` – association name, logo, tagline, contact strip, social links, footer details.
- `PublicPage` – page key, title, slug, language, body/content blocks, status, SEO metadata.
- `LeadershipMessage` – role/type (President / General Secretary), person name, designation, message, scripture reference, display order, publication status.
- `Church` – name, church type (main-line / branch), optional parent church, location and public profile fields, status.
- `Ministry` – official name, display name, category, description, status.
- `MissionInitiative` – title, description, mission locations, status.
- `Project` – title, description, partner, locations, optional verified metrics, status.
- `PublicEvent` – preferably reuse existing Events entity with explicit public visibility.
- `PublicResource` – title, description, category, language, file reference, status.
- `GalleryAlbum` and `GalleryMedia` – album, media metadata, caption, alt text, status.
- `ContentPublication` fields or equivalent – `DRAFT`, `PUBLISHED`, `ARCHIVED`, `publishedAt`, `publishedBy`, `updatedAt`.
- `PublicVisibility` or equivalent explicit public/private flag.

Do not blindly create all these tables if the project already has equivalent models. First map and reuse current entities.

### Admin CMS functions
Admin should be able to:
- edit association profile, logo, tagline, contact details, social links and footer
- edit President and General Secretary messages
- edit About/history/vision/mission content
- create/edit/reorder main-line and branch church records
- create/edit ministry and committee descriptions
- create/edit mission and outreach content
- create/edit project content
- publish/unpublish events using the shared Events module
- upload/manage reports and resources
- create/manage gallery albums and photos/videos
- preview content before publishing
- publish, unpublish, archive, and restore where appropriate
- maintain English and Odia versions separately
- see audit history for content changes

Only the single Admin should have full CMS control in the current POC unless an existing approved permission explicitly grants a narrower capability to another role.

---

# 5. English and Odia localization

The UBCA platform is expected to support English and Odia from the beginning.

- Use the existing localization approach if present.
- Store language-specific content separately or in a well-defined localized content structure.
- Add a visible language switcher on public pages.
- Ensure Odia-capable fonts and Unicode rendering.
- Use language-aware search where supported.
- Do not publish unreviewed machine translations.
- If Odia content is not yet provided, show English content with a graceful fallback and retain the ability to add the reviewed Odia version later.
- Keep official names and designations unchanged unless UBCA approves translations/transliterations.

---

# 6. UI expectations

Follow the previously supplied UBCA public website screenshot:
- navy-blue and white institutional identity with restrained gold/yellow accents
- association masthead and logo
- responsive main navigation
- home hero/banner
- welcome/messages section
- About and vision panels
- quick links
- church and ministry highlights
- upcoming events and latest news (only when published data exists)
- footer with both offices, contact details, and social links

Use a clean, readable editorial layout for long history and ministry content. Avoid putting very long text into tiny cards; use summaries on the home page and full detail pages for the complete copy.

The home page should not attempt to show every paragraph. It should show a short excerpt and “Read more” link for the complete President message, General Secretary message, history, ministries, and projects.

---

# 7. Data import and seed strategy

Create an idempotent seed/import mechanism for the supplied official content:
- Re-running the seed must update/match the same records rather than create duplicates.
- Use stable slugs/keys.
- Preserve the source wording.
- Seed only the supplied content in this prompt/source document.
- Do not seed events, resources, gallery media, or news records because no actual records are provided.
- Do not create fake photos, office-bearers, locations, church parent relationships, or contact details.
- Keep records in draft/review status initially if the Admin must approve the text or verify discrepancies before public release.
- Make the publication step explicit.
- Provide a clear import report showing inserted, updated, skipped, and review-required records.

### Data validation and editorial review queue
Create a report/document for these items requiring UBCA confirmation:
1. Main-line church list has duplicate entries for Gumma Baptist Church and New Kekesing Baptist Church; only 33 distinct names are identifiable from the supplied list of 35 numbered entries.
2. The source states more than 120 branch churches, but the supplied list contains fewer names. Do not infer the missing names.
3. Registration date is written as `05.12.1973/74`; confirm exact date/year and registration wording.
4. Historical name spellings vary: Glandening/Glandning; Buruding/Ashraygarh; Badpada/Badapada; Paralakhemundi/Parlakhemundi; Titlagada/Titlagarh and others. Preserve source copy until approved corrections are supplied.
5. Verify the spelling and current official form of all church and branch names before treating the directory as definitive.
6. Confirm whether the historical count “35 main line churches and more than 120 branch churches” is still current.
7. Confirm the current validity of office addresses, phone numbers, and email address before publication.
8. Confirm whether the “nine paid evangelists” and “more than 400 students” figures are current or should be displayed as historical/project-reported figures with a date.

---

# 8. Testing requirements

Add/update automated tests for:
- each public endpoint returns the correct published content
- English/Odia language selection and fallback
- no draft/unpublished/archived content is returned publicly
- no private church, committee, personal, finance, user, or audit fields are returned
- public church directory search, filtering, and pagination
- public events only include public published events
- resource downloads enforce public visibility
- gallery returns only approved published media
- search cannot return internal records
- content seed is idempotent
- existing authenticated portal and role permissions remain unchanged

Run the full existing test suite and report regressions.

---

# 9. Documentation

Create/update:
- `docs/public-content-inventory.md` – all supplied pages, sections, records and their source.
- `docs/public-api-contracts.md` – endpoints, query parameters, DTOs, sample responses, error behavior.
- `docs/public-content-model.md` – content entities, localization and publication lifecycle.
- `docs/content-editorial-review.md` – discrepancies and questions requiring UBCA confirmation.
- `docs/public-private-data-boundaries.md` – explicit public/private field and endpoint rules.
- `docs/content-import-guide.md` – seed/import process and re-run behavior.

Update API/OpenAPI documentation using the project's existing conventions.

---

# 10. Execution instructions – do this in stages

## Stage 1: Audit only
Do not change code yet. Inspect the existing project and source document. Produce:
1. content inventory mapped to public website pages
2. current API/entity mapping
3. list of missing APIs and CMS features
4. data model changes required (if any)
5. public/private data boundary analysis
6. source-content discrepancies and editorial review questions
7. implementation plan split into small reviewable tasks

Wait for review before coding.

## Stage 2: Content model and API
After approval, implement only the required content models, idempotent seed/import, DTOs, public APIs, and tests. Reuse existing entities and modules wherever possible.

## Stage 3: Admin content management
Implement Admin editing, preview, publish/unpublish, ordering, bilingual content, and audit trail for the supplied content.

## Stage 4: Public UI integration
Connect the public website pages to the APIs. Ensure the supplied content appears on the correct pages and the home page uses summaries with links to full content.

## Stage 5: Verification
Run tests, inspect API responses, verify public/private boundaries, verify mobile and desktop layouts, and produce a final implementation report.

At the end of each stage, report:
- files changed
- APIs added/changed
- database migrations/seeds
- tests executed and results
- known gaps
- questions requiring UBCA approval

**Start with Stage 1 only. Do not modify application code until the audit and implementation plan are reviewed.**
