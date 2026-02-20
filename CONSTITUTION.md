# PublicLibrary — Project Constitution

Purpose
- Provide a small public library application: Java (Spring Boot) backend + Angular frontend, backed by MongoDB.

Core decisions
- Backend: Spring Boot (Java), REST API.
- Frontend: Angular.
- Database: MongoDB (existing instance is used).

Data model rules
- Collections: `users`, `books`.
- `books` documents MUST contain: `title`, `author`, `year`, `checkedOut` (boolean), `checkedOutBy` (user id or null).
- `users` documents MUST contain: `name`, `email`, `checkedOutBookIds` (array of book ids).
- Business rule: a user may have at most 10 checked-out books simultaneously. Further checkout attempts must be rejected.

API rules
- Use RESTful endpoints under `/api`.
- Provide endpoints to create/list/get users and books, and to checkout/return books.
- Checkout endpoint MUST validate availability and enforce the 10-book limit.

Coding style and repository rules
- Indentation: use 2-space indentation in source files where it makes sense (Java, TypeScript, HTML templates, etc.).
- Keep changes minimal and focused per PR; prefer small, reviewable commits.
- Include tests for important business rules (especially checkout/return flows and the 10-book limit).

Developer workflow
- Feature branches named `feat/<short-description>`; bugfix branches `fix/<short-description>`.
- PRs: include summary, related issue, and list of files changed; run unit tests before requesting review.

Operational notes
- App runs on port configured in `application.properties` (default setup uses 8081 in this repo).
- Use provided Gradle wrapper: `./gradlew` or `gradlew.bat` on Windows.

Docs & evolution
- This constitution is a lightweight guiding document. Update it via PR if project scope or constraints change.
