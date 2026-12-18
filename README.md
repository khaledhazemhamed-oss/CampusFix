# CampusFix

CampusFix is a small campus maintenance reporting website. A student reports a broken projector, classroom light, or similar issue. Maintenance staff review open reports and mark completed work as resolved. Both roles have separate home, profile, and history pages.

## Run the project

Requirements: Java JDK 17 or newer, Maven 3.6.3 or newer, and an internet connection on the first build to download dependencies.

1. Extract the ZIP and open the CampusFix folder (the folder containing pom.xml).
2. Open a terminal in that folder.
3. Check the installations: `java -version` and `mvn -version`.
4. Run `mvn spring-boot:run`.
5. Wait for the "Started CampusFixApplication" message.
6. Open http://localhost:8080 in your browser.

Alternative in IntelliJ IDEA or Eclipse: import as a Maven project, wait for the dependencies to resolve, then run CampusFixApplication.java.

The default H2 relational database is stored in data/campusfix.mv.db. JPA creates the tables automatically. There is no separate database server to install. Stop the application using Ctrl+C. Do not delete the data directory unless you want to reset the local demo.

### Quick alternative: runnable JAR

If you downloaded the separately supplied CampusFix_Final_Demo.jar, place it in a folder, open a terminal there and run:

`java -jar CampusFix_Final_Demo.jar`

Open http://localhost:8080. This needs Java 17+ but not Maven. The source project is still needed for submission and editing.

### Optional MySQL database

If the instructor prefers MySQL, install and start MySQL first. The MySQL user must have permission to create and use the campusfix database. In Windows PowerShell, run:

```powershell
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "your-local-mysql-password"
mvn spring-boot:run "-Dspring-boot.run.profiles=mysql"
```

The mysql profile uses application-mysql.properties and the same Java code. Set credentials locally, never put real passwords in Git. The supplied SQL schemas are references; Hibernate creates the tables.

### Local demonstration accounts

- Student: click Register, create a username and a password, then log in.
- Staff: username `staff`, password `DemoStaff123!`.
- Staff is seeded only when that username does not exist, to prevent public users signing up as staff. Set CAMPUSFIX_STAFF_PASSWORD before the first run if changing the demo password. This is a local teaching account, not a production credential.
- Use synthetic student names and non-reused demo passwords.

## Demonstration

1. Register a student (e.g., username ahmed_test).
2. Log in with Remember my username checked.
3. Submit a report: Broken projector / Building B, Room 204 / Projector does not turn on.
4. Open Student Profile and History. The ticket is OPEN.
5. Log out. The username remains filled, but the password does not. The session is invalidated.
6. Log in as staff and view the pending report. Open Staff Profile, then mark the report resolved.
7. Verify the staff history includes the ticket and resolution time.
8. Log out, log in as the student, and open History. The report is RESOLVED.
9. Restart the app and verify the report is still there.

## Architecture

- Model: Account, Ticket JPA entities.
- View: Thymeleaf HTML templates and simple CSS.
- Controller: AuthController, StudentController, StaffController.
- Service: CampusService contains registration, login, validation, submission and resolution logic.
- Repository: AccountRepository, TicketRepository extend JpaRepository.
- Config: AuthInterceptor and WebConfig check role permissions and a hidden form token (CSRF protection).
- Database: two tables; Ticket references the student reporter and, after resolution, the staff resolver.

## Requirements

The final version includes the portal dependencies: Spring Web, Spring Data JPA, Thymeleaf, H2 Database, Spring Boot DevTools and Spring Boot Starter Validation. DevTools is a development aid used when running the source with Maven; it is excluded from the packaged executable JAR by Spring Boot. Jakarta Bean Validation annotations on Account and Ticket enforce the entity constraints, while the existing service checks display clear input error messages.

| Requirement | Implementation |
|---|---|
| Spring Boot / Spring Web / MVC | Main application, controller/service/repository layers |
| Spring Data JPA / relational DB | H2 file database, optional MySQL profile; two entities and repositories |
| Thymeleaf | 8 pages and one shared fragment |
| Register, login, logout and session | AuthController, account service, HttpSession |
| Validation on all input fields | Browser required/length attributes, CampusService input checks, and Jakarta Bean Validation constraints on entities; ID and boolean parameter binding |
| Two roles with distinct screens and permissions | Student and Staff controllers, distinct home and profile templates, server-side interceptor |
| History | Ticket stores reporter, submitted time, resolver, resolved time, and status; student sees all their own submissions; staff sees their own completed work |
| Bonus: cookie handling | campusfix_username cookie remembers the username for seven days; unchecked on successful login deletes it; no password or authentication stored in this cookie |
| Git | Actual local commits preserved in the supplied Git bundle; push to your team's GitHub repository |

## GitHub submission

The ZIP has a Git bundle with the local commit history. To preserve it, open a terminal in the extracted CampusFix directory, then run:

```
git clone campusfix-history.bundle ../CampusFix-git
cd ../CampusFix-git
git log --oneline
```

Create an empty repository using your team's GitHub account (without an initial README), replace the URL with its actual repository URL, then run:

```
git remote remove origin
git remote add origin https://github.com/YOUR-ACCOUNT/YOUR-REPO.git
git push -u origin main
```

Use the cloned folder for any revisions and commit/push those changes. Do not commit the data directory, target directory, IDE settings, or real passwords. Submit the source ZIP on Moodle, your GitHub URL, database schema, and short project report as instructed. Add your actual team names/IDs when submitting the report. No GitHub repository has been uploaded on your behalf.

## Notes

This is a class project for a local demonstration, not a production maintenance system. Public users register only as students. Profiles are read-only. A ticket is never deleted: it becomes RESOLVED, preserving the history. There is no payment, stock management, email sending, or live campus integration.
