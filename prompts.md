# Prompt Notes

Use this file for the prompts you send to the AI assistant for generating or improving test cases.

# Prompts Log — Task 2: Prompt Engineering for Test Generation

---

## Module: Login

### Attempt 1
**Prompt:**
Write test cases for a login page.

**What didn't work / what changed:**
Output only covered valid login and invalid password — missed forgot
password, session expiry, and brute-force lockout entirely. No output
format was specified, so it came back as plain English steps instead of
structured Gherkin, which isn't directly usable in the framework.

### Attempt 2 (refined)
**Prompt:**
You are a senior SDET writing Gherkin test cases for a web-based test
management platform's Login module. Cover exactly these 5 scenarios:
1. Valid login with correct credentials
2. Invalid credentials (wrong password, wrong email)
3. Forgot password flow
4. Session expiry after inactivity
5. Brute-force lockout after 5 failed attempts

For each scenario, output valid Gherkin (Given/When/Then) with realistic
field names (email, password, login button, error banner). Include at
least one negative assertion per scenario. Do not include implementation
code — Gherkin only.

**Result:**
Covered all 5 required scenarios in clean Gherkin format, ready to map to
Selenium Page Object methods.

---

## Module: Dashboard

### Attempt 1
**Prompt:**
Write test cases for a dashboard page.

**What didn't work / what changed:**
Too generic — assumed a generic admin dashboard rather than a test
management platform. Missed permission-based visibility and responsive
layout scenarios completely. Had to add the platform context and the
explicit scenario list.

### Attempt 2 (refined)
**Prompt:**
You are a senior SDET writing Gherkin test cases for the Dashboard module
of a web-based test management platform. Cover exactly these 5 scenarios:
1. Widget loading (dashboard widgets load correctly with data)
2. Data accuracy (displayed metrics match backend/API values)
3. Filter and sort behavior on dashboard data
4. Responsive layout across desktop, tablet, and mobile breakpoints
5. Permission-based visibility (admin vs standard user sees different widgets)

For each scenario, output valid Gherkin (Given/When/Then). Assume the
dashboard shows test run summaries, pass/fail widgets, and a project
filter dropdown. Gherkin only, no implementation code.

**Result:**
Covered all 5 scenarios including the permission-based visibility case,
which required specifying admin vs standard user roles explicitly to get
a meaningful test.

---

## Module: REST API

### Attempt 1
**Prompt:**
Write API test cases for a login and CRUD API.

**What didn't work / what changed:**
Covered basic CRUD happy paths only. Missed rate limiting, schema
validation, and most 4xx/5xx error handling cases. Didn't specify a
response format, so I couldn't tell if it meant Gherkin, JSON, or plain
descriptions.

### Attempt 2 (refined)
**Prompt:**
You are a senior SDET writing test cases for a REST API used by a test
management platform. Cover exactly these 5 areas:
1. Auth token validation (valid token, expired token, missing token)
2. CRUD operations on a "test case" resource (create, read, update, delete)
3. Error handling for 4xx (400, 401, 404) and