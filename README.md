# Pizza Parlor

A Java based Point of Sale (POS) application inspired by the Pizza Parlor from Club Penguin.

The application allows users to create their own pizzas, order drinks and garlic knots, and generate receipts upon completing an order.

---

## Overview

Pizza Parlor is my second Java capstone project at Year Up United. For this project, I wanted to take what I learned about Object Oriented Programming and apply it to an application where multiple classes work together.

The application allows users to:

- Create and customize their own pizzas.
- Choose from different toppings, sauces, and sides.
- Order drinks and garlic knots.
- View their current order and total price.
- Confirm or cancel an order.
- Generate a receipt for completed orders.

---

## Features

### 1. Pizza Customization

- Three pizza sizes.
- Four crust types.
- Optional stuffed crust.
- 20 toppings separated into three categories.
- Regular and extra portions of toppings.
- Six sauces and two sides.
- Pricing based on the size of the pizza and toppings selected.
- Prevention of duplicate toppings, sauces, and sides.

### 2. Drinks and Garlic Knots

- Three drink sizes.
- Six drink flavors.
- Custom quantities of garlic knots.
- Pricing based on size or quantity.

### 3. Order Management

- Add multiple products to an order.
- Display products in the order they were added.
- Calculate the total price of all products.
- View the details of each product.
- Cancel the current order.
- Prevent users from checking out with an empty order.

### 4. Checkout and Receipts

- View the entire order before confirming.
- Confirm or cancel the order.
- Generate a receipt with the date, time, and order details.
- Prevent existing receipts from being overwritten.
- Return to the home screen after completing an order.

### 5. Input Validation

- Handle invalid menu selections.
- Prevent negative quantities.
- Prevent invalid topping selections.
- Allow users to retry when an invalid input is entered.

---

## Menu and Pricing

### Pizza

| Size | Diameter | Price |
|---|---|---:|
| Personal | 8 inches | $8.50 |
| Medium | 12 inches | $12.00 |
| Large | 16 inches | $16.50 |

### Toppings

| Category | Personal | Medium | Large |
|---|---:|---:|---:|
| Meat | $1.00 | $2.00 | $3.00 |
| Extra Meat | $0.50 | $1.00 | $1.50 |
| Cheese | $0.75 | $1.50 | $2.25 |
| Extra Cheese | $0.30 | $0.60 | $0.90 |
| Regular | Free | Free | Free |

The price of an extra topping is added to the original topping price.

### Available Toppings

| Meat | Cheese | Regular |
|---|---|---|
| Pepperoni | Mozzarella | Onions |
| Sausage | Parmesan | Mushrooms |
| Ham | Ricotta | Bell Peppers |
| Bacon | Goat Cheese | Olives |
| Chicken | Feta | Tomatoes |
| Meatball | | Spinach |
| | | Basil |
| | | Pineapple |
| | | Anchovies |

### Crusts

- Thin
- Regular
- Thick
- Cauliflower

### Sauces

- Marinara
- Alfredo
- Pesto
- BBQ
- Buffalo
- Olive Oil

### Sides

- Red Pepper
- Parmesan

### Drinks

| Size | Price |
|---|---:|
| Small | $2.00 |
| Medium | $2.50 |
| Large | $3.00 |

Available flavors include Coca-Cola, Pepsi, Sprite, Fanta, Water, and Lemonade.

### Garlic Knots

Garlic knots cost $1.50 each.

Sauces, sides, regular toppings, and stuffed crust do not have an additional charge.

---

## Tech Stack

**Development:**

- Java 17
- Maven
- IntelliJ IDEA

**Testing:**

- JUnit 5

**Tools:**

- Git and GitHub
- GitHub Projects

**Java Concepts:**

- Object Oriented Programming
- Interfaces
- Abstract Classes
- Enums
- ArrayLists
- BigDecimal
- File Handling
- Exception Handling

---

## Project Structure

