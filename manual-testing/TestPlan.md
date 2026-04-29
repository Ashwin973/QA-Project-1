# 📄 Test Plan: MediCare QA Suite (OrangeHRM)

## 1. Introduction
This test plan provides a comprehensive strategy for testing **OrangeHRM**, a web-based **Human Resource Management System (HRMS)** used to manage employee data, recruitment, leave, attendance, and performance in an organization. The goal is to ensure all modules (Login, PIM, Admin, Performance) meet functional and performance requirements.

## 2. Scope
### 2.1 In-Scope
- **Functional Testing:** Login, Employee Registration (PIM), Personal Information, Dashboard Navigation, Search.
- **UI/UX Testing:** Cross-browser responsiveness, visual consistency.
- **API Testing:** User management endpoints (via Reqres.in mock).
- **Performance Testing:** Load testing the login and home page for 100+ users.

### 2.2 Out-of-Scope
- Security/Penetration testing.
- Database level testing.

## 3. Test Environment
- **URL:** https://opensource-demo.orangehrmlive.com
- **Browsers:** Chrome (Primary), Firefox, Edge.
- **Tools:** Selenium WebDriver, TestNG, REST Assured, JMeter.

## 4. Test Strategy
- **Manual Testing:** First round of testing to cover edge cases and UI flow.
- **Automation:** Regression suite for stable login and PIM flows.
- **API:** Schema validation and functional checks using REST Assured.
- **Performance:** Scalability check using JMeter.

## 5. Entry & Exit Criteria
- **Entry:** Environment is up and test cases are ready.
- **Exit:** All P1 (High) bugs are closed and automated suite passes.

## 6. Roles & Responsibilities
- **QA Lead:** Test Strategy and Planning.
- **QA Engineer:** Automation scripting and Manual Execution.

---

*This document is part of the MediCare-QA-Suite.*
