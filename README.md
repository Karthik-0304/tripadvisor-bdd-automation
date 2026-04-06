# ✈️ TripAdvisor BDD Automation Framework

<p align="center">
  <img src="https://img.shields.io/badge/Java-17+-orange?style=for-the-badge&logo=openjdk&logoColor=white"/>
  <img src="https://img.shields.io/badge/Selenium-WebDriver-43B02A?style=for-the-badge&logo=selenium&logoColor=white"/>
  <img src="https://img.shields.io/badge/Cucumber-BDD-23D96C?style=for-the-badge&logo=cucumber&logoColor=white"/>
  <img src="https://img.shields.io/badge/TestNG-Runner-red?style=for-the-badge"/>
  <img src="https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white"/>
  <img src="https://img.shields.io/badge/Gherkin-4.4%25-brightgreen?style=for-the-badge"/>
</p>

<p align="center">
  An end-to-end BDD automation framework for the <strong>TripAdvisor</strong> website, built with <strong>Selenium WebDriver</strong>, <strong>Cucumber</strong>, <strong>TestNG</strong>, and <strong>Java</strong> — featuring human-readable Gherkin test scenarios and a clean Page Object Model structure.
</p>

---

## 📑 Table of Contents
- [Overview](#-overview)
- [Tech Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [Prerequisites](#-prerequisites)
- [Setup & Run](#-setup--run)
- [Test Scenarios](#-test-scenarios)
- [Execution Flow](#-execution-flow)
- [Key Features](#-key-features)

---

## 🔍 Overview

This framework automates core user workflows on the **TripAdvisor website** using a **Behaviour Driven Development (BDD)** approach. Test scenarios are written in **Gherkin language** — making them readable by developers, testers, and business stakeholders alike.

The project demonstrates industry best practices including Page Object Model (POM), clean step definition mapping, and structured test suite management with TestNG.

---

## 🛠 Tech Stack

| Technology        | Purpose                          |
|-------------------|----------------------------------|
| Java              | Core programming language        |
| Selenium WebDriver| Web browser automation           |
| Cucumber          | BDD framework                    |
| TestNG            | Test execution and runner        |
| Maven             | Build and dependency management  |
| Gherkin           | Human-readable test scenario language |
| Git & GitHub      | Version control                  |

**Languages:** Java 95.6% · Gherkin 4.4%

---

## 📁 Project Structure

```
tripadvisor-bdd-automation/
├── src/
│   └── test/
│       ├── java/
│       │   ├── base/
│       │   │   └── BaseTest.java
│       │   ├── pages/
│       │   │   └── TripAdvisorPage.java
│       │   ├── stepdefinitions/
│       │   │   └── TripAdvisorSteps.java
│       │   └── runners/
│       │       └── TestRunner.java
│       └── resources/
│           └── features/
│               └── tripadvisor.feature
├── pom.xml
└── README.md
```

---

## ✅ Prerequisites

- Java JDK 17+
- Apache Maven 3.8+
- Google Chrome (latest)
- IntelliJ IDEA or Eclipse

---

## ⚙️ Setup & Run

**1. Clone the repository**
```
git clone https://github.com/Karthik-0304/tripadvisor-bdd-automation.git
cd tripadvisor-bdd-automation
```

**2. Install dependencies**
```
mvn clean install
```

**3. Run tests**
```
mvn test
```

Or run the `TestRunner.java` class directly from your IDE.

---

## 🧪 Test Scenarios

Scenarios are written in Gherkin and cover core TripAdvisor workflows:

| Scenario                            | Description                                      |
|-------------------------------------|--------------------------------------------------|
| Search for hotels                   | Search for hotels in a given city and validate results |
| Navigate to a place listing         | Click on a result and verify the listing details |
| Search with no results              | Validate empty state for an invalid search query |
| Filter search results               | Apply filters and verify filtered results appear |

**Sample Feature File:**
```gherkin
Feature: TripAdvisor Search

  Scenario: Search for hotels in a city
    Given User opens TripAdvisor website
    When User searches for "Hotels in Chennai"
    Then Search results should be displayed
    And Each result should contain "Chennai"
```

---

## 🔄 Execution Flow

```
Feature File (Gherkin)
        ↓
Step Definitions (Java)
        ↓
Page Object Classes
        ↓
Selenium WebDriver
        ↓
Browser Execution
        ↓
TestNG Reports
```

---

## 💡 Key Features

- ✅ BDD approach — Gherkin scenarios readable by all stakeholders
- ✅ Page Object Model for maintainable, reusable code
- ✅ Clean separation of test logic and UI locators
- ✅ TestNG for structured suite execution and reporting
- ✅ Maven for streamlined dependency management
- ✅ Easy to extend with new feature files and step definitions

---

<p align="center">Made with ❤️ by <a href="https://github.com/Karthik-0304">Karthik Sivakumar</a> · <a href="https://www.linkedin.com/in/karthik-s-772930248/">LinkedIn</a></p>
