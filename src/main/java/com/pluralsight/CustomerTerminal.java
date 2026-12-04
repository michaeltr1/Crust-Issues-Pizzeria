package com.pluralsight;
import Drinks.Drink;
import Drinks.DrinkSize;
import Pizza.Pizza;
import Pizza.Crust;
import Pizza.PizzaSize;
import Pizza.Meat;
import Pizza.Cheese;
import Pizza.Topping;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

//Listing all of the Additions
//all capital for variables bc they are constants
public class CustomerTerminal {
    //all the meats
    static final List<String> MEATS = List.of("pepperoni", "sausage", "ham", "bacon", "chicken", "meatball");
    //all cheeses
    static final List<String> CHEESES =
            List.of("mozzarella", "parmesan", "ricotta", "goat cheese", "feta");
    //all the topping options
    static final List<String> TOPPINGS =
            List.of("onions", "mushrooms", "bell peppers", "olives", "tomatoes",
                    "spinach", "basil", "pineapple", "anchovies");
    //All great sauces listed here
    static final List<String> SAUCES =
            List.of("marinara", "alfredo", "pesto", "bbq", "buffalo", "olive oil");
    //The best sides to exist
    static final List<String> SIDES =
            List.of("red pepper", "parmesan");
    //best drinks of all time
    static final List<String> DRINK_FLAVORS =
            List.of("Ron's Lemonade", "Sama's Iced Tea", "Aprils Arnold Palmer", "Max's RootBeer", "Thuan's Orange Cream Soda", "Jofre's Old Gatorade", "Water");
    Scanner read = new Scanner(System.in);

    //Logo
    void printLogo() {
        System.out.println();
        System.out.println("                _.-~~~~~-._");
        System.out.println("              .' o    o   o '.");
        System.out.println("             /  o   o    o    \\");
        System.out.println("            |  o    o   o   o  |");
        System.out.println("             \\   o    o    o  /");
        System.out.println("              '. o   o    o .'");
        System.out.println("                '-._____.-'");
        System.out.println("\n     ===== Crust Issues Pizzeria =====");
        System.out.println("            PS: Cheese is extra ");
    }

    //for user ordering
    public void runProgram() {
        boolean ordering = true;
        while (ordering) {
            printLogo();
            System.out.println("1: New Order");
            System.out.println("0: Exit");
            int orderChoice = Integer.parseInt(read.nextLine());
            if (orderChoice == 1) {
                OrderDetails order = new OrderDetails();
                boolean addingSaleables = true;
                while (addingSaleables) {
                    System.out.println("\n=====Current Order=====");
                    System.out.println(order.getSaleables());
                    System.out.println("1: Add Pizza");
                    System.out.println("2: Add Drink");
                    System.out.println("3: Add Garlic Knots");
                    System.out.println("4: Checkout");
                    System.out.println("5: Cancel Order");
                    int saleableChoice = read.nextInt();
                    read.nextLine();

                    switch (saleableChoice) {
                        //adding choices for purchases
                        case 1 -> order.add(selectPizza());
                        case 2 -> order.add(selectDrink());
                        case 3 -> {
                            GarlicKnots garlicKnots = selectGarlicKnots();

                            //if a negative input for garlic knots
                            if (garlicKnots != null) {
                                order.add(garlicKnots);
                            }
                        }


                        case 4 -> addingSaleables = checkout(order);
                        case 5 -> {
                            System.out.println("Order cancelled. ");
                            addingSaleables = false;
                        }

                    }
                }
            } else { //exiting order menu
                System.out.println("You might have Crust Issues, Goodbye!");
                ordering = false;
            }
        }
    }

    Pizza selectPizza() {
        Pizza pizza = new Pizza();
        System.out.println("\n--- Add Pizza ---");
        System.out.println("\nSelect your crust:");
        Crust[] crusts = Crust.values();
        //options for crust
        int number = 1;
        for (Crust crust : crusts) {
            System.out.println(number + ": " + crust.displayName);
            number++;
        }
        int crustChoice = read.nextInt();
        read.nextLine();
        pizza.crustType = crusts[crustChoice - 1];

        System.out.println("\nSelect Pizza Size");
        //pizza size options
        PizzaSize[] sizes = PizzaSize.values();
        number = 1;
        for (PizzaSize size : sizes) {
            System.out.println(number + ": " + size.displaySize);
            number++;
        }
        int sizeChoice = read.nextInt();
        read.nextLine();
        pizza.size = sizes[sizeChoice - 1];

        //variables for pizza from meats pizza topping
        addMeats(pizza);
        addCheeses(pizza);
        addRegularToppings(pizza);
        addChoices("Select sauces:", SAUCES, pizza.sauce);
        addChoices("Select sides:", SIDES, pizza.sides);

        System.out.println("\nStuffed crust? \n1: Yes \n2: No");
        int stuffedChoice = read.nextInt();
        read.nextLine();
        pizza.stuffedCrust = (stuffedChoice == 1);

        return pizza;
    }

    void addMeats(Pizza pizza) {
        boolean addMeats = true;
        while (addMeats) {
            System.out.println("\nSelect Meats (Type 0 when done):");
            int number = 1;
            for (String meat : MEATS) {
                System.out.println(number + ": " + meat);
                number++;
            }
            int meatChoice = read.nextInt();
            read.nextLine();
            if (meatChoice == 0) {
                addMeats = false;
            } else {
                //extras for meats
                String name = MEATS.get(meatChoice - 1);
                System.out.println("Extra " + name + "? 1: Yes  2: No");
                int extraChoice = read.nextInt();
                read.nextLine();
                pizza.meats.add(new Meat(name, extraChoice == 1));
            }
        }
    }

