# Lord of the Slices

## Project Overview

Lord of the Slices is a Lord of the Rings-inspired pizza ordering application developed in Java. The application provides an interactive command-line interface that allows customers to create custom pizzas, select and customize signature pizzas, order beverages and garlic knots, and complete their orders.

This project demonstrates object-oriented programming principles, including encapsulation, polymorphism, interfaces, enumerations, collections, exception handling, file management, and unit testing.

## Main Features

### Custom Pizzas

- Choose from Personal, Medium, and Large pizza sizes.
- Select Thin, Regular, Thick, or Cauliflower crust.
- Upgrade to stuffed crust.
- Customize pizzas with meat, cheese, vegetable toppings, and sauces.
- Add extra portions of toppings.
- Automatically calculate prices based on pizza size and selected ingredients.

### Signature Pizzas

Customers can choose from seven Lord of the Rings-inspired signature pizzas:

| Signature Pizza | Description |
|---|---|
| The Fellowship of the Slice | A classic supreme pizza. |
| One Slice to Rule Them All | A hearty meat lovers pizza. |
| Mount Doom | A spicy buffalo chicken pizza. |
| The Shire | A garden-inspired vegetable pizza. |
| The White Wizard | A creamy Alfredo pizza with three cheeses. |
| The Two Toppings | A classic pepperoni and sausage pizza. |
| Return of the King | A smoky BBQ chicken pizza. |

Customers can remove existing ingredients, add new toppings and sauces, select their pizza size, and upgrade to stuffed crust.

Signature pizza recipes are stored in a resource file and loaded once at application startup.

### Drinks and Sides

- Multiple beverage flavors available in three sizes.
- Garlic knots with customizable quantities.
- Ability to order drinks and sides without purchasing a pizza.

### Checkout and Receipts

- Review all items before completing an order.
- Display formatted pizza ingredients and aligned prices.
- Automatically calculate order subtotals.
- Confirm or cancel checkout.
- Prevent checkout when an order is empty.
- Generate and save customer receipts as text files.
- Prevent existing receipt files from being overwritten.

### Input Validation

- Validate numeric selections using a reusable utility class.
- Handle invalid numeric input without crashing the application.
- Allow customers to correct invalid menu selections.

## Technologies Used

- Java 17
- Maven
- JUnit
- IntelliJ IDEA
- Git
- GitHub

## How to Run the Application

### Prerequisites

- Java Development Kit (JDK) 17 or higher
- Apache Maven
- IntelliJ IDEA or another Java-compatible IDE
- Git

### Installation

1. Clone this repository using the URL available under the green **Code** button on GitHub.
2. Open the cloned project in IntelliJ IDEA.
3. Allow Maven to load the project dependencies.
4. Navigate to `src/main/java`.
5. Locate and open `Main.java`.
6. Run the main method.

### Using the Application

1. Select **New Order** from the home menu.
2. Add a custom pizza, signature pizza, drink, or garlic knots.
3. Customize the selected menu items.
4. Select **Checkout** to review the order.
5. Confirm the order to generate a customer receipt.

## Application Preview

### Home Menu

The home menu allows customers to start a new order or exit the application.

![Home Menu](Images/HomeMenu.png)

### Order Menu

Customers can add custom pizzas, signature pizzas, drinks, and garlic knots before proceeding to checkout.

![Order Menu](Images/OrderMenu.png)

### Custom Pizza Creation

Customers can begin building a custom pizza by selecting their preferred pizza size and crust type.

![Custom Pizza Menu](Images/CustomPizzaMenu.png)

### Topping and Sauce Selection

Customers can customize their pizzas with a variety of toppings, sauces, and extra portions.

![Topping and Sauce Selection](Images/ToppingSelection.png)

### Signature Pizza Menu

The application offers seven predefined signature pizzas inspired by The Lord of the Rings. Each pizza includes a description and a list of its ingredients.

![Signature Pizza Menu](Images/SignaturePizzaMenu.png)

### Signature Pizza Customization

Customers can customize signature pizzas by removing existing ingredients, adding new toppings and sauces, and upgrading to stuffed crust.

![Signature Pizza Customization](Images/SignatureCustomization.png)

### Checkout

The checkout screen displays a formatted order summary, organized ingredients, individual item prices, and the order subtotal before confirmation.

![Checkout](Images/Checkout.png)

## UML Class Diagram

The following UML class diagram illustrates the application's object-oriented design, class structure, interfaces, enumerations, and relationships.

![Lord of the Slices UML Class Diagram](Images/LordOfTheSlicesUMLDiagram.png)

## Interesting Code

### Reusable Input Validation

One of the most interesting pieces of code in this project is the `InputValidator` utility class.

This class uses a while loop and exception handling to repeatedly request input until a valid numeric selection is entered. It also verifies that the customer's selection falls within the available range of menu options.

By centralizing numeric input validation into a reusable method, the application avoids repeating the same validation logic throughout multiple menu classes. This improves code readability, maintainability, and reliability.

### Input Validation Demonstration

The following screenshot demonstrates how the application handles invalid numeric input and allows the customer to correct their selection.

![Input Validation](Images/InputValidation.png)

## Customer Receipts

Completed orders generate customer receipts containing:

- Purchase date and time.
- Ordered items.
- Pizza ingredients and customizations.
- Individual item prices.
- Final order total.
- Customer thank-you message.

Receipts are saved in the `receipts/` directory using the following filename format:

```text
yyyyMMdd-HHmmss.txt
```

The application automatically creates the receipt directory when necessary and prevents existing receipt files from being overwritten.

### Example Customer Receipt

![Customer Receipt](Images/CustomerReceipt.png)

## Testing

JUnit tests are used to verify:

- Pizza pricing and premium toppings.
- Extra topping portions and stuffed crust pricing.
- Drink and garlic knot pricing.
- Order subtotal calculations.
- Menu navigation and input validation.
- Signature pizza loading and customization.
- Checkout confirmation and cancellation.
- Receipt generation and file management.
- Word wrapping and price alignment.

Tests can be executed through IntelliJ IDEA or by running the following Maven command from the project root:

```bash
mvn clean test
```

### JUnit Test Results

![JUnit Test Results](Images/JUnitTests.png)

## Acknowledgments

Lord of the Slices was developed as part of my Java programming coursework to demonstrate object-oriented design, application development, unit testing, and version control.

The restaurant name and signature pizza names were inspired by J.R.R. Tolkien's The Lord of the Rings.
