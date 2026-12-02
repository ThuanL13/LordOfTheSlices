package com.pizza.pricing;

import com.pizza.model.Crust;
import com.pizza.model.Pizza;
import com.pizza.model.PizzaSize;
import com.pizza.model.Topping;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;


class PizzaPricingTest {
   // Compares prices numerically, ignoring BigDecimal differences
    private void assertPrice(String expected, BigDecimal actual) {
       assertEquals(0, new BigDecimal(expected).compareTo(actual));
   }
    @Test
    void personalPizzaShouldHaveCorrectBasePrice() {
        Pizza pizza = new Pizza(PizzaSize.PERSONAL, Crust.THIN);
        assertPrice("8.50", pizza.getPrice());
    }
    @Test
    void extraMeatPortionShouldUseExtraPricing() {
        Pizza pizza = new Pizza(PizzaSize.MEDIUM, Crust.THIN);
        pizza.addTopping(Topping.PEPPERONI,2);
        // Assert: $12.00 base + $2.00 first portion + %1.00 extra = $15.00
        assertPrice("15.00", pizza.getPrice());
    }
    @Test
    void extraCheeseShouldUseExtraPricing() {
        Pizza pizza = new Pizza(PizzaSize.LARGE, Crust.THIN);
        pizza.addTopping(Topping.MOZZARELLA, 2);
        // $16.50 base + $2.25 first portion + $0.90 extra = $19.65
        assertPrice("19.65", pizza.getPrice());
    }
    @Test
    void regularToppingShouldNotIncreasePrice() {
        Pizza pizza = new Pizza(PizzaSize.PERSONAL, Crust.THIN);
        pizza.addTopping(Topping.MUSHROOMS,1);
        assertPrice("8.50", pizza.getPrice()); // Regular Toppings are included in base
    }
    @Test
    void stuffedCrustShouldAddOneDollar() {
        Pizza pizza = new Pizza(PizzaSize.PERSONAL, Crust.THIN);
        pizza.setStuffedCrust(true);
        // Assert $8.50 base + $1.00 stuffed crust = $9.50
        assertPrice("9.50", pizza.getPrice());
    }
}