-- Flyway Migration V2: Public Website Schema
-- Creates all tables for public content management

-- Website Settings
CREATE TABLE website_settings (
    id UUID PRIMARY KEY,
    tagline_english VARCHAR(500),
    tagline_odia VARCHAR(500),
    phone_number VARCHAR(20),
    email_address VARCHAR(100),
    register_office_address_english TEXT,
    register_office_address_odia TEXT,
    admin_office_address_english TEXT,
    admin_office_address_odia TEXT,
    copyright_text VARCHAR(200),
    logo_url VARCHAR(500),
    facebook_url VARCHAR(500),
    youtube_url VARCHAR(500),
    whatsapp_number VARCHAR(20),
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- Leadership Messages
CREATE TABLE leadership_message (
    id UUID PRIMARY KEY,
    message_type VARCHAR(50) NOT NULL,
    person_name VARCHAR(100) NOT NULL,
    designation VARCHAR(100),
    message_english TEXT NOT NULL,
    message_odia TEXT,
    scripture_reference VARCHAR(100),
    display_order INTEGER,
    is_published BOOLEAN NOT NULL DEFAULT FALSE,
    published_at TIMESTAMP,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- Public Pages (About, Vision, History)
CREATE TABLE public_page (
    id UUID PRIMARY KEY,
    slug VARCHAR(100) NOT NULL UNIQUE,
    title_english VARCHAR(150) NOT NULL,
    title_odia VARCHAR(150),
    content_english TEXT NOT NULL,
    content_odia TEXT,
    hero_image_url VARCHAR(500),
    is_published BOOLEAN NOT NULL,
    published_at TIMESTAMP,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);
CREATE INDEX idx_page_slug ON public_page(slug);
CREATE INDEX idx_page_published ON public_page(is_published);

-- Churches
CREATE TABLE church (
    id UUID PRIMARY KEY,
    name_english VARCHAR(150) NOT NULL,
    name_odia VARCHAR(150),
    church_type VARCHAR(50) NOT NULL,
    parent_church_id UUID,
    location VARCHAR(200),
    location_odia VARCHAR(200),
    description TEXT,
    description_odia TEXT,
    phone_number VARCHAR(20),
    email_address VARCHAR(100),
    is_public_visible BOOLEAN NOT NULL DEFAULT FALSE,
    image_url VARCHAR(500),
    is_published BOOLEAN NOT NULL DEFAULT FALSE,
    published_at TIMESTAMP,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    FOREIGN KEY (parent_church_id) REFERENCES church(id)
);
CREATE INDEX idx_church_type ON church(church_type);
CREATE INDEX idx_church_published ON church(is_published);

-- Ministries
CREATE TABLE ministry (
    id UUID PRIMARY KEY,
    slug VARCHAR(100) NOT NULL UNIQUE,
    title_english VARCHAR(150) NOT NULL,
    title_odia VARCHAR(150),
    description_english TEXT NOT NULL,
    description_odia TEXT,
    category VARCHAR(50),
    display_order INTEGER,
    image_url VARCHAR(500),
    is_published BOOLEAN NOT NULL DEFAULT FALSE,
    published_at TIMESTAMP,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);
CREATE INDEX idx_ministry_published ON ministry(is_published);

-- Mission Initiative
CREATE TABLE mission_initiative (
    id UUID PRIMARY KEY,
    title_english VARCHAR(150) NOT NULL,
    title_odia VARCHAR(150),
    description_english TEXT NOT NULL,
    description_odia TEXT,
    mission_fields TEXT,
    evangelist_count VARCHAR(100),
    is_published BOOLEAN NOT NULL DEFAULT FALSE,
    published_at TIMESTAMP,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- Projects
CREATE TABLE project (
    id UUID PRIMARY KEY,
    slug VARCHAR(100) NOT NULL UNIQUE,
    title_english VARCHAR(150) NOT NULL,
    title_odia VARCHAR(150),
    description_english TEXT NOT NULL,
    description_odia TEXT,
    supporting_partner VARCHAR(150),
    locations TEXT,
    image_url VARCHAR(500),
    metrics VARCHAR(500),
    metrics_date DATE,
    start_date DATE,
    end_date DATE,
    is_published BOOLEAN NOT NULL DEFAULT FALSE,
    published_at TIMESTAMP,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);
CREATE INDEX idx_project_published ON project(is_published);

-- Public Resources
CREATE TABLE public_resource (
    id UUID PRIMARY KEY,
    slug VARCHAR(100) NOT NULL UNIQUE,
    title_english VARCHAR(150) NOT NULL,
    title_odia VARCHAR(150),
    description_english TEXT,
    description_odia TEXT,
    category VARCHAR(50) NOT NULL,
    language VARCHAR(50) NOT NULL,
    file_url VARCHAR(500) NOT NULL,
    file_type VARCHAR(20),
    file_size_bytes BIGINT,
    publication_date DATE,
    is_published BOOLEAN NOT NULL DEFAULT FALSE,
    published_at TIMESTAMP,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);
CREATE INDEX idx_resource_published ON public_resource(is_published);

-- Gallery Albums
CREATE TABLE gallery_album (
    id UUID PRIMARY KEY,
    slug VARCHAR(100) NOT NULL UNIQUE,
    title_english VARCHAR(150) NOT NULL,
    title_odia VARCHAR(150),
    description_english TEXT,
    description_odia TEXT,
    cover_image_url VARCHAR(500),
    display_order INTEGER,
    is_published BOOLEAN NOT NULL DEFAULT FALSE,
    published_at TIMESTAMP,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);
CREATE INDEX idx_album_published ON gallery_album(is_published);

-- Gallery Media
CREATE TABLE gallery_media (
    id UUID PRIMARY KEY,
    album_id UUID NOT NULL,
    media_url VARCHAR(500) NOT NULL,
    media_type VARCHAR(50) NOT NULL,
    caption_english TEXT,
    caption_odia TEXT,
    alt_text VARCHAR(300),
    display_order INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    FOREIGN KEY (album_id) REFERENCES gallery_album(id) ON DELETE CASCADE
);

-- Contact Submissions
CREATE TABLE contact_submission (
    id UUID PRIMARY KEY,
    submitter_name VARCHAR(100) NOT NULL,
    submitter_email VARCHAR(100) NOT NULL,
    submitter_phone VARCHAR(20),
    subject VARCHAR(200) NOT NULL,
    message TEXT NOT NULL,
    submitted_at TIMESTAMP NOT NULL,
    is_read BOOLEAN NOT NULL DEFAULT FALSE,
    read_at TIMESTAMP,
    admin_notes TEXT,
    created_at TIMESTAMP NOT NULL
);
CREATE INDEX idx_contact_submitted ON contact_submission(submitted_at);

-- Initial Seed Data
INSERT INTO website_settings (id, tagline_english, tagline_odia, phone_number, email_address, copyright_text, created_at, updated_at)
VALUES (
    'a0000000-0000-0000-0000-000000000001',
    'Proclaiming Christ, Making Disciples, Strengthening Churches',
    'ଖ୍ରିଷ୍ଟଙ୍କ ଘୋଷଣା, ଶିଷ୍ୟ ତିରି, ଚର୍ଚ୍ଚକୁ ଶକ୍ତିଶାଳୀ କର',
    '+91 9704281507',
    'ubca1922@yahoo.co.in',
    '© 1922-2026 Utkal Baptist Churches Association. All rights reserved.',
    NOW(),
    NOW()
);

INSERT INTO leadership_message (id, message_type, person_name, designation, message_english, display_order, is_published, published_at, created_at, updated_at)
VALUES (
    'b0000000-0000-0000-0000-000000000001',
    'PRESIDENT',
    'Rev. Hazael Pani',
    'President, UBCA',
    'We are grateful to God for His faithfulness throughout our ministry. As we continue to serve, we invite you to join us in proclaiming the Gospel and strengthening our churches.',
    1,
    TRUE,
    NOW(),
    NOW(),
    NOW()
);

INSERT INTO leadership_message (id, message_type, person_name, designation, message_english, display_order, is_published, published_at, created_at, updated_at)
VALUES (
    'b0000000-0000-0000-0000-000000000002',
    'GENERAL_SECRETARY',
    'Rev. Lalit Kumar Bardhan',
    'General Secretary, UBCA',
    'The Gospel of Jesus Christ is the foundation of all we do. Through education, training, and compassionate service, we seek to transform lives and communities.',
    2,
    TRUE,
    NOW(),
    NOW(),
    NOW()
);

INSERT INTO public_page (id, slug, title_english, title_odia, content_english, is_published, published_at, created_at, updated_at)
VALUES (
    'c0000000-0000-0000-0000-000000000001',
    'about',
    'About UBCA',
    'UBCA ବିଷୟରେ',
    'The Utkal Baptist Churches Association (UBCA), also known as Utkal Baptist Mandali Sammilani, was founded in 1922. We are a fellowship of Baptist churches united in proclaiming Christ and strengthening local communities. With 35 main-line churches and more than 120 branch churches, we serve across Odisha with a commitment to evangelism, education, and compassionate service.',
    TRUE,
    NOW(),
    NOW(),
    NOW()
);

INSERT INTO public_page (id, slug, title_english, title_odia, content_english, is_published, published_at, created_at, updated_at)
VALUES (
    'c0000000-0000-0000-0000-000000000002',
    'vision',
    'Vision',
    'ଦୃଷ୍ଟିଭଙ୍ଗୀ',
    'To build a spiritually strong, united, and mission-oriented Baptist fellowship that transforms lives and communities through the love of Jesus Christ.',
    TRUE,
    NOW(),
    NOW(),
    NOW()
);

INSERT INTO public_page (id, slug, title_english, title_odia, content_english, is_published, published_at, created_at, updated_at)
VALUES (
    'c0000000-0000-0000-0000-000000000003',
    'mission',
    'Mission',
    'ମିଶନ',
    'To proclaim Christ, make disciples, strengthen local churches, equip leaders, and extend God''s Kingdom through evangelism, church planting, education, and compassionate service.',
    TRUE,
    NOW(),
    NOW(),
    NOW()
);

INSERT INTO mission_initiative (id, title_english, title_odia, description_english, mission_fields, evangelist_count, is_published, published_at, created_at, updated_at)
VALUES (
    'd0000000-0000-0000-0000-000000000001',
    'Go or Send - Gospel Mission of UBCA',
    '"ଯାଇବା ବା ପଠାଇବା" - UBCA ର ସୁସମାଚାର ମିଶନ',
    'The Gospel mission of UBCA extends to rural and urban communities across Odisha, with nine paid evangelists serving in key mission fields: Gosani, Gunupur, and Mohana.',
    'Gosani, Gunupur, Mohana',
    '9 paid evangelists (as of December 2026)',
    TRUE,
    NOW(),
    NOW(),
    NOW()
);

INSERT INTO ministry (id, slug, title_english, title_odia, description_english, category, display_order, is_published, published_at, created_at, updated_at)
VALUES (
    'e0000000-0000-0000-0000-000000000001',
    'youth-ministry',
    'Youth Ministry',
    'ଯୁବକ ମନ୍ତ୍ରଣାଳୟ',
    'The Youth Ministry (Khristiya Udjogo Samiti Sammilani) focuses on discipling young people, developing leaders, and equipping them to serve in their churches and communities.',
    'Ministry',
    1,
    TRUE,
    NOW(),
    NOW(),
    NOW()
);

INSERT INTO ministry (id, slug, title_english, title_odia, description_english, category, display_order, is_published, published_at, created_at, updated_at)
VALUES (
    'e0000000-0000-0000-0000-000000000002',
    'sunday-school',
    'Sunday School Ministry',
    'ରବିବାର ବିଦ୍ୟାଳୟ ମନ୍ତ୍ରଣାଳୟ',
    'The Sunday School Ministry (Sunday School Samiti Sammilani) provides Christian education and spiritual formation for children and families.',
    'Ministry',
    2,
    TRUE,
    NOW(),
    NOW(),
    NOW()
);

INSERT INTO ministry (id, slug, title_english, title_odia, description_english, category, display_order, is_published, published_at, created_at, updated_at)
VALUES (
    'e0000000-0000-0000-0000-000000000003',
    'women-ministry',
    'Women Ministry',
    'ମହିଳା ମନ୍ତ୍ରଣାଳୟ',
    'The Women Ministry (Mahila Samiti Sammilani), established on 12th October 1984, empowers women in spiritual growth, service, and leadership.',
    'Ministry',
    3,
    TRUE,
    NOW(),
    NOW(),
    NOW()
);

INSERT INTO ministry (id, slug, title_english, title_odia, description_english, category, display_order, is_published, published_at, created_at, updated_at)
VALUES (
    'e0000000-0000-0000-0000-000000000004',
    'prayer-meeting',
    'Prayer Meeting Committee',
    'ପ୍ରାର୍ଥନା ସଭା ସମିତି',
    'The Prayer Meeting Committee maintains the spiritual vitality of UBCA through regular intercessory prayer and corporate worship.',
    'Committee',
    4,
    TRUE,
    NOW(),
    NOW(),
    NOW()
);

INSERT INTO project (id, slug, title_english, title_odia, description_english, supporting_partner, metrics, metrics_date, is_published, published_at, created_at, updated_at)
VALUES (
    'f0000000-0000-0000-0000-000000000001',
    'education-support',
    'Education Support Project – UBCA',
    'ଶିକ୍ଷା ସହାୟତା ପ୍ରକଳ୍ପ – UBCA',
    'The Education Support Project aims to provide educational assistance and resources to underprivileged children in UBCA-affiliated communities, promoting literacy and school attendance.',
    'CBM India',
    NULL,
    NULL,
    TRUE,
    NOW(),
    NOW(),
    NOW()
);

INSERT INTO project (id, slug, title_english, title_odia, description_english, supporting_partner, locations, metrics, metrics_date, is_published, published_at, created_at, updated_at)
VALUES (
    'f0000000-0000-0000-0000-000000000002',
    'computer-training',
    'Computer Education and Skill Development Project – UBCA',
    'କମ୍ପ୍ୟୁଟର ଶିକ୍ଷା ଓ ଦକ୍ଷତା ବିକାଶ ପ୍ରକଳ୍ପ – UBCA',
    'The Computer Education and Skill Development Project equips youth with modern digital skills through training centers located in key UBCA communities, preparing them for employment opportunities.',
    'CBM India',
    'Paralakhemundi, Gumma, Nuagada, Badapada, Talada, Andarsing, Rayagada',
    'More than 400 students successfully completing computer training',
    CAST('2026-12-03' AS DATE),
    TRUE,
    NOW(),
    NOW(),
    NOW()
);
