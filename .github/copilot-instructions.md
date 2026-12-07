# UBCA Public Website – Workspace Instructions

## Overview

UBCA Management System contains a **public-facing website** built with:
- **Backend**: Java 21 + Spring Boot 3.5.7 (Content Management APIs at `/api/v1/public/**`)
- **Frontend**: React 18 + TypeScript 5.5 + Vite 5.4 (10 website pages)
- **Database**: H2 file-based with Flyway migrations
- **Deployment**: Docker Compose for local development

## Architecture

**Frontend (port 5173)**:
- 10 website pages: Home, About, Churches, Ministries, Projects, Mission, Events, Resources, Gallery, Contact
- Single content source: `src/data/ubcaContent.ts` (652 lines)
- Navigation via App.tsx state management
- Responsive layouts: 4 cols (desktop) → 2 cols (tablet) → 1 col (mobile)

**Backend (port 8080)**:
- Public APIs: `/api/v1/public/**` for website data
- Admin APIs: `/api/v1/admin/**` for content management (requires HttpBasic auth: admin:admin)
- Database: H2 at `~/.ubca/ubca` with schema migrations

## Development Rules

- **Frontend data**: Prioritize `src/data/ubcaContent.ts` as single source of truth
- **Backend changes**: Backend content APIs support frontend; keep authorization in Java service layer
- **Localization**: English and Odia text – no machine translation for official names or religious terminology
- **Configuration**: Use environment variables for secrets; `.env.example` placeholder-only
- **Dependencies**: Add only public website–related packages
- **Testing**: Test alongside implementation; never skip unrun tests
- **Responsive design**: Verify layouts at 1024px, 768px, 480px breakpoints
