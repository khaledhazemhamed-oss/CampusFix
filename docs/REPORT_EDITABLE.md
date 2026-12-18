# CampusFix — Short Project Report

Course: CCS2304-CS244 Advanced Programming Applications

Team members and IDs: [Add here]

## Project idea
CampusFix is a campus maintenance reporting system. Students report maintenance issues; staff view open reports and mark completed work as resolved.

## Features
- Student registration, login and logout.
- Session-based authentication and role-based permissions.
- Input validation on the server and browser, with Jakarta Bean Validation constraints on entities.
- Spring Boot DevTools supports development-time restarts.
- Student home, student profile, report submission and personal report history.
- Staff home, staff profile, resolution of open tickets and personal completion history.
- Persistent relational database using Spring Data JPA.
- Optional cookie bonus: remember username for seven days without saving the password.

## Roles and permissions
Students can submit a maintenance report and view only their own reports. They cannot enter staff pages or resolve reports.
Staff can review all open reports and resolve them, and see their personal completion history. Staff accounts are created by the application, not the public registration form.

## System design
Browser → Spring MVC Controller → CampusService → JPA Repository → Database.
Thymeleaf presents the model data.

The UML diagram on page 2 of the PDF represents these two classes:
- Account: id, fullName, username, password, role.
- Ticket: id, title, location, description, status, submittedAt, resolvedAt, reporter, resolver.

An Account may report zero or more tickets. A Ticket belongs to exactly one reporter.
A Ticket may have one resolver after completion; an Account may resolve zero or more tickets.

## Database
accounts and tickets, connected by reporter_id and resolver_id foreign keys. SQL reference schemas are supplied in the docs folder.
