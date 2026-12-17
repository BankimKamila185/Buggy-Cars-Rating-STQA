# Buggy Cars Rating — STQA Automation Framework

Complete QA automation and performance testing suite for **Buggy Cars Rating** (`https://buggy.justtestit.org/`).

## Deliverables Included
1. **Selenium WebDriver 4 + Java 21 + TestNG + POM** (`src/`): 6 critical end-to-end scenarios.
2. **ExtentReports + Screenshots + Log4j2**:
   - Report: `target/extent-reports/ExtentReport.html`
   - Screenshots: `target/screenshots/`
   - Logs: `target/logs/test-execution.log`
3. **Cypress E2E Test** (`cypress/e2e/buggy_cars_spec.cy.js`).
4. **JMeter Load Test Plans** (`jmeter/`):
   - `scenario1_browse_load.jmx`
   - `scenario2_login_auth_load.jmx`
   - `scenario3_overall_pagination_stress.jmx`
5. **Defect Report** (`docs/Defect_Report.md`).
6. **Traceability Matrix** (`docs/Traceability_Matrix.md`).
7. **Jenkins Pipeline** (`Jenkinsfile`).

## Running Locally

### Selenium (Maven + TestNG)
```bash
mvn clean test
# Run with visible browser:
mvn clean test -Dheadless=false
```

### Cypress
```bash
cd cypress
npm install
npx cypress run
```

### JMeter (CLI)
```bash
jmeter -n -t jmeter/scenario1_browse_load.jmx -l target/jmeter-reports/scenario1.jtl
```
