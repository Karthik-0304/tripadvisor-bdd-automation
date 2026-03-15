# 🌍 TripAdvisor BDD Automation Framework

🚀 Automated UI testing project for TripAdvisor using **Selenium WebDriver + Cucumber BDD + TestNG**.  
This project demonstrates how Behavior Driven Development (BDD) can be used to automate web application testing with readable test scenarios written in **Gherkin language**.

---

## 📌 Project Overview

This automation framework tests core functionalities of the **TripAdvisor website** using a BDD approach.

The framework follows industry best practices such as:

✔ Page Object Model (POM)  
✔ BDD with Cucumber (Feature Files + Step Definitions)  
✔ TestNG Test Runner  
✔ Selenium WebDriver for browser automation  
✔ Maven for dependency management  
✔ Modular and maintainable project structure

---

## 🧰 Tech Stack

| Technology | Purpose |
|------------|--------|
| Java | Programming Language |
| Selenium WebDriver | Web browser automation |
| Cucumber | Behavior Driven Development (BDD) |
| TestNG | Test execution framework |
| Maven | Build & dependency management |
| Gherkin | Writing readable test scenarios |
| GitHub | Version control & repository hosting |

---

## 🧪 Test Scenario Covered

Example automated scenario:

- Open TripAdvisor website
- Search for hotels or places
- Validate search results
- Navigate to the selected result
- Verify page details

---

## 📂 Project Structure

```
tripadvisor-bdd-automation
│
├── src
│   ├── test
│   │   ├── java
│   │   │   ├── base
│   │   │   │   └── BaseTest.java
│   │   │   │
│   │   │   ├── pages
│   │   │   │   └── TripAdvisorPage.java
│   │   │   │
│   │   │   ├── stepdefinitions
│   │   │   │   └── TripAdvisorSteps.java
│   │   │   │
│   │   │   └── runners
│   │   │       └── TestRunner.java
│   │   │
│   │   └── resources
│   │       └── features
│   │           └── tripadvisor.feature
│
├── pom.xml
└── README.md
```

---

## 📝 Feature File Example

```
Feature: TripAdvisor Search

Scenario: Search for a place in TripAdvisor
  Given User opens TripAdvisor website
  When User searches for "Hotels in Chennai"
  Then Search results should be displayed
```

---

## ⚙️ Prerequisites

Before running this project, install:

- Java JDK 17+
- Maven
- Chrome Browser
- IntelliJ IDEA / Eclipse

---

## ▶️ How to Run the Project

### 1️⃣ Clone the Repository

```
git clone https://github.com/Karthik-0304/tripadvisor-bdd-automation.git
```

### 2️⃣ Navigate to Project Folder

```
cd tripadvisor-bdd-automation
```

### 3️⃣ Install Dependencies

```
mvn clean install
```

### 4️⃣ Run Test Cases

```
mvn test
```

Or run the **TestRunner class** from your IDE.

---

## 📊 Test Execution Flow

```
Feature File
      ↓
Step Definitions
      ↓
Page Object Classes
      ↓
Selenium WebDriver
      ↓
Browser Execution
```

---

## 🎯 Framework Design

The framework is built using **Page Object Model (POM)** to improve:

- Code reusability
- Test maintainability
- Separation of test logic and UI locators

Each page of the application is represented as a **separate class**.

---

## 📸 Sample Output

After execution, the test results will display:

✔ Passed scenarios  
✔ Failed scenarios  
✔ Execution logs  

Test reports can be viewed in the **TestNG reports folder**.

---

## 💡 Key Highlights

✔ Industry standard automation framework  
✔ Clean project structure  
✔ Easy to scale and maintain  
✔ BDD readable test cases  
✔ Reusable Page Object classes

---

## 👨‍💻 Author

**Karthik S**

🔗 GitHub:  
https://github.com/Karthik-0304

---

⭐ If you found this project useful, please consider giving it a **star** on GitHub!
