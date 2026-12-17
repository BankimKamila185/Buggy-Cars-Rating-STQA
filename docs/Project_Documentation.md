# STQA Project Documentation — Buggy Cars Rating

## 1. Project Overview
This project is an end-to-end Software Testing & Quality Assurance (STQA) automation suite for **Buggy Cars Rating** (`https://buggy.justtestit.org/`), covering functional UI automation, performance/load testing, reporting, defect tracking, requirements traceability, and CI/CD integration.

## 2. Technology Stack
| Category | Tool / Technology |
| :--- | :--- |
| Language | Java 21 |
| Build Tool | Apache Maven |
| UI Automation (Primary) | Selenium WebDriver 4 + TestNG (Page Object Model) |
| UI Automation (Secondary) | Cypress 13 |
| Performance / Load Testing | Apache JMeter |
| Reporting | ExtentReports 5 (`ExtentSparkReporter`) |
| Logging | Log4j2 |
| CI/CD | Jenkins (`Jenkinsfile`) |

## 3. Project Structure
```text
testing/
├── pom.xml                                  # Maven dependencies & Surefire config
├── testng.xml                               # TestNG suite & ExtentTestListener config
├── Jenkinsfile                              # Jenkins CI/CD pipeline
├── README.md                                # Quick start guide
├── src/
│   ├── main/
│   │   ├── java/com/stqa/buggy/pages/       # Page Object Model classes
│   │   │   ├── BasePage.java
│   │   │   ├── HomePage.java
│   │   │   ├── RegisterPage.java
│   │   │   ├── OverallRatingPage.java
│   │   │   ├── ModelDetailPage.java
│   │   │   └── ProfilePage.java
│   │   └── resources/
│   │       ├── config.properties            # Base URL, browser, headless flag, waits
│   │       └── log4j2.xml                   # Console & file logging config
│   └── test/
│       └── java/com/stqa/buggy/
│           ├── base/BaseTest.java           # WebDriver lifecycle & config loader
│           ├── listeners/ExtentTestListener.java # ExtentReports + screenshots
│           └── tests/BuggyCarsTest.java     # 6 critical Selenium test scenarios
├── cypress/
│   ├── package.json
│   ├── cypress.config.js
│   └── e2e/buggy_cars_spec.cy.js            # Cypress E2E scenario
├── jmeter/
│   ├── scenario1_browse_load.jmx            # Home & Dashboard API load test
│   ├── scenario2_login_auth_load.jmx        # OAuth2 login load test
│   └── scenario3_overall_pagination_stress.jmx # Paginated models stress test
└── docs/
    ├── Project_Documentation.md             # This document
    ├── Defect_Report.md                     # Logged defects on AUT
    └── Traceability_Matrix.md               # Requirements-to-tests mapping
```

## 4. Selenium POM Test Scenarios (6 Critical Scenarios)
All Selenium tests are implemented in `BuggyCarsTest.java` using Page Objects under `com.stqa.buggy.pages`:

| Test ID | Method Name | Description |
| :--- | :--- | :--- |
| **TC01** | `tc01_verifyHomePageAndCards` | Verifies page title and visibility of *Popular Make*, *Popular Model*, and *Overall Rating* cards. |
| **TC02** | `tc02_userRegistrationSuccess` | Registers a new unique user and verifies `"Registration is successful"`. |
| **TC03** | `tc03_invalidLoginValidation` | Submits invalid login credentials and verifies `"Invalid username/password"`. |
| **TC04** | `tc04_validLoginAndLogout` | Registers, logs in, verifies `"Hi, Test"` greeting, logs out, and verifies login form returns. |
| **TC05** | `tc05_navigateOverallRatingAndVote` | Navigates to `/overall`, opens the first car model, votes with a comment, verifies `"Thank you for your vote!"`, vote count increment, and comments table. |
| **TC06** | `tc06_updateUserProfile` | Opens `/profile`, updates user details and hobby, saves, and verifies confirmation message. |

## 5. Cypress E2E Scenario
Implemented in `cypress/e2e/buggy_cars_spec.cy.js`:
- Visits `https://buggy.justtestit.org/`, verifies the 3 dashboard cards, navigates to `/overall`, opens the first car model, and verifies that an unauthenticated user sees `"You need to be logged in to vote."`.

## 6. JMeter Load Test Scenarios
Three `.jmx` test plans are stored in `jmeter/`:
1. **`scenario1_browse_load.jmx`:** Simulates 10 concurrent users (ramp-up 5s, 3 loops) hitting `GET /` and `GET /prod/dashboard`.
2. **`scenario2_login_auth_load.jmx`:** Simulates 5 concurrent users (ramp-up 5s, 2 loops) posting credentials to `POST /prod/oauth/token`.
3. **`scenario3_overall_pagination_stress.jmx`:** Simulates 20 concurrent users (ramp-up 10s, 3 loops) requesting `GET /prod/models?page=1` and `page=2`.

## 7. Reporting, Screenshots, and Logging
- **ExtentReports:** Automatically generated at `target/extent-reports/ExtentReport.html` via `ExtentTestListener`.
- **Screenshots:** Captured on test pass/fail into `target/screenshots/` and embedded directly in the Extent Report.
- **Logs:** Written to both console and `target/logs/test-execution.log` via Log4j2.

## 8. Jenkins CI/CD Pipeline
`Jenkinsfile` defines 4 stages:
1. **Checkout:** Pulls source from SCM.
2. **Build & Selenium POM Tests:** Runs `mvn clean test -Dheadless=true`.
3. **Cypress E2E Test:** Installs dependencies and runs `npx cypress run`.
4. **JMeter Load Tests:** Runs all 3 `.jmx` plans in non-GUI mode (when `jmeter` is available on the agent).

Post-build actions publish JUnit XML results (`target/surefire-reports/*.xml`) and archive ExtentReports, screenshots, logs, and JMeter `.jtl` reports.

## 9. Execution Commands
```bash
# Run Selenium tests (visible Chrome by default via config.properties)
mvn clean test

# Run Selenium tests in headless Chrome
mvn clean test -Dheadless=true

# Run Cypress E2E test
cd cypress && npm install && env -u ELECTRON_RUN_AS_NODE npx cypress run --browser chrome

# Run JMeter Scenario 1 (CLI)
jmeter -n -t jmeter/scenario1_browse_load.jmx -l target/jmeter-reports/scenario1.jtl
```

## 10. Related QA Documents
- [Defect Report](Defect_Report.md)
- [Requirements Traceability Matrix](Traceability_Matrix.md)
