describe("Task 2 - Custom Commands", () => {

  beforeEach(() => {
    cy.visit("/");
  });

  it("TC12 - Valid login using custom command", () => {

    cy.login();

    cy.location("pathname")
      .should("eq", "/inventory.html");

    cy.get('[data-test="title"]')
      .should("have.text", "Products");

  });

  it("TC13 - Invalid login using custom command", () => {

    cy.login("standard_user", "wrong_password");

    cy.get('[data-test="error"]')
      .should("be.visible")
      .and(
        "contain.text",
        "Username and password do not match"
      );

  });

});