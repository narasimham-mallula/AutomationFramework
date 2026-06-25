# Hybrid Test Automation Framework

A scalable hybrid automation framework developed using Java, Selenium, Playwright, REST Assured, TestNG and TypeScript following Page Object Model (POM) and industry best practices.


# Architecture Diagram
                                    
                                                        AutomationFramework
                                                               │
                                            ┌──────────────────┴──────────────────┐
                                            │                                     │
                                      Java Framework                     Playwright Framework
                                            │                                     │
                                            ├── Selenium                         ├── Playwright
                                            ├── REST Assured                     ├── TypeScript
                                            ├── TestNG                           ├── Page Objects
                                            ├── Cucumber                         ├── Base Test
                                            ├── Allure                           └── Playwright Report
                                            └── API Utilities


## Tech Stack

### UI Automation (Java)

* Java
* Selenium WebDriver
* TestNG
* Maven

### UI Automation (Playwright)

* Playwright
* TypeScript

### API Automation

* REST Assured
* Jackson
* POJO Serialization & Deserialization

### Reporting

* Allure Report
* Playwright HTML Report

### CI/CD

* Jenkins

## Project Structure

##  Project Structure

                          AutomationFramework
                          │
                          ├── java-framework
                          │   ├── src
                          │   │   ├── test
                          │   │   │   ├── java
                          │   │   │   │   ├── api
                          │   │   │   │   ├── pages
                          │   │   │   │   ├── utils
                          │   │   │   │   ├── base
                          │   │   │   │   ├── config
                          │   │   │   │   └── runners
                          │   │   │   └── resources
                          │   │
                          │   └── pom.xml
                          │
                          ├── playwright-framework
                          │   ├── src
                          │   │   ├── base
                          │   │   ├── config
                          │   │   ├── constants
                          │   │   ├── factory
                          │   │   ├── pages
                          │   │   └── tests
                          │   │
                          │   ├── playwright.config.ts
                          │   ├── package.json
                          │   └── tsconfig.json
                          │
                          └── README.md

##  Framework Features

### Java Framework

- Selenium WebDriver
- REST Assured API Automation
- TestNG
- Page Object Model (POM)
- Base Page
- Base Test
- Factory Pattern
- Request & Response Specifications
- Configuration Management
- JSON Utilities
- Retry Mechanism
- Allure Reporting

### Playwright Framework

- Playwright with TypeScript
- Page Object Model (POM)
- Base Page
- Browser Factory
- Configuration Management
- Constants
- Playwright HTML Report

### Design Principles

- Modular Architecture
- Reusable Components
- Easy Maintenance
- Scalable Framework Structure

##  Execution

### Clone Repository

```bash
git clone https://github.com/narasimham-mallula/AutomationFramework.git
```
---
### Java Framework
```bash
cd java-framework
mvn clean test
```
---
### Playwright Framework
```bash
cd playwright-framework
npm install
npx playwright install
npx playwright test
```
---
### Playwright HTML Report

```bash
npx playwright show-report
```
---
### Allure Report

```bash
allure serve allure-results
```
## Reports

The framework currently supports:

-  Allure Report (Java Framework)
-  Playwright HTML Report (Playwright Framework)

Future Enhancements:

- Jenkins Build Reports
- Email Execution Summary
- Extent Report Integration (Optional)

## Roadmap

The framework is under active development.

Planned enhancements:

- Jenkins CI/CD Pipelines
- Cross-Browser Execution
- Environment Support (QA/UAT/PROD)
- Screenshots on Failure
- API ↔ UI Cross Validation
- Parallel Execution
- Docker Integration
