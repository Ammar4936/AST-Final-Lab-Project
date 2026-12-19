# Shopping Cart BDD Testing

## Project Information

- Course: Automated Software Testing (CSE482)
- Project: Final Lab Project - Part A
- Framework: Cucumber BDD

## Description

This project demonstrates Behaviour Driven Development
using Cucumber and JUnit 5 for a shopping cart system.

## Technologies

- Java 21
- Maven
- Cucumber 7
- JUnit 5
- PicoContainer
- Visual Studio Code

## Prerequisites

- Java JDK 17 or higher
- Apache Maven
- Git

## Task 1

- Gherkin feature specifications
- Cucumber step definitions
- Shopping cart implementation
- Positive and negative scenarios
- Quantity and shipping validations

## Task 2

- Background
- Scenario Outline and Examples
- DataTable using asMaps()
- Custom money ParameterType
- Before, After and AfterStep hooks
- Smoke, regression and negative tags
- Shared World using PicoContainer
- Expected exception handling
- HTML and JSON reporting
- Rule keyword for scenario grouping

## Run All Tests

```bash
mvn clean test
```

## Run Smoke Tests

```bash
mvn test "-Dcucumber.filter.tags=@smoke"
```

## Run Regression Tests

```bash
mvn test "-Dcucumber.filter.tags=@regression"
```

## Run Negative Tests

```bash
mvn test "-Dcucumber.filter.tags=@negative"
```

## Exclude Negative Tests

```bash
mvn test "-Dcucumber.filter.tags=not @negative"
```

## Reports

HTML report:

reports/cucumber-report.html

JSON report:

reports/cucumber-report.json

## Screenshots

The screenshots directory contains test execution evidence,
undefined-step snippets and tag-based execution results.