```
Pizza-Parlor/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/pluralsight/
│   │   │       ├── enums/
│   │   │       │   ├── CrustType.java
│   │   │       │   ├── DrinkFlavor.java
│   │   │       │   ├── DrinkSize.java
│   │   │       │   ├── PizzaSize.java
│   │   │       │   ├── SauceType.java
│   │   │       │   ├── SideType.java
│   │   │       │   ├── ToppingCategory.java
│   │   │       │   └── ToppingType.java
│   │   │       ├── Display.java
│   │   │       ├── Drink.java
│   │   │       ├── GarlicKnots.java
│   │   │       ├── MenuItem.java
│   │   │       ├── Pizza.java
│   │   │       ├── PizzaApplication.java
│   │   │       ├── Product.java
│   │   │       ├── Receipt.java
│   │   │       ├── Topping.java
│   │   │       └── TotalOrder.java
│   │   └── resources/
│   │       └── receipts/
│   └── test/
│       └── java/
│           └── com/pluralsight/
│               ├── DrinkTest.java
│               ├── GarlicKnotsTest.java
│               ├── PizzaTest.java
│               ├── ReceiptTest.java
│               ├── ToppingTest.java
│               └── TotalOrderTest.java
├── pom.xml
└── README.md
```

### Class Responsibilities

| Class | Purpose |
|---|---|
| PizzaApplication | Runs the application |
| Display | Handles what the user sees and interacts with |
| MenuItem | Requires products to implement getPrice() |
| Product | Parent class for Pizza, Drink, and GarlicKnots |
| Pizza | Handles pizza customization and pricing |
| Topping | Handles topping information and pricing |
| Drink | Handles drink sizes, flavors, and pricing |
| GarlicKnots | Handles quantities and pricing |
| TotalOrder | Stores products and calculates the total price |
| Receipt | Creates and saves receipts |

---
---

## UML Class Diagram

The class diagram shows how the classes, interfaces,
and enums in Pizza Parlor relate to one another.

![UML Class Diagram](src/images/Pizza-Parlor-UML.png)

## Usage

### 1. Clone the Repository

```bash
git clone https://github.com/Taifinkaba/Pizza-Parlor.git
cd Pizza-Parlor
```

### 2. Open the Project

- Open the project in IntelliJ IDEA.
- Make sure Java 17 is installed and configured.
- Allow Maven to load the dependencies.

### 3. Run the Application

Navigate to:

```
src/main/java/com/pluralsight/PizzaApplication.java
```

Run the main method to start the application.

### 4. Create an Order

```
================================
          PIZZA PARLOR
================================
1) New Order
0) Exit
```

Select New Order to begin adding products.

Once you are done adding products, select Checkout to review and confirm your order.

---

## Object Oriented Programming

One of my goals for this project was to get a better understanding of the four pillars of OOP and how they work together in an application.

### Encapsulation

I used private fields along with getters and setters to control how information is accessed and modified.

For classes that contain ArrayLists, I returned a copy of the ArrayList instead of returning the original list. This prevents other classes from directly adding or removing elements from the original list.

### Inheritance

Pizza, Drink, and GarlicKnots all extend the Product class.

Since all three are products, it made sense to have a parent class that contains the properties they share instead of repeating the same code in each class.

### Polymorphism

Instead of creating separate ArrayLists for pizzas, drinks, and garlic knots, I created one ArrayList of Product objects inside TotalOrder.

This allows me to store different products in the same list and retrieve their prices without having to check what type of product they are.

### Abstraction

I used the MenuItem interface to make sure every product has a getPrice() method.

I also made Product an abstract class because there is no reason to create a Product by itself. A product should be a pizza, drink, garlic knots, or another product that may be added in the future.

---

## Interesting Pieces of Code

### Dynamic Topping Selection

One of the more interesting parts of this project was figuring out how to display toppings based on their category.

```java
ArrayList<ToppingType> toppings = new ArrayList<>();

for (ToppingType t : ToppingType.values()) {
    if (t.getCategory() == category) {
        toppings.add(t);
    }
}
```

