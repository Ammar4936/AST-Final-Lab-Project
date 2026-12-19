describe("Task 2 - Alias Practice", () => {

  beforeEach(() => {
    cy.visit("/");
  });

  it("TC11 - Reuse username field with alias", () => {

    cy.get('[data-test="username"]')
      .as("usernameInput");

    cy.get("@usernameInput")
      .type("standard_user");

    cy.get("@usernameInput")
      .should("have.value", "standard_user");

    cy.get("@usernameInput").clear();

    cy.get("@usernameInput")
      .should("have.value", "");

    cy.get("@usernameInput")
      .type("standard_user");

    cy.get('[data-test="password"]')
      .type("secret_sauce");

    cy.get('[data-test="login-button"]').click();

    cy.get('[data-test="title"]')
      .should("have.text", "Products");

  });

});