# UBCA Project – Complete Repository, Documentation and Management POC Cleanup

## 1. Objective

Perform a careful cleanup of the existing UBCA repository so that the active repository contains only what is required to develop, build, test, and maintain the current UBCA public-facing website.

The repository contains the active public website, an older UBCA Management Proof of Concept (POC), and potentially POC-specific source code, Markdown prompts, documentation, diagrams, API specifications, setup guides, configuration, generated files, duplicate documents and temporary artifacts.

The old UBCA Management POC is out of scope for now and must be removed from the active working codebase, including its associated documentation and prompt files.

The public-facing UBCA website has been reviewed and is currently running with the required content and approved UI. It must remain intact. Review comments and management functionality enhancements will be considered in a later phase.

**This task includes source-code cleanup AND documentation/file cleanup. Do not limit the cleanup to application code.**

## 2. Non-negotiable restrictions

This is a cleanup exercise, not a redesign or new development task.

1. Do not change the public website's approved UI/UX, content, wording, images, logo, hero section, colors, typography, navigation or footer.
2. Do not remove working public-facing functionality.
3. Do not implement pending review comments or UBCA Management functionality.
4. Do not implement the Excel-based church directory integration.
5. Do not deploy the application.
6. Do not migrate to another framework or technology stack.
7. Do not remove shared code, assets, dependencies or configuration unless verified as unnecessary for the public website.
8. Do not delete the Git repository, rewrite Git history, force-push, delete remote branches or remove existing tags.
9. Do not discard uncommitted user changes.
10. Do not delete source-of-truth website content or assets merely because they are not imported directly by a component.
11. Do not delete files based only on their names. Inspect their contents and references.
12. If a file's purpose or ownership is uncertain, do not delete it automatically. Record it for manual review.

## 3. Phase 1 – Repository and file inventory (read-only)

Inspect the complete repository, including hidden files and nested folders.

Review:
- Application source code, frontend and backend folders.
- Public assets and static files.
- Configuration files, build and test scripts.
- Package manifests and lockfiles.
- GitHub workflows and repository automation.
- Documentation folders and all root/nested Markdown files.
- Copilot prompt files, agent instructions and instruction files.
- Architecture documents and diagrams.
- API specifications and collections.
- Database schemas, migrations and seed data.
- Setup and deployment guides.
- Test plans and test reports.
- Word, PDF, Excel, PowerPoint and other project documents.
- Screenshots, exports, sample data and generated artifacts.
- Temporary files, logs and caches.

Search for references to the old UBCA Management POC using identifiers actually found in the repository. Do not assume every occurrence of words such as `admin`, `management`, `church`, `member` or `finance` is POC-specific.

Create an inventory classifying each item as:
- Retain – required by the public website.
- Remove – confirmed POC-only or unnecessary.
- Needs manual review – purpose or ownership is ambiguous.

Do not delete anything during this phase. Present the inventory and proposed deletion list first.

## 4. Phase 2 – Create a recovery point

Before cleanup:
1. Inspect the current Git branch.
2. Run `git status`.
3. Identify modified, staged, untracked and ignored files.
4. Inspect recent commits and existing tags.
5. Identify user-created files that are not committed.
6. Create a dedicated cleanup branch if appropriate.
7. Preserve a recovery point using a Git commit or tag only when safe.

Suggested branch: `chore/ubca-repository-cleanup`

Do not automatically stage or commit unrelated user changes. If existing changes could be affected, stop and request confirmation. Do not rewrite history or delete remote branches.

## 5. Phase 3 – Remove the old UBCA Management POC source code

Remove files and folders confirmed to belong exclusively to the old management POC.

### Frontend
Where present and confirmed POC-only:
- Management/admin dashboards.
- Management-specific pages, layouts, routes and navigation.
- POC-only forms and workflows.
- Registration and approval screens.
- User, member, church and committee management screens.
- Finance management screens.
- POC-specific components, hooks, state management and utilities.

### Backend
Where present and confirmed POC-only:
- POC APIs, controllers and services.
- POC repositories, models and entities.
- POC authentication and authorization modules.
- POC database integrations, migrations, seed data and fixtures.
- POC background workers and scheduled jobs.
- POC-only integrations.

### Supporting files
Where present and confirmed POC-only:
- POC environment/configuration files.
- POC Docker services and compose definitions.
- POC build scripts.
- POC-only CI/CD workflows.
- POC deployment manifests.
- POC-specific generated output.

If a file is shared with the public website, retain it and remove only the unused POC-specific portion when safe.

## 6. Phase 4 – Comprehensive Markdown, prompt and documentation cleanup

**This phase is mandatory. The cleanup must cover all documentation and prompt files, not just source code.**

Inspect every `.md`, `.mdx`, `.markdown`, `.txt`, `.rst`, `.adoc` and other documentation-like file throughout the repository, including root folders, `docs/`, `.github/`, nested project folders and hidden directories.