    // Adding cheeses to the pizza
    void addCheeses(Pizza pizza) {
        // Ask customer till input 0
        boolean addCheeses = true;
        while (addCheeses) {
            System.out.println("\nSelect Cheese (Type 0 when done):");
            int number = 1;
            // Display cheeses offered
            for (String cheese : CHEESES) {
                System.out.println(number + ": " + cheese);
                number++;
            }
            //picking
            int cheeseChoice = read.nextInt();
            read.nextLine();
            //stopping
            if (cheeseChoice == 0) {
                addCheeses = false;
            } else {
                String name = CHEESES.get(cheeseChoice - 1);
                // Extra cheese
                System.out.println("Extra " + name + "? 1: Yes  2: No");
                int extraChoice = read.nextInt();
                read.nextLine();
                // Add the cheese to the pizza
                pizza.cheeses.add(new Cheese(name, extraChoice == 1));
            }
        }
    }

    //adding toppings
    void addRegularToppings(Pizza pizza) {
        boolean addingToppings = true;
        while (addingToppings) {
            System.out.println("\nSelect Toppings (Type 0 when done):");
            int number = 1;
            for (String topping : TOPPINGS) {
                System.out.println(number + ": " + topping);
                number++;
            }
            int toppingChoice = read.nextInt();
            read.nextLine();
            //leave topping choice
            if (toppingChoice == 0) {
                addingToppings = false;
                //extra toppings of blank
            } else {
                String name = TOPPINGS.get(toppingChoice - 1);
                System.out.println("Extra " + name + "? 1: Yes  2: No");
                int extraChoice = read.nextInt();
                read.nextLine();
                boolean extra = extraChoice == 1;
                pizza.toppings.add(new Topping(name, extraChoice == 1));
            }
        }
    }


    // sauces and sides avaiable option shows choices to make and selected shows the picks
    void addChoices(String menuTitle, List<String> availableOptions, List<String> selectedOptions) {
        boolean addChoices = true;
        while (addChoices) {
            System.out.println("\n" + menuTitle + " (Type 0 when done):");
            int number = 1;
            for (String option : availableOptions) {
                System.out.println(number + ": " + option);
                number++;
            }
            int choice = read.nextInt();
            read.nextLine();
            if (choice == 0) {
                addChoices = false;
            } else {
                selectedOptions.add(availableOptions.get(choice - 1));
            }
        }
    }

    //Drinks
    Drink selectDrink() {
        //customer drinks
        System.out.println("\n--- Add Drink ---");
        System.out.println("\nDrink size:");
        //shows prices and sizes here
        DrinkSize[] drinkSizes = DrinkSize.values();
        int number = 1;
        for (DrinkSize drinkSize : drinkSizes) {
            System.out.println(number + ": " + drinkSize.displaySize
                    + String.format(" ($%.2f)", drinkSize.price));
            number++;

        }
        int drinkSizeChoice = read.nextInt();
        read.nextLine();
        DrinkSize size = drinkSizes[drinkSizeChoice - 1];

        System.out.println("\nSelect Drink Flavor:");
        //starts at #1
        number = 1;
        for (String flavor : DRINK_FLAVORS) {
            System.out.println(number + ": " + flavor);
            number++;
        }
        int flavorChoice = read.nextInt();
        read.nextLine();
        String drinkType = DRINK_FLAVORS.get(flavorChoice - 1);
        //added drinks
        System.out.println("Drink added!");
        //new drink
        return new Drink(size, drinkType);
    }

    // Garlic Knots
    GarlicKnots selectGarlicKnots() {
        System.out.println("\n--- Add Garlic Knots ---");
        while (true) {
            System.out.println("\nGarlic Knots $1.50");
            System.out.println("Input # of orders you would like (Ex: 2)");
            System.out.println("Type 0 to go back");

            int garlicQuantity = read.nextInt();
            read.nextLine();
            // Go back if they enter 0
            if (garlicQuantity == 0) {
                System.out.println("No Garlic Knots Purchased...");
                return null;
            }
            // Positive # Only
            if (garlicQuantity > 0) {
                System.out.println("Garlic Knots Added to Order");
                return new GarlicKnots(garlicQuantity);
            }
            // Tell them if they enter a negative number
            System.out.println("Please enter 0 or a positive number.");
        }
    }

    //Checkout Time
    boolean checkout(OrderDetails order) {
        if (order.isEmpty()) {
            System.out.println("Please enter something to checkout!");
            return true;
        }
        System.out.println("\n===== CHECKOUT =====");
        System.out.print(order.getOrders());
        System.out.println("1: Place Order");
        System.out.println("0: Cancel Checkout");
        int choice = read.nextInt();
        read.nextLine();
        if (choice == 1) {
            //saving receipt of purchases for order
            try {
                String saveReceiptOrder = ReceiptInfo.save(order);
                System.out.println("Receipt saved to: " + saveReceiptOrder);
            } catch (IOException e) {
                System.out.println("Could not save the reciept: " + e.getMessage());
                return true;
            }

            return false;
        }

        return true;

    }

    public static void main(String[] args) {
        CustomerTerminal terminal = new CustomerTerminal();
        terminal.runProgram();
    }
}















































