Feature: Shopping Cart
  As a customer
  I want to manage items in my shopping cart
  So that I can purchase products with correct pricing

  Background:
    Given the cart is empty

  Rule: Shopping cart items can be managed correctly

    @smoke @regression
    Scenario: Add one item to the cart
      When I add 1 "Pen" to the cart
      Then the quantity of "Pen" should be 1
      And the subtotal should be 2.0

    @smoke @regression
    Scenario: Add the same item twice
      When I add 2 "Pen" to the cart
      And I add 3 "Pen" to the cart
      Then the quantity of "Pen" should be 5

    @regression
    Scenario: Remove an item from the cart
      When I add 1 "Notebook" to the cart
      And I remove "Notebook" from the cart
      Then the quantity of "Notebook" should be 0

    @smoke @regression
    Scenario: Empty cart total
      Then the total should be 0.0

    @regression
    Scenario: Calculate subtotal of mixed items
      When I add 2 "Pen" to the cart
      And I add 3 "Notebook" to the cart
      And I add 1 "Backpack" to the cart
      Then the subtotal should be 59.0

    @regression
    Scenario: Add multiple items using a DataTable
      When the customer adds these items
        | item       | quantity |
        | Pen        | 2        |
        | Notebook   | 3        |
        | Backpack   | 1        |
        | Headphones | 1        |
      Then the subtotal is $119.00
      And the final total is $119.00

  Rule: Shipping and discounts follow pricing rules

    @smoke @regression
    Scenario: Charge shipping below threshold
      When I add 1 "Backpack" to the cart
      Then the shipping should be 5.0

    @smoke @regression
    Scenario: Free shipping above threshold
      When I add 1 "Headphones" to the cart
      Then the shipping should be 0.0

    @regression
    Scenario Outline: Calculate discounts and shipping
      When the customer adds these items
        | item       | quantity     |
        | <item1>    | <quantity1>  |
        | <item2>    | <quantity2>  |
      And I apply discount code "<code>"
      Then the subtotal should be <subtotal>
      And the discount should be <discount>
      And the discounted subtotal should be <discounted>
      And the shipping should be <shipping>
      And the total should be <total>

      Examples:
        | item1      | quantity1 | item2    | quantity2 | code   | subtotal | discount | discounted | shipping | total |
        | Backpack   | 1         | Notebook | 2         | SAVE10 | 50.0     | 5.0      | 45.0       | 5.0      | 50.0  |
        | Backpack   | 2         | Pen      | 10        | SAVE20 | 100.0    | 20.0     | 80.0       | 0.0      | 80.0  |
        | Headphones | 1         | Notebook | 2         | SAVE20 | 70.0     | 0.0      | 70.0       | 0.0      | 70.0  |
        | Notebook   | 8         | Pen      | 5         | SAVE20 | 50.0     | 0.0      | 50.0       | 0.0      | 50.0  |
        | Notebook   | 5         | Pen      | 10        | SAVE20 | 45.0     | 0.0      | 45.0       | 5.0      | 50.0  |
        | Backpack   | 1         | Pen      | 8         | SAVE10 | 56.0     | 5.6      | 50.4       | 0.0      | 50.4  |

    @regression
    Scenario: SAVE20 at a subtotal of exactly 99 dollars
      When the customer adds these items
        | item       | quantity |
        | Headphones | 1        |
        | Notebook   | 7        |
        | Pen        | 2        |
      And I apply discount code "SAVE20"
      Then the subtotal is $99.00
      And the discount should be 0.0
      And the final total is $99.00

    @regression
    Scenario: Shipping just below the 50 dollar threshold
      When the customer adds these items
        | item     | quantity |
        | Notebook | 9        |
        | Pen      | 2        |
      Then the subtotal is $49.00
      And the shipping charge is $5.00
      And the final total is $54.00

  Rule: Invalid shopping cart actions are rejected

    @negative @regression
    Scenario: Reject zero quantity
      When I try to add 0 "Pen" to the cart
      Then I should receive the error "Quantity must be at least 1"
      And the quantity of "Pen" should be 0

    @negative @regression
    Scenario: Reject an eleventh unit
      When I add 10 "Pen" to the cart
      And I try to add 1 "Pen" to the cart
      Then I should receive the error "Maximum quantity is 10"
      And the quantity of "Pen" should be 10

    @negative @regression
    Scenario: Removed item must not exist in the cart
      When I add 1 "Notebook" to the cart
      Then the quantity of "Notebook" should be 1
      When I remove "Notebook" from the cart
      Then the quantity of "Notebook" should be 0
      But "Notebook" should not be in the cart

    @negative @regression
    Scenario Outline: Reject invalid discount codes
      When I add 1 "Backpack" to the cart
      And I try to apply discount code "<code>"
      Then I should receive the error "Invalid code"
      And the discount should be 0.0

      Examples:
        | code    |
        | INVALID |
        | SAVE50  |