### A. Remove old POC-specific prompt files

Identify and remove prompt documents created exclusively for the old UBCA Management POC, including where present:
- Management POC master and implementation prompts.
- Admin dashboard prompts.
- User/member management prompts.
- Registration and approval workflow prompts.
- Church/committee management prompts.
- Finance module prompts.
- POC-specific Copilot task instructions.
- POC-specific AI agent prompts.
- POC-specific implementation checklists.
- POC-specific code-generation instructions.

Do not remove a prompt simply because it mentions UBCA. Inspect its actual purpose and determine whether it supports the current public website.

### B. Remove old POC documentation

Remove confirmed POC-only:
- Architecture and design documents.
- Database design, schema and entity relationship diagrams.
- API specifications and endpoint lists.
- Authentication/authorization documentation.
- Module descriptions.
- User guides and admin manuals.
- Local setup and deployment instructions.
- Test plans and test reports.
- Implementation status reports.
- Decision logs and obsolete technical notes.
- Screenshots, exports and generated reports.
- POC-specific README files.

### C. Remove unnecessary or obsolete general documents

Review remaining documents for:
- Duplicate versions of the same document.
- Superseded architecture or setup guides.
- Old implementation plans that no longer describe the current application.
- Temporary notes and scratch files.
- Empty or irrelevant Markdown files.
- Generated documentation that can be recreated.
- Old troubleshooting notes unrelated to the public website.
- Documents referencing deleted POC modules, routes, APIs or database structures.
- Documents no longer accurate for the current codebase.

Remove these only after confirming they are not needed for the public website, future project continuity or legal/organizational record keeping.

### D. Preserve essential current-project documentation

Retain documents required to maintain the current public website, including:
- Approved website content source documents, where needed as the source of truth.
- Current branding, logo and hero asset references.
- Accurate current public website architecture information.
- Verified developer setup instructions.
- Current public website test instructions and test assets.
- Current repository-specific Copilot/agent instructions that remain relevant.
- Required licensing, attribution and notices.
- Any document needed to reproduce the current public website.

Do not delete the original website content document or other approved source material simply because its contents have already been added to the website.

If multiple copies of an approved source document exist, identify them and retain one authoritative copy only after verifying no other process depends on the duplicates.

### E. Review Copilot and agent instruction files carefully

Inspect files such as:
- `.github/copilot-instructions.md`
- `.github/instructions/**`
- `.github/prompts/**`
- `AGENTS.md`
- Other agent configuration files used by the repository.

Remove POC-specific prompt files and instructions. Retain generic instructions that still help maintain the public website. Remove obsolete references to deleted POC folders, APIs, frameworks or commands. If an instruction file mixes public-site and POC guidance, edit it carefully to retain only accurate public-website guidance.

Do not delete useful repository-wide instructions merely because they are Markdown files.

### F. Keep a clean documentation structure

A possible structure is:

```text
docs/
├── architecture.md
├── local-setup.md
└── future-enhancements.md

.github/
└── copilot-instructions.md

README.md
```

This is a suggestion, not a requirement to create unnecessary files. Retain the existing structure if already clean.

The root `README.md` should describe only:
- UBCA public website purpose and scope.
- Actual technology stack.
- Prerequisites.
- Installation and local startup.
- Production build command.
- Test and lint commands.
- Required environment variables (names only, never secret values).
- High-level project structure.

`docs/architecture.md` should describe only the architecture that exists after cleanup.

`docs/local-setup.md` should contain verified instructions for running the public website locally.

`docs/future-enhancements.md` may state that UBCA Management functionality and review-comment changes are out of scope for this phase and will be revisited later. Do not invent review comments or recreate the old POC specification.

Do not create documentation merely to fill this suggested structure. Every retained document must have a clear purpose and accurate content.

## 7. Phase 5 – Retain the current UBCA public website

The following must remain intact:
- Home page.
- Header and navigation.
- UBCA logo and hero section.
- President's welcome message.
- General Secretary's welcome message.
- About UBCA.
- History, Vision and Mission.
- Main Line Churches.
- Branch Churches.
- Ministries and Committees.
- Youth Ministry.
- Sunday School Ministry.
- Women Ministry.
- Prayer Meeting Committee.
- Go or Send Gospel Mission.
- Education Support Project.
- Computer Education Project.
- Events.
- Resources.
- Gallery.
- Contact Us.
- Footer.
- Responsive layouts.
- All public website assets, images, styles and working links.

Do not remove public website content, source assets or functionality.

## 8. Phase 6 – Dependencies and configuration cleanup

Review package manifests, lockfiles, configuration and scripts.

- Remove dependencies used exclusively by the deleted POC and no longer needed.
- Retain all dependencies required by the public website.
- Update lockfiles using the existing package manager.
- Do not perform unrelated dependency upgrades.
- Remove obsolete POC-only environment variable references.
- Retain public website configuration.
- Remove POC-only database and deployment configuration if unused.
- Retain the existing public website build setup.
- Update `.gitignore` only where necessary.
- Never commit secrets, passwords, tokens or private keys.

