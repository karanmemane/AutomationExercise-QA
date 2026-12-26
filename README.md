# AutomationExercise-QA

End-to-end **UI & API Test Automation Framework** for the [AutomationExercise](https://automationexercise.com/) e-commerce platform, structured across the full QA lifecycle.

---

## Tech Stack

- **Language:** Java 21
- **UI Automation:** Selenium WebDriver 4
- **Test Framework:** TestNG
- **API Automation:** RestAssured & Postman
- **Build & Execution:** Maven (`maven-surefire-plugin`)

---

## Project Structure

```text
AutomationExercise-QA/
├── 01-Requirements/      # Project requirements & scope
├── 02-Test-Plan/         # Test strategy and planning documents
├── 03-Test-Cases/        # Manual & API test cases
├── 04-Bug-Reports/       # Defect tracking and bug reports
├── 05-Automation/        # Java + Selenium + TestNG + RestAssured framework
│   ├── src/test/java/
│   │   └── com/karan/automation/
│   │       ├── api/      # RestAssured API tests
│   │       └── tests/    # 26+ UI end-to-end TestNG tests
│   ├── pom.xml
│   └── testng.xml
├── 06-Reports/           # Test execution reports
├── 07-CI-CD/             # CI/CD configuration & notes
└── postman/              # Postman collections & environments
```

---

## Test Coverage

- **UI End-to-End Tests (`TestCaseTest01` – `TestCaseTest26`):** User registration, login/logout, product search, cart & checkout flows, subscription, contact form, and account management.
- **API Tests (`ApiTest2` & Postman):** REST API request validation and response verification.

---

## Prerequisites

- **Java JDK 21+**
- **Apache Maven 3.8+**
- **Google Chrome** (or compatible browser)

---

## How to Run Tests

Navigate to the automation module and run the TestNG suite via Maven:

```bash
cd 05-Automation
mvn test
```

To run a specific test class:

```bash
cd 05-Automation
mvn test -Dtest=TestCaseTest01
```