Originally, I could have created separate methods for meat, cheese, and regular toppings, but that would have resulted in repeating a lot of the same code.

Since ToppingType already stores the category of each topping, I was able to use that information to filter through the enum and display only the toppings that belong to the selected category.

This also makes it easier to add more toppings in the future without having to update the display every time.

### Calculating the Order Total

```java
public BigDecimal getTotal() {
    BigDecimal total = BigDecimal.ZERO;

    for (Product p : products) {
        total = total.add(p.getPrice());
    }

    return total;
}
```

This was one of the parts of the project that helped me get a better understanding of polymorphism.

Even though each product calculates its price differently, I can call the same getPrice() method on each product and add the price to the total.

If I were to add another product in the future, I would not have to change how the total is calculated.

### Returning a Copy of an ArrayList

```java
public ArrayList<Topping> getToppings() {
    return new ArrayList<>(toppings);
}
```

While working on the Pizza class, I realized that returning the original ArrayList would allow other classes to directly add or remove toppings without going through the addTopping() method.

By returning a copy, I can prevent other classes from directly modifying the original list and keep the duplicate prevention logic inside the Pizza class.

---

## Technical Decisions

| Decision | Reason |
|---|---|
| BigDecimal | More accurate when working with money |
| Enums | Limit selections to available options |
| ArrayList | Allow multiple products and toppings to be stored |
| Abstract Product class | Reduce repeated code between products |
| MenuItem interface | Make sure products have a pricing method |
| Display class | Keep user interaction separate from product logic |
| Receipt class | Keep file handling separate from the rest of the application |

I wanted each class to handle its own responsibilities. For example, Display should not be responsible for calculating the price of a pizza when the Pizza and Topping classes already handle that information.

---

## Receipt Generation

When an order is confirmed, the application uses FileWriter and BufferedWriter to create a receipt.

Receipts are stored in:

```
src/main/resources/receipts/
```

Each receipt uses the date and time as its filename.

```
yyyyMMdd-HHmmss.txt
```

The receipt contains:

- Date and time of the order.
- All products purchased.
- Pizza customization details.
- Individual product prices.
- Total price of the order.

### Example Receipt

```
===============================
=========PIZZA PARLOR==========
===============================
Date and Time: 2026-12-04 12:30:00
Order Details:
 Pizza MEDIUM | REGULAR
Stuffed Crust: true
Toppings:
 PEPPERONI (Add-On)
 MOZZARELLA
 ONIONS
Sauces:
 MARINARA
Sides:
 RED_PEPPER
Price: $16.50
--------------------------
 Drink MEDIUM| SPRITE| $2.50
--------------------------
 Garlic Knots 2| $3.00
--------------------------
Order Total: $22.00
===============================
Thank You For Visiting! Waddle On!
```

If a receipt already exists or the application fails to write the file, the user will be given the option to retry or cancel their order.

---

## Testing

Before connecting the classes to Display, I tested their functionality individually to make sure they worked as intended.

I also created JUnit test cases so that I could test the classes without having to manually go through the entire application every time I made a change.

| Test Class | What Is Tested |
|---|---|
| DrinkTest | Drink information and pricing |
| GarlicKnotsTest | Quantity and pricing |
| PizzaTest | Pizza customization and pricing |
| ReceiptTest | Receipt generation |
| ToppingTest | Topping information and pricing |
| TotalOrderTest | Adding products, calculating totals, and canceling orders |

### Running the Tests

1. Open the project in IntelliJ IDEA.
2. Navigate to `src/test/java`.
3. Right-click the directory.
4. Select Run All Tests.

**Test Status: All JUnit tests passed.**
![JUnit Test Results](src/images/PizzaParlorTestCases.png)
---

## Development Process

For this project, I worked on the individual classes before working on the user interface.

I wanted to make sure the products, pricing, and order management worked before connecting everything to Display. This made it easier to identify where an issue was coming from instead of trying to debug the entire application at once.

