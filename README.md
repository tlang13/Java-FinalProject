# Campus Workshop Booking System (CPRO 2221 – Final Project)

## Prerequisites
- **Java 17+**
- **MySQL 8.x** running locally on port `3306`
- **Maven** (or the included `./mvnw` / `mvnw.cmd` wrapper)

## Database & Configuration Setup

1. Create an empty MySQL database named `workshop`:
   ```sql
   CREATE DATABASE workshop;
   ```
2. Provide your MySQL credentials via environment variables (recommended so local credentials stay out of Git):
    - `DB_URL` (optional, defaults to `jdbc:mysql://localhost:3306/workshop`)
    - `DB_USERNAME` (optional, defaults to `root`)
    - `DB_PASSWORD` (your local MySQL password)
<br><br>

   **In IntelliJ IDEA:**
   Open **Run → Edit Configurations… → FinalProjectApplication → Environment variables** and add:
   ```text
   DB_PASSWORD=your_mysql_password
   ```

   **Or in a terminal:**
   ```bash
   export DB_PASSWORD=your_mysql_password
   ```

## Running the Application

1. Start the application:
   ```bash
   ./mvnw spring-boot:run
   ```
   *(On Windows: `mvnw.cmd spring-boot:run`, or run `FinalProjectApplication` from IntelliJ.)*
2. Flyway automatically applies migrations `V1`–`V6` on startup.
3. Open `http://localhost:8080/` in your browser.

## Seeded Classroom Demo Logins (`V6`)

| Role | Name | Email | Password |
| :--- | :--- | :--- | :--- |
| `ADMIN` | Site Admin | `site.admin@college.ca` | `AdminPass123` |
| `STUDENT` | Emma Clarke | `emma.clarke@college.ca` | `StudentPass123` |
| `STUDENT` | Liam Chen | `liam.chen@college.ca` | `StudentPass123` |

## Main Routes

- **Public:** `/` (Home), `/login`, `/signup`
- **Student (`ROLE_STUDENT`):** `/workshops` (with category/title/presenter filters), `/workshops/{id}`, `/bookings`
- **Administrator (`ROLE_ADMIN`):** `/admin/workshops`, `/admin/workshops/new`, `/admin/workshops/{id}/edit`, `/admin/workshops/{id}/registrations`