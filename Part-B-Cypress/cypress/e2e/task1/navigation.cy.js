describe("Task 1 - Navigation Tests", () => {

  it("TC04 - Navigate using the side menu", () => {

    cy.visit("/");

    cy.get('[data-test="username"]')
      .type("standard_user");

    cy.get('[data-test="password"]')
      .type("secret_sauce");

    cy.get('[data-test="login-button"]').click();

    cy.get('[data-test="shopping-cart-link"]')
      .click();

    cy.get("#react-burger-menu-btn").click();

    cy.get("#inventory_sidebar_link")
      .should("be.visible")
      .click();

    cy.location("pathname")
      .should("eq", "/inventory.html");

    cy.get('[data-test="title"]')
      .should("have.text", "Products");

  });

  it("TC05 - Navigate between two different pages", () => {

    cy.visit("/");

    cy.get('[data-test="username"]')
      .type("standard_user");

    cy.get('[data-test="password"]')
      .type("secret_sauce");

    cy.get('[data-test="login-button"]').click();

    cy.get('[data-test="title"]')
      .should("have.text", "Products");

    cy.url()
      .should("include", "/inventory.html");

    cy.get('[data-test="shopping-cart-link"]')
      .click();

    cy.get('[data-test="title"]')
      .should("have.text", "Your Cart");

    cy.url()
      .should("include", "/cart.html");

  });

});