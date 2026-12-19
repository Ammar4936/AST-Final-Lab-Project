package shop;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.ParameterType;
import io.cucumber.datatable.DataTable;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class CartSteps {

    private final World world;

    public CartSteps(World world) {
        this.world = world;
    }

    @ParameterType("\\$\\d+(?:\\.\\d{1,2})?")
    public double money(String value) {

        return Double.parseDouble(
            value.replace("$", "")
        );
    }

    @Given("the cart is empty")
    public void theCartIsEmpty() {

        world.reset();
    }

    @When("I add {int} {string} to the cart")
    public void addItem(int quantity, String item) {

        world.cart.addItem(item, quantity);
    }

    @When("I remove {string} from the cart")
    public void removeItem(String item) {

        world.cart.removeItem(item);
    }

    @When("the customer adds these items")
    public void addItems(DataTable table) {

        List<Map<String, String>> rows =
            table.asMaps(String.class, String.class);

        for (Map<String, String> row : rows) {

            String item = row.get("item");

            int quantity = Integer.parseInt(
                row.get("quantity")
            );

            world.cart.addItem(item, quantity);
        }
    }

    @Then("the quantity of {string} should be {int}")
    public void verifyQuantity(String item, int expected) {

        assertEquals(
            expected,
            world.cart.getQuantity(item)
        );
    }

    @Then("the subtotal should be {double}")
    public void verifySubtotal(double expected) {

        assertEquals(
            expected,
            world.cart.getSubtotal(),
            0.001
        );
    }

    @Then("the total should be {double}")
    public void verifyTotal(double expected) {

        assertEquals(
            expected,
            world.cart.getTotal(),
            0.001
        );
    }

    @Then("the shipping should be {double}")
    public void verifyShipping(double expected) {

        assertEquals(
            expected,
            world.cart.getShipping(),
            0.001
        );
    }

    @Then("{string} should not be in the cart")
    public void verifyItemAbsent(String item) {

        assertFalse(
            world.cart.containsItem(item)
        );
    }

    @When("I try to add {int} {string} to the cart")
    public void tryToAddItem(int quantity, String item) {

        world.caughtException = null;

        try {

            world.cart.addItem(item, quantity);

        } catch (IllegalArgumentException e) {

            world.caughtException = e;
        }
    }

    @Then("I should receive the error {string}")
    public void verifyError(String expected) {

        assertNotNull(
            world.caughtException,
            "Expected an exception"
        );

        assertEquals(
            expected,
            world.caughtException.getMessage()
        );
    }

    @When("I apply discount code {string}")
    public void applyDiscount(String code) {

        world.cart.applyDiscount(code);
    }

    @When("I try to apply discount code {string}")
    public void tryToApplyDiscount(String code) {

        world.caughtException = null;

        try {

            world.cart.applyDiscount(code);

        } catch (IllegalArgumentException e) {

            world.caughtException = e;
        }
    }

    @Then("the discount should be {double}")
    public void verifyDiscount(double expected) {

        assertEquals(
            expected,
            world.cart.getDiscount(),
            0.001
        );
    }

    @Then("the discounted subtotal should be {double}")
    public void verifyDiscountedSubtotal(double expected) {

        assertEquals(
            expected,
            world.cart.getDiscountedSubtotal(),
            0.001
        );
    }

    @Then("the subtotal is {money}")
    public void verifyMoneySubtotal(double expected) {

        assertEquals(
            expected,
            world.cart.getSubtotal(),
            0.001
        );
    }

    @Then("the final total is {money}")
    public void verifyMoneyTotal(double expected) {

        assertEquals(
            expected,
            world.cart.getTotal(),
            0.001
        );
    }

    @Then("the shipping charge is {money}")
    public void verifyMoneyShipping(double expected) {

        assertEquals(
            expected,
            world.cart.getShipping(),
            0.001
        );
    }

    @Then("no error should occur")
    public void verifyNoError() {

        assertNull(world.caughtException);
    }
}