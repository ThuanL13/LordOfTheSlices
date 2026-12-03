package com.pizza.ui;
import com.pizza.model.Pizza;
import com.pizza.model.PizzaSize;
import com.pizza.model.Crust;
import com.pizza.model.Sauce;
import com.pizza.model.Topping;
import java.util.Scanner;
import java.util.Locale;

public class PizzaMenu {
    private final Scanner read;
    public PizzaMenu(Scanner read) {
        this.read = read;
    }
    // Builds customized pizza
    public Pizza pizzaDisplay() {
        System.out.println();
        System.out.println("================================");
        System.out.println("       LORD OF THE SLICES");
        System.out.println("          CUSTOM PIZZA");
        System.out.println("================================");

        // Select pizza size
        PizzaSize size = selectSize();
        // Select crust
        Crust crust = selectOption("Choose a crust:", Crust.values(), false);

        // Creates the pizza using selected crust and size
        Pizza pizza = new Pizza(size, crust);
        // Asking customer if they want stuffed crust
        pizza.setStuffedCrust(readYesOrNo("Add stuffed crust for $1.00?"));
        // Customize the pizza
        selectSauces(pizza);
        selectToppings(pizza);
        // Display the completed pizza
        System.out.println();
        System.out.println("Pizza completed!");
        System.out.println(pizza.getDescription());
        System.out.println("Price: $" + pizza.getPrice());

        return pizza;
    }

}
