# Epic Reads repository guide

## Build and test commands

- Build the WAR without running tests: `mvn clean package -DskipTests`
- Compile the Java sources: `mvn clean compile`
- Run the test suite: `mvn test`
- Run the existing test class: `mvn -Dtest=com.ravishandev.AppTest test`
- Run only the existing test method: `mvn -Dtest=com.ravishandev.AppTest#testApp test`

The project currently has JUnit 3.8.1 in `pom.xml`, but the configured Surefire plugin requires JUnit 4.12 or newer. As a result, `mvn test` and single-test selection currently stop in Surefire with a JUnit-version error. There is no configured lint or formatting command.

`Main.java` starts embedded Tomcat on port `8080` and serves the application at `http://localhost:8080/epicreads`. The static application is in `src/main/webapp`; Jersey API routes are mounted under `/api/*`.

Database access requires a git-ignored `.env` file in the repository root with `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`.

## Architecture

- This is a Jakarta Servlet/Jersey WAR application with embedded Tomcat. `Main` creates the web context and manually registers `JerseyServlet` for `/api/*`; `AppConfig` discovers JAX-RS resources in `com.ravishandev.epicreads.controller`.
- The browser-facing UI is plain HTML, CSS, and JavaScript under `src/main/webapp`. JavaScript calls relative `/epicreads/api/...`-style paths and uses Notiflix for notifications/loading UI.
- JAX-RS controllers are thin JSON adapters: they deserialize request bodies with the shared Gson instance in `AppUtil`, delegate to a service, and serialize the returned JSON string.
- Services contain validation and application workflow, open Hibernate sessions directly, and construct Gson `JsonObject` response payloads. API responses generally use HTTP 200 for both success and domain failures; the JSON `status` boolean is the operation result.
- Hibernate entities are annotated Jakarta Persistence classes. `HibernateUtil` explicitly registers every entity and supplies MySQL connection properties from `.env`. `hibernate.cfg.xml` enables schema updates with `hibernate.hbm2ddl.auto=update`.
- Authentication state is stored in HTTP sessions: the user session attribute is `user` and the seller session attribute is `seller`. Servlet filters protect `my-account.html` and `seller-dashboard.html` through `web.xml`.

## Repository conventions

- Keep API resources under `com.ravishandev.epicreads.controller.api` and use class-level `@Path` values such as `/users` and `/seller`, with method-level paths for operations.
- Match JSON DTO field names to the camel-case fields in `UserDto` and `SellerDto`; Gson deserialization is used by controllers rather than JAX-RS entity parameters.
- Return service results as JSON strings containing `message` and `status` properties, as in `UserService` and `SellerService`.
- Keep shared Gson and cryptographically secure random generation in `AppUtil.GSON` and `AppUtil.SECURE_RANDOM`.
- Use `HibernateUtil.getSessionFactory().openSession()` for database work. Commit explicit transactions for writes and close every Hibernate session after use.
- Entity classes extend `BaseEntity` when created/updated timestamps are needed. BaseEntity and entity classes use snake_case database column names through `@Column(name = ...)`.
- Put named or frequently reused HQL in `@NamedQuery` when following an existing entity pattern, and pass parameters with `.setParameter(...)`.
- Treat `Role.role` and `Status.type` enum-like nested types and their string values as persisted lookup values; services look up the corresponding `Role` and `Status` entities before association.
- Seller workflows depend on a logged-in `User` session and, for signup, the user's status must be `Status.type.VERIFIED`; seller login then stores the `Seller` in the `seller` session attribute.
- Protected page behavior is controlled in `WEB-INF/web.xml` plus the matching filter class. Preserve cache prevention headers in seller-filter changes.
