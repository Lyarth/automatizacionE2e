#language: en

Feature: The user wants to buy two products in the e-commerce
  @test1
  Scenario Outline: Buy products
    Given The user go to e-commerce page
    When Select two products
      | product_one   | type_product_one    | product_two   | type_product_two   |
      | <product_one> | <type_product_one>  | <product_two> | <type_product_two> |
    Then The user verify selected products, fill buy form and finish buy
      | price_product_one   | price_product_two   | name   | country   | city   | credit_card   | month   | year   |
      | <price_product_one> | <price_product_two> | <name> | <country> | <city> | <credit_card> | <month> | <year> |

    Examples:
      | product_one           | type_product_one | type_product_two | product_two | price_product_one | price_product_two  | name     | country        | city     | credit_card       | month  | year |
      |  Samsung galaxy s6    |  Phones          |  Laptop          | MacBook Pro |  360              | 1100               | Jose     | Ecuador        | Quito    | 5280123412341234  | March  | 2026 |
