# Implemented Changes

This document outlines the major changes, fixes, and features implemented in the Library Management System.

## 1. Authentication & Security
### Implemented Spring Security
- **Configuration**: Added `spring-boot-starter-security` and created `SecurityConfig.java`.
- **Password Hashing**: Configured `BCryptPasswordEncoder` to securely hash passwords during registration.
- **Access Control**:
    - Configured `SecurityFilterChain` to permit public access to `/login`, `/register`, and static resources (`/css/**`, `/js/**`, `/img/**`).
    - Enforced authentication for all other endpoints (`/dashboard`, `/books`, `/members`, etc.).
- **User Detail Service**: Implemented `CustomUserDetailsService` to load users from the database for authentication.
- **Login/Logout**: Configured form-based login (`/login`) and logout logic (`/logout`) via Spring Security.

### Controller Refactoring
- **Removed Manual Checks**: Removed manual `session.getAttribute("name")` checks from `BooksController`, `MembersController`, `IssuedBooksController`, and `VendorsController`.
- **Refactored Dashboard**: Updated `DashboardController` to use `Principal` for retrieving the logged-in user's email instead of relying on manual session attributes.
- **Registration**: Updated `AuthenticationController` to use `BCryptPasswordEncoder` when saving new users.

## 2. Database & Schema Fixes
### Schema Generation
- **Created `schema.sql`**: Added `src/main/resources/schema.sql` to explicitly define the database schema (`users`, `books`, `vendors`, `members`, `issued_books`). This resolves issues where tables were not being created automatically.
- **Configuration**:
    - Set `spring.sql.init.mode=always` in `application.properties` to enforce the execution of `schema.sql` on startup.
    - Set `spring.jpa.hibernate.ddl-auto=none` to prevent Hibernate from attempting to auto-generate schema and conflicting with `schema.sql`.

### Entity Mapping
- **Explicit Table Names**: Added `@Table` annotations to all entities (`@Table(name = "users")`, `@Table(name = "books")`, etc.) to prevent reserved keyword conflicts (e.g., `User` table) and ensure consistent naming.
- **Relationship Fixes**:
    - In `Members.java`: Added `mappedBy = "member"` to the `@OneToMany` relationship with `IssuedBooks` to correctly map the bidirectional relationship.
    - In `IssuedBooks.java`: Added `@JoinColumn(name = "book_id")` and `@JoinColumn(name = "member_id")` to explicitly define foreign key columns.

## 3. Frontend Enhancements
- **Login & Register**: Updated `login.html` and `register.html` form actions to align with Spring Security's default processing URLs.
- **Error Page**: Created a custom `src/main/resources/templates/error.html` with a modern glassmorphism design to handle application errors gracefully (replacing the Whitelabel Error Page).
- **Navigation**: Corrected links between login and registration pages.

## 4. Configuration Updates
- **Replaced `application.properties`**: Updated database URL, credentials, and JPA settings for better stability.
- **Updated `pom.xml`**: Added necessary dependencies (`spring-boot-starter-security`, `mysql-connector-j`).
