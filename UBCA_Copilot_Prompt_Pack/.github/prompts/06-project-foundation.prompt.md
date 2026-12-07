# Prompt 06 – Project Foundation and Developer Experience

Implement the approved project foundation using the technology stack recorded in the accepted ADRs.

Before editing:
1. Inspect the repository and current code.
2. Summarize the planned changes.
3. Preserve working code and avoid unnecessary rewrites.

## Implement
- frontend/backend project structure appropriate to the approved architecture
- environment-specific configuration
- local development setup
- database connectivity and migration framework
- centralized configuration and secret handling
- structured logging and global error handling
- health/readiness endpoints where appropriate
- API documentation/OpenAPI if applicable
- code formatting, linting, and static analysis
- unit/integration test setup
- Docker/local development support only if approved
- CI pipeline for build, lint, and tests
- localization foundation for English and Odia

## Requirements
- No real credentials in source control.
- Provide `.env.example` or equivalent with placeholder values only.
- Document local setup and common commands.
- Include a minimal smoke test.
- Avoid premature microservice or cloud infrastructure.
- Do not build business modules in this prompt.

Update `README.md`, `docs/developer-guide.md`, and relevant architecture docs. Run the available checks and report exact results.
