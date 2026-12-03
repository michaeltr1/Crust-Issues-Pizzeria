package com.pluralsight;

public class Topping {
    final String name;
    final boolean extra;

    public Topping(String name, boolean extra) {
        this.name = name;
        this.extra = extra;
    }

    //Getters
    public String getName() {return name;}
    public boolean isExtra() {return extra;}
    public double getPrice(PizzaSize size) {
        //toppings that aren't extra are 0
        return 0;
    }
    @Override
    public String toString() {
        if (extra) {
            return "Extra " + name;
        } else {
            return name;
        }
    }
}