Verify imports, scripts, build plugins and indirect usage before removing dependencies.

## 9. Phase 7 – Repository hygiene and non-code files

Review and remove verified unnecessary artifacts:
- Old POC screenshots.
- POC exports and reports.
- Temporary files.
- Local logs.
- Cache directories.
- Build output.
- Duplicate documents.
- Obsolete sample data.
- Unused local database files.
- Unnecessary IDE-specific files.
- Files containing secrets or credentials (handle securely; do not expose their contents in reports).

Retain public website images, fonts, icons, downloadable resources and other assets used by the current site. Do not delete the `.git` directory.

## 10. Phase 8 – Final documentation and reference audit

Search the remaining repository for references to:
- Deleted POC paths and filenames.
- Deleted POC routes and APIs.
- Deleted POC modules and imports.
- POC-specific database names and tables.
- POC-specific environment variables and commands.
- POC-specific documentation links.
- Old prompts and obsolete implementation instructions.

Remove obsolete references from retained documentation and configuration.

Do not remove legitimate public website references merely because they use words such as `admin`, `management`, `church` or `member`.

Check that links in retained README and docs point to existing files or valid external documentation.

## 11. Phase 9 – Application validation

After cleanup:
1. Install dependencies using the existing package manager and lockfile.
2. Run lint checks if configured.
3. Run existing tests.
4. Run the production build.
5. Start the application locally.
6. Verify all public website routes.
7. Verify all navigation links.
8. Verify all images and assets.
9. Verify all existing content.
10. Verify responsive behavior.
11. Inspect browser console and runtime errors.
12. Search for broken imports and references to deleted files.

Confirm that no deleted POC file is still required by the public website. Do not claim success if the application does not build or run. Do not deploy.

## 12. Phase 10 – Final deliverables and audit report

Provide a detailed report.

### A. Repository inventory
- Original top-level and relevant nested structure.
- Final structure.
- Active public website folders.
- Removed POC folders.

### B. Source-code cleanup
- Files and folders removed.
- Files modified.
- Shared files retained.
- Dependencies removed.
- Configurations removed.

### C. Documentation and prompt cleanup
Provide separate lists of:
- POC-specific `.md`/`.mdx` prompt files removed.
- POC-specific architecture/API/database documents removed.
- POC-specific guides, reports and diagrams removed.
- Duplicate or obsolete documents removed.
- Copilot/agent instruction files retained or updated.
- Essential public website documents retained.
- Ambiguous documents deliberately retained for manual review.

For every deleted document, report its path and a short reason for deletion.

### D. Public website validation
- Pages and routes checked.
- Content and assets checked.
- Build result.
- Lint result.
- Test result.
- Local runtime result.
- Responsive validation result.

### E. Remaining items
- Ambiguous files not deleted.
- Broken or obsolete references still requiring attention.
- Any cleanup action requiring manual approval.

### F. Git status
- Current branch.
- Recovery point details.
- Modified files.
- Deleted files.
- Untracked files.
- Confirmation that Git history and remote branches were not rewritten or deleted.

## 13. Final acceptance criteria

The cleanup is complete only when:
1. The old UBCA Management POC source code is removed from the active working tree.
2. All confirmed POC-only Markdown prompts and instruction files are removed.
3. All confirmed POC-only documents, diagrams, reports, API specs and setup guides are removed.
4. Unnecessary, duplicate and obsolete project documents are removed after verification.
5. Essential public website source documents and assets are retained.
6. Retained Copilot instructions accurately describe the current public website.
7. No obsolete references to deleted POC code or documents remain in the active project.
8. The current UBCA public website remains fully functional.
9. The application builds and runs locally.
10. The repository is clean, understandable and maintainable.
11. Git history and unrelated user changes are preserved.
12. No deployment or new feature implementation has been performed.

## FINAL EXECUTION INSTRUCTIONS

Work in two distinct passes.

### Pass 1 – Audit only
- Inspect the entire repository.
- Inventory code, prompts, Markdown files, documents and other artifacts.
- Classify each item as retain, remove or needs manual review.
- Present the proposed deletion list with paths and reasons.
- Do not delete or modify files in this pass.

### Pass 2 – Cleanup
- Wait for approval of the proposed deletion list.
- Remove confirmed POC-only source code and documentation.
- Remove verified unnecessary and obsolete documents.
- Update retained documentation and references.
- Run all relevant validation.
- Provide the final audit report.

If the execution environment requires confirmation for file deletion, request it. Never bypass safety checks.

**The final repository must contain only the current UBCA public-facing website and the source code, assets, configurations, tests, instructions and documentation genuinely required to maintain it. The old UBCA Management POC and its associated prompts and documents must not remain in the active project.**

Do not implement future management features, do not incorporate review comments, do not implement Excel integration, and do not deploy.
