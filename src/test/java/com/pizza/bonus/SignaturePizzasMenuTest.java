package com.pizza.bonus;
import com.pizza.model.*;
import com.pizza.checkOutReceipt.Receipt;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class SignaturePizzasMenuTest {
    // Creates a sample signature pizza recipe for testing
    private SignaturePizzas createSampleRecipe() {
        return new SignaturePizzas("Mount Doom", "A fiery buffalo chicken pizza.",
                Crust.REGULAR,
                Sauce.BUFFALO,
                List.of(Topping.MOZZARELLA, Topping.CHICKEN, Topping.ONIONS));
    }
    // Tests loading signature pizzas from the resource file
    @Test
    void loadRecipes() throws IOException {SignaturePizzasLoader loader =
            new SignaturePizzasLoader();
        List<SignaturePizzas> recipes = loader.loadRecipes();
        assertFalse(recipes.isEmpty());
        // Verifies all seven recipes were loaded
        assertEquals(7, recipes.size());
    }
    // Tests creating a pizza from a signature recipe
    @Test
    void createSignaturePizza() {
        SignaturePizzas recipe = createSampleRecipe();
        Pizza pizza = recipe.createPizza(PizzaSize.MEDIUM);
        assertEquals("Mount Doom", pizza.getSignatureName());
        assertEquals(PizzaSize.MEDIUM, pizza.getSize());
        assertEquals(Crust.REGULAR, pizza.getCrust());
        assertTrue(pizza.getSauces().contains(Sauce.BUFFALO));
        assertEquals(3, pizza.getToppings().size());
        // Verifies correct starting price
        assertEquals(0, new BigDecimal("15.50").compareTo(pizza.getPrice()));
    }
    // Tests removing a premium topping
    @Test
    void removeSignatureTopping() {
        SignaturePizzas recipe = createSampleRecipe();
        Pizza pizza = recipe.createPizza(PizzaSize.MEDIUM);
        pizza.removeTopping(Topping.CHICKEN);
        assertFalse(pizza.getToppings().containsKey(Topping.CHICKEN));
        // Removing chicken decreases price by $2.00
        assertEquals(0, new BigDecimal("13.50")
                .compareTo(pizza.getPrice()));
    }
    // Tests removing a sauce
    @Test
    void removeSignatureSauce() {
        SignaturePizzas recipe = createSampleRecipe();
        Pizza pizza = recipe.createPizza(PizzaSize.MEDIUM);
        pizza.removeSauce(Sauce.BUFFALO);
        assertFalse(pizza.getSauces().contains(Sauce.BUFFALO));
        // Removing sauce does not change the price
        assertEquals(0, new BigDecimal("15.50")
                .compareTo(pizza.getPrice()));
    }
    // Tests adding an extra portion of a premium topping
    @Test
    void extraSignatureTopping() {
        SignaturePizzas recipe = createSampleRecipe();
        Pizza pizza = recipe.createPizza(PizzaSize.MEDIUM);
        pizza.addTopping(Topping.CHICKEN, 1);
        // Verifies two portions of chicken
        assertEquals(2, pizza.getToppings().get(Topping.CHICKEN));
        // Extra chicken costs $1.00
        assertEquals(0, new BigDecimal("16.50").compareTo(pizza.getPrice()));
    }
    // Tests that customization does not modify original recipe
    @Test
    void originalRecipePreserved() {
        SignaturePizzas recipe = createSampleRecipe();
        Pizza firstPizza =
                recipe.createPizza(PizzaSize.MEDIUM);
        firstPizza.removeTopping(Topping.CHICKEN);
        firstPizza.removeSauce(Sauce.BUFFALO);
        // Creates another pizza from the same recipe
        Pizza secondPizza = recipe.createPizza(PizzaSize.MEDIUM);
        // Original ingredients should still exist
        assertTrue(secondPizza.getToppings().containsKey(Topping.CHICKEN));
        assertTrue(secondPizza.getSauces().contains(Sauce.BUFFALO));
        assertEquals(0, new BigDecimal("15.50").compareTo(secondPizza.getPrice()));
    }
    // Tests selecting a signature pizza through the menu
    @Test
    void testSignaturePizzasMenu() {
        Scanner read = new Scanner("1\n" + // Select Mount Doom
                        "2\n" + // Medium size
                        "0\n" + // Done removing toppings
                        "0\n" + // Done removing sauces
                        "N\n" + // No stuffed crust
                        "0\n" + // Done adding sauces
                        "0\n"   // Done adding toppings
        );
        SignaturePizzasMenu menu = new SignaturePizzasMenu(read, List.of(createSampleRecipe()));
        Pizza pizza = menu.signaturePizzasDisplay();
        assertNotNull(pizza);
        assertEquals("Mount Doom", pizza.getSignatureName());
        assertEquals(0, new BigDecimal("15.50").compareTo(pizza.getPrice()));
    }
    // Tests removing a topping through the menu
    @Test
    void menuIngredientRemoval() {
        SignaturePizzas recipe = createSampleRecipe();
        Pizza sample = recipe.createPizza(PizzaSize.MEDIUM);
        // Retrieves toppings in the order displayed by the menu
        List<Topping> toppings = new ArrayList<>(sample.getToppings().keySet());

        // Determines the correct menu number for chicken
        int chickenChoice = toppings.indexOf(Topping.CHICKEN) + 1;
        Scanner read = new Scanner(
                "1\n" + // Select Mount Doom
                        "2\n" + // Medium size
                        chickenChoice + "\n" + // Remove chicken
                        "0\n" + // Done removing toppings
                        "0\n" + // Done removing sauces
                        "N\n" + // No stuffed crust
                        "0\n" + // Done adding sauces
                        "0\n"   // Done adding toppings
        );
        SignaturePizzasMenu menu = new SignaturePizzasMenu(read, List.of(recipe));
        Pizza pizza = menu.signaturePizzasDisplay();
        assertNotNull(pizza);
        assertFalse(pizza.getToppings().containsKey(Topping.CHICKEN));
        assertEquals(0, new BigDecimal("13.50").compareTo(pizza.getPrice()));
    }
    // Tests returning to order menu without creating pizza
    @Test
    void cancelSignaturePizza() {
        Scanner read = new Scanner("0\n");
        SignaturePizzasMenu menu = new SignaturePizzasMenu(read, List.of(createSampleRecipe()));
        assertNull(menu.signaturePizzasDisplay());
    }
    // Tests displaying signature pizza name on receipt
    @Test
    void signaturePizzaReceipt() {
        SignaturePizzas recipe = createSampleRecipe();
        Pizza pizza = recipe.createPizza(PizzaSize.MEDIUM);
        Order order = new Order();
        order.addItem(pizza);
        Receipt receipt = new Receipt(order);
        String contents = receipt.generateReceipt();
        String normalizedContents = contents.replaceAll("\\s+", " ");
        // Verifies signature pizza name
        assertTrue(contents.contains("Mount Doom"));
        // Verifies correct receipt total
        assertTrue(normalizedContents.contains("Total: $15.50"));
    }
    // Tests when signature pizzas are unavailable
    @Test
    void signaturePizzasUnavailable() {
        Scanner read = new Scanner("");
        SignaturePizzasMenu menu = new SignaturePizzasMenu(read, List.of());
        // No pizza should be created
        assertNull(menu.signaturePizzasDisplay());
    }
    // Tests removing a sauce through the menu
    @Test
    void testMenuSauceRemoval() {
        Scanner read = new Scanner(
                "1\n" + // Select Mount Doom
                        "2\n" + // Medium size
                        "0\n" + // Keep all toppings
                        "1\n" + // Remove buffalo sauce
                        "N\n" + // No stuffed crust
                        "0\n" + // Done adding sauces
                        "0\n"   // Done adding toppings
        );
        SignaturePizzasMenu menu = new SignaturePizzasMenu(read, List.of(createSampleRecipe()));
        Pizza pizza = menu.signaturePizzasDisplay();
        assertNotNull(pizza);
        // Verifies all sauces were removed
        assertTrue(pizza.getSauces().isEmpty());
        assertEquals(0, new BigDecimal("15.50").compareTo(pizza.getPrice()));
    }
    // Tests adding stuffed crust to a signature pizza
    @Test
    void signatureStuffedCrust() {
        Scanner read = new Scanner(
                "1\n" + // Select Mount Doom
                        "2\n" + // Medium size
                        "0\n" + // Keep all toppings
                        "0\n" + // Keep all sauces
                        "Y\n" + // Add stuffed crust
                        "0\n" + // Done adding sauces
                        "0\n"   // Done adding toppings
        );
        SignaturePizzasMenu menu = new SignaturePizzasMenu(read, List.of(createSampleRecipe()));
        Pizza pizza = menu.signaturePizzasDisplay();
        assertNotNull(pizza);
        assertTrue(pizza.hasStuffedCrust());
        assertEquals("Mount Doom", pizza.getSignatureName());
        // Stuffed crust adds $1.00
        assertEquals(0, new BigDecimal("16.50").compareTo(pizza.getPrice()));
    }

}