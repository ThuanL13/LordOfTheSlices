package com.pizza.bonus;
import com.pizza.model.SignaturePizzas;
import com.pizza.model.Crust;
import com.pizza.model.Sauce;
import com.pizza.model.Topping;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.IOException;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class SignaturePizzasLoader {
    // Loads all signature pizza recipes
    public List<SignaturePizzas> loadRecipes() throws IOException {
        List<SignaturePizzas> recipes = new ArrayList<>();
        // Locating file in Resources to be read
        InputStream file = getClass().getResourceAsStream("/SignaturePizzas.txt");
        // Checking for existence of file
        if (file == null) {
            throw new IOException("Signature pizzas file not found.");
        }
        // Opening file and closes it afterwards
        try (BufferedReader bufReader = new BufferedReader
                (new InputStreamReader(file, StandardCharsets.UTF_8))) {
            String line;
            int lineNumber = 0;
            // Reads file 1 line at a time
            while ((line = bufReader.readLine()) != null) {lineNumber++;
            // Skips empty lines
                if (line.isBlank()) {
                    continue;
                }
                try {
                    //Converts line into signature pizza
                    SignaturePizzas recipe = parseRecipe(line);
                    recipes.add(recipe);
                }
                catch (IllegalArgumentException e) {
                    // Reports which line contains invalid data
                    throw new IOException("Invalid recipe on line " + lineNumber, e);
                }
            }
        }
        // Returns immutable list of recipes
        return List.copyOf(recipes);
    }
    // Converts line of text to signature pizza recipes
    private SignaturePizzas parseRecipe(String line) {
        // Separates the 5 fields
        String[] parts = line.split("\\|", -1);
        // Validates number of fields
        if (parts.length != 5) {
            throw new IllegalArgumentException("Recipe has to contain 5 fields.");
        }
        // Retrieves pizza name and description
        String name = parts[0].trim();
        String description = parts[1].trim();
        // Converts text to enum values
        Crust crust = Crust.valueOf(parts[2].trim());
        Sauce sauce = Sauce.valueOf(parts[3].trim());
        // Separates individual toppings
        String[] toppingNames = parts[4].split(",");
        List<Topping> toppings = new ArrayList<>();
        // Converts each topping to enum value
        for (String toppingName : toppingNames) {
            Topping topping = Topping.valueOf(toppingName.trim());
            toppings.add(topping);
        }
        // Creates and gives completed recipe
        return new SignaturePizzas(name, description, crust, sauce, toppings);
    }
}
