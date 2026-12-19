# Cypress End-to-End Testing

## Project Information

- Course: Automated Software Testing (CSE482)
- Project: Final Lab Project - Part B
- Website: https://www.saucedemo.com
- Framework: Cypress 14.5.0

## Technologies

- JavaScript
- Node.js 23.1.0
- npm 10.9.0
- Cypress 14.5.0
- Visual Studio Code

## Installation

```bash
npm install
npx cypress verify
```

## Task 1 - Functional UI Testing

1. Login with valid credentials
2. Login with incorrect password
3. Login with empty credentials
4. Navigation using the side menu
5. Navigation between two different pages
6. Checkout form submission

## Task 2 - Advanced Cypress Testing

- Visibility assertions
- Text assertions
- Attribute assertions
- Negative assertions
- Element aliases
- Custom login commands
- beforeEach hooks

## Bonus Tests

1. Product image visibility
2. Product price sorting using a dropdown
3. Logout functionality
4. Product identification using cy.contains()
   and screenshot capture using cy.screenshot()

## Run Task 1

```bash
npx cypress run --spec "cypress/e2e/task1/*.cy.js"
```

## Run Task 2 Including Bonus

```bash
npx cypress run --spec "cypress/e2e/task2/*.cy.js"
```

## Run Bonus Tests

```bash
npx cypress run --spec "cypress/e2e/task2/bonus.cy.js"
```

## Run All Tests

```bash
npx cypress run
```

## Open Cypress GUI

```bash
npx cypress open
```

## Final Test Results

| Category | Total | Passed | Failed |
|----------|-------|--------|--------|
| Task 1   | 6     | 6      | 0      |
| Task 2   | 7     | 7      | 0      |
| Bonus    | 4     | 4      | 0      |
| Total    | 17    | 17     | 0      |

Success Rate: 100%

## Screenshots

All execution screenshots are available in the
screenshots directory.

The directory also contains a product page
screenshot generated using cy.screenshot().

## Learning Reflection

See REFLECTION.md for the challenges encountered
and solutions implemented during testing.