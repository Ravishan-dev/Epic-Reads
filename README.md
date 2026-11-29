# Epic Reads

Epic Reads is a Java web application for a book-shopping experience, with customer and seller account flows and a seller dashboard. The project combines a static HTML/CSS/JavaScript interface with a Jakarta REST API and a MySQL-backed Hibernate persistence layer.

## What is in the project

- Customer signup and login, with account status and role records.
- Seller signup tied to a logged-in customer account, and seller login.
- Session-based access checks for the customer account and seller dashboard pages.
- Book, category, seller, stock, address, city, role, and status persistence models.
- A storefront interface with book recommendations and a seller dashboard UI.

The storefront currently displays sample content in the page markup. The Java API currently includes customer and seller login/signup routes; do not assume every page element or entity has a corresponding implemented API operation.

## Technology

- Java 17 or newer
- Maven
- Embedded Apache Tomcat 11
- Jakarta Servlet and Jersey (JAX-RS)
- Hibernate ORM and Jakarta Persistence
- MySQL
- HTML, CSS, and vanilla JavaScript; Bootstrap is loaded by the pages

## Requirements

Install a JDK (17 or newer), Maven, and a running MySQL server. Create a database for the application, then create a `.env` file in the repository root with the connection settings:

```dotenv
DB_URL=jdbc:mysql://localhost:3306/epic_reads
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
```

Use the actual database name and credentials for your local setup. Keep `.env` local; it is ignored by Git and must not be committed.

## Build, test, and run

From the repository root:

```bash
# Compile
mvn clean compile

# Build the WAR (skip tests while the current JUnit/Surefire mismatch remains)
mvn clean package -DskipTests

# Start the embedded Tomcat application
mvn exec:java -Dexec.mainClass=Main
```

The app starts at <http://localhost:8080/epicreads>. Its Jersey API is mounted below `/api`, for example:

- `POST /epicreads/api/users/login`
- `POST /epicreads/api/users/sign-up`
- `POST /epicreads/api/seller/login`
- `POST /epicreads/api/seller/sign-up`

Requests use JSON bodies. Responses from these account flows contain a `message` and a boolean `status`.

### Tests

Run the full suite:

```bash
mvn test
```

Run a test class or method:

```bash
mvn -Dtest=com.ravishandev.AppTest test
mvn -Dtest=com.ravishandev.AppTest#testApp test
```

The test commands currently fail in Maven Surefire because `pom.xml` uses JUnit 3.8.1 and the configured Surefire version requires JUnit 4.12 or newer. Resolve that dependency mismatch before relying on test results. There is no configured lint or formatting command.

## How the application is organized

- `src/main/java/Main.java` starts embedded Tomcat, serves `src/main/webapp` at `/epicreads`, and maps the Jersey servlet to `/api/*`.
- `config/AppConfig.java` tells Jersey to discover API resources in the controller package. Controllers parse incoming JSON into DTOs, delegate to services, and return JSON responses.
- `service/` contains account validation, persistence workflows, and session handling. `dto/` represents the JSON request fields, while `entity/` contains Hibernate-mapped database models.
- `util/HibernateUtil.java` configures Hibernate, registers the entity classes, and loads MySQL settings from `.env`. The Hibernate configuration currently uses `hibernate.hbm2ddl.auto=update`.
- `src/main/webapp` contains the pages and static assets. Page scripts call the relative API routes and use the session cookie established by the server.
- `WEB-INF/web.xml` maps servlet filters to protected pages. Customer authentication is stored in the `user` session attribute; seller authentication is stored in `seller`.

## Development workflow: use a branch for each change

Avoid developing directly on `main`. Keep `main` as the stable integration branch, and create a short-lived branch for each feature or fix. This keeps incomplete changes separate, makes it easier to review or undo one change, and lets you open a pull request before merging into `main`.

Start each new change by updating `main` and creating a branch:

```bash
git switch main
git pull --ff-only origin main
git switch -c feature/short-description
```

Use `feature/` for new functionality, `fix/` for bug fixes, and `docs/` for documentation changes. For example: `feature/book-search` or `fix/seller-login-redirect`.

Make and test the change on that branch, then stage only the files for the change and commit:

```bash
git add path/to/changed-file
git commit -m "Add book search"
git push -u origin feature/book-search
```

On GitHub, open a pull request from your branch into `main`, review the diff, and merge it when it is ready. After merging, update your local `main` before starting another branch:

```bash
git switch main
git pull --ff-only origin main
```

If Git reports uncommitted changes when switching branches, do not discard them; commit or safely stash them first.
