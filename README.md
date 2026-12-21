# AST Final Lab Project

## Course Information

- Course: Automated Software Testing
- Course Code: CSE482
- University: COMSATS University Islamabad, Lahore Campus
- Program: BS Software Engineering

## Project Overview

This project demonstrates automated software testing
using Cucumber, Cypress, and DVWA.

## Part A - Cucumber BDD Testing

- Java 21
- Maven
- Cucumber 7
- JUnit 5
- PicoContainer
- Gherkin feature specifications
- Scenario Outline and DataTable
- Custom parameter types
- Hooks and tags
- HTML and JSON reporting
- Rule keyword bonus

Test Results: 21/21 Passed

## Part B - Cypress E2E Testing

- JavaScript
- Cypress 14.5.0
- Functional UI testing
- Assertions and aliases
- Custom commands
- beforeEach hooks
- Bonus test cases

Test Results: 17/17 Passed

## Part C - DVWA Penetration Testing

## Part C - DVWA Penetration Testing

**Security Level:** High  
**Module:** SQL Injection  
**Environment:** Localhost (XAMPP)

### Tools Used
- DVWA (Damn Vulnerable Web Application)
- XAMPP
- Apache and MariaDB 10.11.16
- phpMyAdmin
- Google Chrome

### Testing Activities
- **Stage 1:** Access Mapping and PHP Source Code Analysis
- **Stage 2:** SQL Injection Vulnerability Confirmation
- **Stage 3:** SQL Query Column Count Identification
- **Stage 4:** Database Backend Identification
- **Stage 5:** Database Schema Enumeration using information_schema
- **Stage 6:** Blind Boolean-Based SQL Injection Demonstration
- **Stage 7:** UNION-Based SQL Injection Testing
- **Stage 8:** Password Hash Security Analysis

### Verified Findings
- DBMS: MariaDB 10.11.16
- Database Name: dvwa
- SQL Query Columns: 2
- Database Tables Identified: 4
- Users Table Columns Identified: 10
- Boolean True/False Testing: Successful
- UNION-Based SQL Injection Demonstration: Successful

### Documentation
The `Part-C-DVWA` folder contains the lab report with SQL queries, testing screenshots, observations, and theoretical answers.

**Report:** [Part C - DVWA Lab Report](Part-C-DVWA/PARTC-DVWA.docx)

**Note:** Full credential extraction and password-cracking results should be marked complete only after they have been performed and documented in the local lab.

## Overall Automated Test Results

| Part | Total | Passed | Failed |
|------|-------|--------|--------|
| Part A | 21 | 21 | 0 |
| Part B | 17 | 17 | 0 |
| Total | 38 | 38 | 0 |

Success Rate: 100%

## Documentation

- [Part A - Cucumber](Part-A-Cucumber/README.md)
- [Part B - Cypress](Part-B-Cypress/README.md)

Each project folder contains its implementation,
execution instructions, and testing evidence.