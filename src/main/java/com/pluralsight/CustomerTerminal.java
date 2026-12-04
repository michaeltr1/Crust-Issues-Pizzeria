package com.pluralsight;
import Pizza.Pizza;
import Pizza.Crust;
import Pizza.PizzaSize;
import Pizza.Meat;
import Pizza.Cheese;
import Pizza.Topping;

import java.util.List;
import java.util.Scanner;

//Listing all of the stuff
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
            int orderChoice = read.nextInt();
            if (orderChoice == 1) {
                OrderDetails order = new OrderDetails();
                boolean addingSaleables = true;
                while (addingSaleables) {
                    System.out.println("\n=====Current Order=====");
                    System.out.println("1: Add Pizza");
                    System.out.println("2: Add Drink");
                    System.out.println("3: Add Garlic Knots");
                    System.out.println("4: Add Checkout");
                    System.out.println("5: Cancel Order");
                    int saleableChoice = read.nextInt();
                    read.nextLine();

                    switch (saleableChoice) {
                        //adding choices for purchases
                        case 1 -> order.add(selectPizza());
                        case 2 -> order.add(selectDrink());
                        case 3 -> order.add(selectGarlicKnots());
                        case 4 -> addingSaleables = checkout(order);
                        case 5 -> cancelOrder(order);
                        {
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
            int sizeChoice = read.nextInt();
            read.nextLine();
            pizza.size = sizes[sizeChoice - 1];
        }


        int sizeChoice = read.nextInt();
        read.nextLine();







        }
}





