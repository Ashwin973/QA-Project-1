# 📊 Full Project Report: Dual-Site Automation Suite

This report provides a complete overview of the **Dual-Site Automation Suite**, a professional, end-to-end testing framework designed to validate both Enterprise HR Management (OrangeHRM) and Consumer E-Commerce (Swag Labs).

---

## 1. Project Objective
The primary goal of this project is to showcase a **unified, multi-domain testing approach**. It proves that a single, standardized framework can elegantly handle completely different business models—from managing sensitive HR data (OrangeHRM) to complex e-commerce order flows (Swag Labs).

---

## 2. The Four Pillars of Testing

### 🟢 Pillar 1: Manual Testing (The "Human Eye")
Before writing a single line of code, we established a solid manual testing foundation.
- **Test Plan:** A high-level strategy document covering project scope, entry/exit criteria, and risk management.
- **50+ Scenarios:** We documented over 50 test cases in [TestCases.csv](file:///g:/QA-Suite/manual-testing/TestCases.csv) covering Login, PIM (Personal Information Management), Admin modules, and edge cases.
- **Bug Reporting:** Provided a standardized template for logging and tracking defects during manual execution.

### 🟡 Pillar 2: UI Automation (The "Robot User")
We used **Selenium WebDriver** to automate the most repetitive and critical user journeys.
- **Page Object Model (POM):** A design pattern that separates the page structure (locators) from the test logic. This makes the code **maintainable** and **reusable**.
- **TestNG Integration:** Provides powerful assertions, test grouping, and parallel execution capabilities.
- **Stability:** Implemented **Explicit Waits** to handle asynchronous page loading, making the tests "flakeless."

### 🔵 Pillar 3: API Testing (The "Secret Language")
Modern apps rely on backend APIs. We used **REST Assured** to test the "brains" of the application without a browser.
- **Validation:** Automated checks for HTTP status codes (200, 201, 404), JSON body content, and header accuracy.
- **Provider:** Currently integrated with **JSONPlaceholder**, a stable mock API, to demonstrate connectivity and data validation skills.

### 🔴 Pillar 4: Performance Testing (The "Stress Test")
Using **Apache JMeter**, we simulated real-world usage scenarios.
- **Load Testing:** Configured a script to simulate **100 concurrent users** logging into the system.
- **Benchmarking:** Analyzed response times and throughput to ensure the server doesn't crash during peak HR cycles (like monthly payroll).

### 🟠 Pillar 5: E-commerce Automation (Cross-Site Discovery)
To demonstrate the framework's scalability, we added **Swag Labs (Sauce Demo)**.
- **Goal:** Validate that the same core framework can handle a completely different business model (Online Shopping).
- **E2E Flow:** Automates Login → Product Selection → Cart Validation → Step-by-step Checkout.

---

## 🛠️ Technology Stack

| Component | Technology Used | Purpose |
| :--- | :--- | :--- |
| **Language** | Java 17 | Robust, type-safe backend for automation. |
| **UI Driver** | Selenium 4.24.0 | Powering browser automation. |
| **Framework** | TestNG | Organizing tests and providing assertions. |
| **Build Tool** | Apache Maven | Managing dependencies and build lifecycle. |
| **API Client** | REST Assured | Testing RESTful endpoints. |
| **Load Testing** | Apache JMeter | Simulating concurrent user traffic. |
| **Reporters** | Extent Reports | Generating beautiful HTML dashboards. |

---

## 📈 Reporting & Visibility
The suite doesn't just run tests; it communicates results. Every time the automation runs, it generates an **Extent Report** located in `/test-output/ExtentReport.html`. 
- **Dashboards:** Visual pie charts for Pass/Fail ratios.
- **StackTrace logs:** Detailed error messages for any failures.
- **Platform Info:** Automatically logs the OS, Java version, and Timestamp of the run.

---

## 📂 Project Organization
```text
QA-Suite/
├── manual-testing/          ← Strategy & Manual Cases
├── automation/              ← The Maven Framework
│   ├── src/main/java/pages  ← POM (OrangeHRM & Swag Labs)
│   ├── src/test/java/utils  ← Listeners & Report Managers
│   ├── src/test/java/tests  ← UI Tests (HRM & E-Commerce)
│   ├── src/test/java/api    ← API Test Classes
│   └── pom.xml              ← Central Dependencies
├── performance-testing/     ← JMeter .jmx Scripts
└── README.md                ← Project Setup Guide
```

---

## 🚀 How to Execute
1. **To run UI/API Tests:** Open the `automation` folder in IntelliJ and run `testng.xml`.
2. **To View Reports:** Open `automation/test-output/ExtentReport.html` in Chrome.
3. **To see Manual Work:** Review the `.csv` and `.md` files in the `manual-testing` folder.

**This project represents a complete, professional QA ecosystem ready for real-world deployment.** 🏁🔥
