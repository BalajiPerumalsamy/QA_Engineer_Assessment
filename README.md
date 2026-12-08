# QA_Engineer_Assessment
# OrangeHRM Automation Testing Framework

 Project Overview

This project automates key functionalities of the OrangeHRM Demo Application using Selenium WebDriver, Java, TestNG, Maven, and Page Object Model (POM).
The framework is designed to ensure maintainability, scalability, and detailed reporting through Extent Reports and TestNG Listeners.

Application Under Test

OrangeHRM Demo Application

URL: https://opensource-demo.orangehrmlive.com/

Login Credentials:

* Username: Admin
* Password: admin123

 Technologies Used

* Java
* Selenium WebDriver
* TestNG
* Maven
* Page Object Model (POM)
* Extent Reports
* TestNG Listeners
* Git & GitHub

 Framework Design

The framework follows the Page Object Model (POM) design pattern.

Components:

* Base Class

  * Browser initialization
  * Driver management
  * Common reusable methods

* Page Classes

  * LoginPage
  * CandidatePage
  * SearchCandidatePage

* Test Classes

  * LoginTest
  * AddCandidateTest
  * SearchCandidateTest

* Utilities

  * Screenshot Capture
  * Wait Utilities
  * Configuration Handling

* Reporting

  * Extent Reports
  * TestNG Reports

* Listener

  * Captures test execution status
  * Takes screenshots on failure
  * Updates Extent Report automatically


Test Scenarios Automated

Positive Test Cases

 Login Page Test

* Verify successful login with valid username and password.

 Add Candidate Test

* Verify candidate can be added successfully with valid details.

  Search Candidate Test

* Verify added candidate can be searched successfully.



 Negative Test Cases

 Login Page Test

* Verify login fails with invalid credentials.

 Add Candidate Mandatory Field Validation

* Verify system displays validation message when mandatory fields are empty.

 First Name Mandatory Field Test

* Verify candidate cannot be added without First Name.

 Last Name Mandatory Field Test

* Verify candidate cannot be added without Last Name.

 Email Mandatory Field Test

* Verify candidate cannot be added without Email ID.



## Project Structure

```
QA_Engineer_Assessment
├── Screenshots
│   ├── verifyAddCandidate.png
│   └── verifyLogin.png
├── src
│   ├── main
│   │   ├── java/com
│   │   │   ├── BasePage
│   │   │   │   └── BaseClass.java
│   │   │   └── orangeHRMPages
│   │   │       ├── CandidatePage.java
│   │   │       ├── Login_Page.java
│   │   │       └── SearchPage.java
│   │   └── resources
│   │       └── Input_Data
│   └── test/java/com
│       ├── listeners
│       │   └── MyListener.java
│       ├── negativeTests
│       │   ├── AddCandidateMandatoryFieldTest.java
│       │   ├── EmailIDMandatoryFiledTest.java
│       │   ├── FirstNameMandatoryTest.java
│       │   ├── LastNameMandatoryFiledTest.java
│       │   └── LoginPageTest.java
│       ├── positiveTests
│       │   ├── CandidatePageTest.java
│       │   ├── LoginPageTest.java
│       │   └── SearchPageTest.java
│       └── reports
│           └── ReportManager.java
├── ExtentReport.html
├── Testng.xml
├── pom.xml
├── .gitignore
└── README.md
```


 How to Run

1. Clone the repository

git clone <repository-url>

2. Open the project in IntelliJ IDEA or Eclipse

3. Update Maven dependencies

mvn clean install

4. Execute TestNG Suite

mvn test

or run testng.xml file directly.


 Reports

After execution:

* Extent Report will be generated in:
  /Reports/ExtentReport.html

* TestNG Report will be generated in:
  /test-output/index.html



 Features

* Page Object Model (POM)
* Reusable Methods
* Cross Browser Support Ready
* Screenshot on Failure
* Extent Reporting
* TestNG Listener Integration
* Maven Build Management
* Scalable Framework Structure



Author

Balaji P
QA Automation Engineer

Selenium | Java | TestNG | Maven | Automation Testing
