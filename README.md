# 🚀 Dual-Site QA Automation Suite (HRM & E-Commerce)

Welcome to the **Dual-Site QA Automation Suite**! This project is a professional-grade testing demonstration for two distinct web domains: **OrangeHRM** (Human Resource Management) and **Swag Labs** (E-Commerce).

It is designed to be **beginner-friendly**, covering Manual, Automation, API, and Performance testing.

---

## 📁 Project Structure

```text
QA-Suite/
├── manual-testing/          ← Manual Test Plan, 50+ Test Cases, Bug Reports
├── automation/              ← Unified Selenium + REST Assured (Java)
│   ├── src/main/java/pages  ← POM (OrangeHRM & Swag Labs Pages)
│   ├── src/test/java/tests  ← UI Tests (Login, Registration, Checkout, Functional)
│   ├── src/test/java/api    ← API Tests (REST Assured)
│   └── pom.xml              ← Project dependencies
├── performance-testing/     ← Apache JMeter scripts (.jmx)
├── Full_Project_Report.md   ← Master Technical Summary
└── README.md                ← You are here!
```

---

## 🛠️ Tech Stack & Tools

| Category      | Tool / Technology |
| ------------- | ----------------- |
| **Manual**    | Excel / CSV       |
| **UI Auto**   | Selenium + Java   |
| **Framework** | TestNG + Maven    |
| **API**       | REST Assured      |
| **Perf**      | Apache JMeter     |
| **Reporting** | Extent Reports    |

---

## 🚀 Getting Started (Beginner Guide)

### 1. Manual Testing
Start by reviewing the [TestPlan.md](manual-testing/TestPlan.md) and [TestCases.csv](manual-testing/TestCases.csv). These documents outline **how** to test the system manually and provide 50+ scenarios to follow.

### 2. Automation Testing (UI & API)
The automation code is located in the `automation/` folder.
- **Prerequisites:** Install [Java 11](https://adoptium.net) and [IntelliJ IDEA](https://www.jetbrains.com/idea/download/).
- **To Run:**
  1. Open the `automation` folder in IntelliJ.
  2. Wait for Maven to download dependencies.
  3. Right-click any test in `src/test/java` and select **Run**.
  4. Alternatively, run `mvn test` in the terminal to execute the entire suite.

### 3. API Testing
We use **REST Assured** to test public APIs (Reqres.in). These tests verify if the backend is working correctly without needing a browser.
- Located in: `automation/src/test/java/api/ApiTest.java`

### 4. Performance Testing
We use **Apache JMeter** to simulate 100 concurrent users hitting the Login page.
- **To Run:** Open the `.jmx` file in the `performance-testing/` folder using JMeter.

---

## 📊 Key Features Implemented
- **Page Object Model (POM):** Clean and reusable code structure.
- **Comprehensive Coverage:** From valid logins to complex employee registrations.
- **Unified Suite:** Both UI and API tests in a single Maven project.
- **Ready for GitHub:** Standard folder structure for a professional portfolio.

---

## 👤 Author
**QA Engineer** | Dual-Site Automation Project (OrangeHRM & Swag Labs)
# QA-Project-1
