package com.pizza;
import com.pizza.model.*;
import com.pizza.ui.DrinkMenu;
import com.pizza.ui.HomeMenu;
import com.pizza.ui.OrderMenu;
import com.pizza.ui.PizzaMenu;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {
    // Tests selecting New Order
    @Test
    void testHomeMenuNewOrder() {
        Scanner read = new Scanner("N\n");
        HomeMenu menu = new HomeMenu(read);
        assertEquals("N", menu.showMenu());
    }
    // Tests invalid input followed by a valid selection
    @Test
    void testHomeMenuInvalidInput() {
        Scanner read = new Scanner("Z\nn\n");
        HomeMenu menu = new HomeMenu(read);
        assertEquals("N", menu.showMenu());
    }
    // Tests selecting Add Pizza
    @Test
    void testOrderMenuAddPizza() {
        Scanner read = new Scanner("A\n");
        OrderMenu menu = new OrderMenu(read);
        assertEquals("A", menu.orderDisplay());
    }
    // Tests invalid input followed by Checkout
    @Test
    void testOrderMenuInvalidInput() {
        Scanner read = new Scanner("Z\nC\n");
        OrderMenu menu = new OrderMenu(read);
        assertEquals("C", menu.orderDisplay());
    }
    // Tests creating a customized pizza
    @Test
    void testPizzaMenu() {
        Scanner read = new Scanner(
                "2\n" + // Medium pizza
                        (Crust.REGULAR.ordinal() + 1) + "\n" +
                        "Y\n" + // Stuffed crust
                        (Sauce.MARINARA.ordinal() + 1) + "\n" +
                        "0\n" + // Done selecting sauces
                        (Topping.PEPPERONI.ordinal() + 1) + "\n" +
                        "2\n" + // Two portions of pepperoni
                        "0\n"   // Done selecting toppings
        );
        PizzaMenu menu = new PizzaMenu(read);
        Pizza pizza = menu.pizzaDisplay();
        assertNotNull(pizza);
        assertEquals(
                0,
                new BigDecimal("16.00")
                        .compareTo(pizza.getPrice()));
    }
    // Tests creating an Orange Cream Soda
    @Test
    void testDrinkMenu() {Scanner read = new Scanner("3\n" +
            (DrinkFlavor.ORANGE_CREAM_SODA.ordinal() + 1) + "\n");
        DrinkMenu menu = new DrinkMenu(read);
        Drink drink = menu.drinkDisplay();
        assertNotNull(drink);
        assertEquals(0, new BigDecimal("3.00").compareTo(drink.getPrice())
        );
    }
    // Tests selecting the signature pizza option
    @Test
    void orderMenuSignaturePizza() {
        Scanner read = new Scanner("S\n");
        OrderMenu orderMenu = new OrderMenu(read);
        assertEquals("S", orderMenu.orderDisplay());
    }
}