| Stage | Work Completed |
|---|---|
| Planning | Class diagram and project requirements |
| Product Classes | Product, MenuItem, Drink, and GarlicKnots |
| Toppings | Topping categories, enums, and pricing |
| Pizza | Customization and price calculations |
| TotalOrder | Managing products and calculating totals |
| Receipt | Writing order information to files |
| Testing | Creating JUnit test cases |
| Display | Connecting product functionality to the user interface |
| Checkout | Connecting orders to receipt generation |

I used GitHub Projects to organize the tasks I needed to complete and Git commits to keep track of my progress throughout development.

- [View Project Board](https://github.com/users/Taifinkaba/projects/2/views/1)
- [View Commit History](https://github.com/Taifinkaba/Pizza-Parlor/commits/main/)

---

## Developer Guide

### Adding a New Topping

To add another topping, add it to ToppingType with its corresponding ToppingCategory.

Since Display filters through the enum values, the new topping will automatically appear under its category.

If the topping requires a different pricing structure, Topping.java will also need to be updated.

### Adding a New Drink Flavor

- Add the new flavor to DrinkFlavor.java.
- Update drinkFlavorScreen().
- Update selectDrinkFlavor().
- Test the new selection.

### Adding a New Product

- Create a class that extends Product.
- Implement getPrice() and getDescription().
- Create a method to add the product in TotalOrder.
- Create the corresponding methods in Display.
- Add test cases for the new product.

### Updating Prices

Product prices are stored as constants inside their corresponding classes.

- Pizza.java
- Topping.java
- Drink.java
- GarlicKnots.java

When changing prices, make sure to update the test cases and any prices displayed directly in the menus.

---

## Challenges and What I Learned

### Inheritance and Polymorphism

Before this capstone, inheritance and polymorphism were two of the OOP concepts I had a harder time understanding.

Working with different products helped me get a better understanding of why they are useful and how they can reduce the amount of code needed when multiple classes share similar functionality.

### Working With Enums

I wanted to use enums wherever it made sense instead of storing everything as Strings.

The topping selection was a good example of how I could use enums for more than just storing available options. I was able to use the information stored in the enum to determine what the user sees and interacts with.

### File Handling

I initially had some difficulty figuring out how I wanted to generate and store receipts.

I ended up using FileWriter and BufferedWriter along with LocalDateTime to generate individual receipts for each completed order.

I also made the saveReceipt() method return a boolean so that Display knows whether the receipt was successfully created before completing the order.

---

## Troubleshooting

| Issue | Solution |
|---|---|
| Application does not run | Make sure Java 17 is configured |
| JUnit is not recognized | Reload Maven dependencies |
| Receipt is not generated | Check that the receipts folder exists |
| Receipt already exists | Retry checkout after the current second has passed |
| Unable to checkout | Make sure there is at least one product in the order |

---

## Roadmap

**Completed:**

- [x] Product classes
- [x] Enums
- [x] Pizza customization
- [x] Dynamic topping selection
- [x] Order management
- [x] Receipt generation
- [x] Display and navigation
- [x] Input validation
- [x] Checkout
- [x] JUnit testing

**Future Improvements:**

- [ ] Add signature pizzas.
- [ ] Allow users to remove products from an order.
- [ ] Allow users to edit products after adding them.
- [ ] Improve receipt naming to support multiple orders within the same second.
- [ ] View previous orders.
- [ ] Add inventory management.
- [ ] Create a graphical user interface.

---

## Contributing

Suggestions, bug fixes, and improvements are welcome.

When adding new features, keep the functionality separated into the classes responsible for handling it and create test cases where needed.

---

## Author

Taifinkaba Chowdhury

Year Up United | Application Development

- [GitHub](https://github.com/Taifinkaba)
- [LinkedIn](https://www.linkedin.com/in/taifinkabachowdhury/)

---

Thank you for visiting Pizza Parlor! Waddle On!
