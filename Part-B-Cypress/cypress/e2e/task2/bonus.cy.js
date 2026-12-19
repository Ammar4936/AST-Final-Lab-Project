describe("Bonus Cypress Tests", () => {

  beforeEach(() => {
    cy.visit("/");
    cy.login();
  });

  it("TC14 - Verify product image visibility", () => {

    cy.get(".inventory_item_img img")
      .first()
      .should("be.visible");

  });

  it("TC15 - Sort products by price", () => {

    cy.get('[data-test="product-sort-container"]')
      .select("lohi");

    cy.get('[data-test="product-sort-container"]')
      .should("have.value", "lohi");

    cy.get('[data-test="inventory-item-price"]')
      .should(($prices) => {

        const actualPrices = [...$prices].map(
          (element) =>
            Number(element.innerText.replace("$", ""))
        );

        const sortedPrices = [...actualPrices]
          .sort((a, b) => a - b);

        expect(actualPrices)
          .to.deep.equal(sortedPrices);

      });

  });

  it("TC16 - Logout successfully", () => {

    cy.get("#react-burger-menu-btn").click();

    cy.get("#logout_sidebar_link")
      .should("be.visible")
      .click();

    cy.get('[data-test="login-button"]')
      .should("be.visible");

    cy.location("pathname").should("eq", "/");

  });

  it("TC17 - Find product and capture screenshot", () => {

    cy.contains("Sauce Labs Backpack")
      .should("be.visible");

    cy.screenshot("bonus-products-page");

  });

});