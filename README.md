# Online Coding Contest Management System

Java 17 + Swing + JDBC + MySQL 8 + Maven. This is a college OOP demonstration project.

## Features
- Participant registration/login and administrator login (PBKDF2 password hashes)
- Contest listing and administrator contest creation
- Problem creation and browsing
- UUID submission records, submission history, leaderboard and CSV export
- Three-thread `ExecutorService` submission queue; state transitions are stored in MySQL
- File activity log and CSV export
- OOP examples: inheritance, overriding/overloading, custom exceptions, collections, file I/O and Swing event listeners

## Important evaluator limitation
This build deliberately **does not execute submitted source code**. The classroom evaluator compares normalized submitted source text against a stored `problems.demo_solution` reference template. It reports `ACCEPTED` for an exact match and `WRONG_ANSWER` otherwise. It is a safe concurrency/status-flow demonstration, not a real online judge. `test_cases` are stored for demonstration but are not executed. Multi-language execution requires an isolated sandbox/judge service (for example Judge0), with CPU, memory, time and network limits.

## Requirements
- JDK 17 or later
- Maven 3.9+
- MySQL 8+

## Setup
1. Start MySQL and run `database/database.sql` in MySQL Workbench or the MySQL CLI.
2. Copy `src/main/resources/application.properties.example` to `config.properties` in the project root. Set `db.url`, `db.user`, and `db.password`. Alternatively set `OCC_DB_URL`, `OCC_DB_USER`, and `OCC_DB_PASSWORD` environment variables. Do not commit credentials.
3. Build: `mvn clean package`
4. Run: `java -jar target/online-coding-contest-1.0.0.jar`

The MySQL Connector/J dependency is downloaded by Maven. The project does not bundle a database server.

## Demo accounts
- Administrator: `admin@occ.local` / `Admin@123`
- Participant: `student@occ.local` / `Student@123`

Change demo passwords after first use. For a real deployment, create accounts through the registration flow and remove/disable the sample accounts.

## Demo evaluator setup
To test an Accepted result, edit the selected problem's `demo_solution` field in MySQL and paste the exact source text you will submit. This is intentionally a source-template comparison, not program execution. Keep the text non-empty.

## Current application screens
Welcome, login, registration, role-specific dashboard, contest list, problem selection/submission dialog, submission history and leaderboard. Admins can create contests and problems. The Swing UI is intentionally compact for a lab demonstration.

## Exports and logs
`exports/activity.log` and `exports/leaderboard.csv` are created at runtime.

## GitHub upload
Create an empty GitHub repository, then from this folder run:
```bash
git init
git add .
git commit -m "Initial OOP coding contest project"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/online-coding-contest.git
git push -u origin main
```
Do not upload `config.properties`, real passwords, database dumps containing personal data, or `target/`.

## Troubleshooting
- `Communications link failure`: check MySQL service, port, database name and credentials.
- `No suitable driver`: run with the Maven-built jar and confirm dependency resolution completed.
- `Access denied`: update the local config/environment variables.
- If the GUI cannot connect, it displays an error dialog; database operations are not silently treated as successful.

## Testing
Run `mvn test` after adding local JUnit tests. No automated DB integration test is bundled because it requires a separately configured MySQL instance. Manually verify registration, login, contest creation, problem creation, submission status, history, leaderboard and CSV export.
