# Verification

The source compiled and the runnable JAR was packaged successfully using Spring Boot 3.3.5 on Java 21. The workspace runtime lacks the full JDK release files, so the build used Java 17 source/target flags; the provided pom.xml uses the normal Java 17 release setting for a full JDK.

The application was started with the default H2 file database. Automated HTTP requests with independent cookie jars exercised these flows:

- Registration, duplicate username rejection, name validation.
- Invalid login rejection and successful student/staff login.
- Missing form token rejection.
- Title, location and description validation on the server.
- Direct student access to staff pages/actions denied.
- Direct staff access to student pages denied.
- Separate student accounts cannot see each other's reports.
- Student creates a ticket; staff resolves it; repeated resolution rejected.
- Both role-specific profile and history templates render successfully.
- Logout invalidates the current session.
- Remember username cookie created with HttpOnly and expiry; login page reads it; unchecked login deletes it.
- Account and resolved ticket remain after application restart.

Final update: Spring Boot DevTools and Spring Boot Starter Validation were added to pom.xml. Jakarta Bean Validation annotations were added to Account and Ticket. An independent Bean Validation check accepted valid entities and rejected invalid fields. The full HTTP regression suite and restart/persistence check were rerun successfully on the updated executable JAR. DevTools is intentionally excluded from the packaged executable by Spring Boot and is available during Maven-based development.

Result: all checks passed.

Limitations: MySQL is an optional configuration and was not tested against a live MySQL server. The HTTP test verified rendered HTML and application behavior; a full visual browser test was unavailable in this workspace. This is a single-server, local course demo rather than a production application (e.g., no concurrent ticket-resolution control or login rate limiting).
