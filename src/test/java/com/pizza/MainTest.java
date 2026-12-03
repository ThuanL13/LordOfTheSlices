package com.pizza;
import com.pizza.model.*;
import com.pizza.ui.HomeMenu;
import com.pizza.ui.OrderMenu;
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
}