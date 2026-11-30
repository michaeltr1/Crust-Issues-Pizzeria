package com.pluralsight;

public enum PizzaSize {
    //Prices per pizza/per topping with differing sizes
    // Format - Base Price, Meat, Extra Meat, Cheese, xCheese
    PERSONAL("Personal 8\"", 8.50, 1.00, .50, .75, .30),
    MEDIUM("Medium 12\"", 12.00, 2.00, 1.00, 1.50, .60),
    LARGE("Large 16\"", 16.50, 3.00, 1.5, 2.25, .9);

    final String displaySize;
    final double basePrice;
    final double meatPrice;
    final double extraMeatPrice;
    final double cheesePrice;
    final double extraCheesePrice;

    PizzaSize(String displaySize, double basePrice, double meatPrice, double extraMeatPrice, double cheesePrice, double extraCheesePrice) {
        this.displaySize = displaySize;
        this.basePrice = basePrice;
        this.meatPrice = meatPrice;
        this.extraMeatPrice = extraMeatPrice;
        this.cheesePrice = cheesePrice;
        this.extraCheesePrice = extraCheesePrice;
    }
}

