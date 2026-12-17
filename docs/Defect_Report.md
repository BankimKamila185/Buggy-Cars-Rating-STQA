# Defect Report — Buggy Cars Rating

**Application Under Test (AUT):** Buggy Cars Rating (`https://buggy.justtestit.org/`)  
**Environment:** Production Web App (Chrome / macOS)  

| Defect ID | Summary | Severity | Priority | Steps to Reproduce | Expected Result | Actual Result | Status |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| **DEF-01** | Broken Twitter social link in footer | Low | Low | 1. Open `https://buggy.justtestit.org/`<br>2. Scroll to footer<br>3. Click the Twitter icon | Redirects to valid `https://twitter.com/` page | Points to `https://www.twitter-broken.com/` | Open |
| **DEF-02** | Overall Rating / Make table "Votes" column sorts randomly | Medium | Medium | 1. Navigate to `/overall` or `/make/:id`<br>2. Click the **Votes** column header | Rows sort numerically by vote count (ascending/descending) | Calls `sortBy('random')`, shuffling rows unpredictably | Open |
| **DEF-03** | Grammatical typo in profile save confirmation message | Low | Low | 1. Log in and open `/profile`<br>2. Update any field and click **Save** | Displays `"The profile has been saved successfully"` | Displays `"The profile has been saved successful"` | Open |
| **DEF-04** | Unhelpful generic error on duplicate or weak password registration | Medium | Medium | 1. Open `/register`<br>2. Submit an existing username or password without special char | Clear field-level validation message | Generic/unformatted backend error banner | Open |
