describe("Task 1 - Login Tests", () => {

  it("TC01 - Login with valid credentials", () => {

    cy.visit("/");

    cy.get('[data-test="username"]')
      .type("standard_user");

    cy.get('[data-test="password"]')
      .type("secret_sauce");

    cy.get('[data-test="login-button"]').click();

    cy.url().should("include", "/inventory.html");

    cy.get('[data-test="title"]')
      .should("have.text", "Products");

  });

  it("TC02 - Login with incorrect password", () => {

    cy.visit("/");

    cy.get('[data-test="username"]')
      .type("standard_user");

    cy.get('[data-test="password"]')
      .type("wrong_password");

    cy.get('[data-test="login-button"]').click();

    cy.get('[data-test="error"]')
      .should("be.visible")
      .and(
        "contain.text",
        "Username and password do not match"
      );

  });

  it("TC03 - Login with empty credentials", () => {

    cy.visit("/");

    cy.get('[data-test="login-button"]').click();

    cy.get('[data-test="error"]')
      .should("be.visible")
      .and("contain.text", "Username is required");

  });

});