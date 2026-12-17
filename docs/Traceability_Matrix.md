# Requirements Traceability Matrix (RTM)

**Project:** Buggy Cars Rating — STQA Automation Suite  
**AUT URL:** `https://buggy.justtestit.org/`

| Req ID | Requirement Description | Test Case ID | Test Scenario | Tool | Defect ID | Status |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| **REQ-01** | Home page displays Popular Make, Popular Model, and Overall Rating cards | **TC01** | `tc01_verifyHomePageAndCards` | Selenium + TestNG | DEF-01 | Automated |
| **REQ-02** | New users can register with unique login and valid password | **TC02** | `tc02_userRegistrationSuccess` | Selenium + TestNG | DEF-04 | Automated |
| **REQ-03** | Invalid login credentials display error alert | **TC03** | `tc03_invalidLoginValidation` | Selenium + TestNG | — | Automated |
| **REQ-04** | Registered users can log in and log out cleanly | **TC04** | `tc04_validLoginAndLogout` | Selenium + TestNG | — | Automated |
| **REQ-05** | Logged-in users can browse Overall Rating and vote with a comment | **TC05** | `tc05_navigateOverallRatingAndVote` | Selenium + TestNG | DEF-02 | Automated |
| **REQ-06** | Logged-in users can update their profile information | **TC06** | `tc06_updateUserProfile` | Selenium + TestNG | DEF-03 | Automated |
| **REQ-07** | Unauthenticated users see login prompt on model detail page | **TC07** | `buggy_cars_spec.cy.js` | Cypress | — | Automated |
| **REQ-08** | Home page and Dashboard API handle concurrent browse load | **LT01** | `scenario1_browse_load.jmx` | JMeter | — | Scripted |
| **REQ-09** | OAuth2 login endpoint handles concurrent auth requests | **LT02** | `scenario2_login_auth_load.jmx` | JMeter | — | Scripted |
| **REQ-10** | Overall Rating paginated API handles stress load | **LT03** | `scenario3_overall_pagination_stress.jmx` | JMeter | — | Scripted |
