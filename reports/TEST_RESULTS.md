# Verification record

Verification date: 2026-11-27

## Passed
- `javac --release 17` compiled every Java source file successfully after the GUI fix.
- Seeded PBKDF2 hashes verified successfully for `Admin@123` and `Student@123`.
- Swing application startup smoke test passed under Xvfb; the welcome screen rendered without startup exceptions. Genuine capture: `screenshots/welcome-screen.png`.
- Source inspection confirms `Executors.newFixedThreadPool(3)` is used for submission workers.

## Not verified in this environment
- Maven packaging: attempted to check/run Maven, but `mvn` is not installed. Installing build tools through the package manager timed out; therefore no Maven package result is claimed.
- MySQL schema import and JDBC integration: MySQL client/server and Docker are unavailable. Database-backed registration, login, contest CRUD, submissions and leaderboard were not exercised.
- GUI end-to-end workflows: only startup rendering was smoke-tested. Login, navigation requiring database access, admin workflows, submission polling and CSV export need a configured MySQL instance and remain unverified.
- Concurrent database-backed evaluation: the three-worker executor is present in source, but concurrency and state transitions were not exercised against MySQL.

## Additional code correction
- Fixed the problem-selection dialog so its Load Problems action is registered before the dialog is displayed and the initial problem list is populated before submission.

Do not present unexecuted integration checks as passing. Follow the README setup steps and perform them on the target machine before submission.
