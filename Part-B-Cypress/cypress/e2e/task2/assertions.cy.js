describe("Task 2 - Assertion Practice", () => {

  beforeEach(() => {
    cy.visit("/");
  });

  it("TC07 - Verify login button visibility", () => {

    cy.get('[data-test="login-button"]')
      .should("be.visible");

  });

  it("TC08 - Verify products heading text", () => {

    cy.login();

    cy.get('[data-test="title"]')
      .should("have.text", "Products");

  });

  it("TC09 - Verify password field attribute", () => {

    cy.get('[data-test="password"]')
      .should("have.attr", "type", "password");

  });

  it("TC10 - Verify error message does not exist", () => {

    cy.login();

    cy.get('[data-test="title"]')
      .should("have.text", "Products");

    cy.get('[data-test="error"]')
      .should("not.exist");

  });

});