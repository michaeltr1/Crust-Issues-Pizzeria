package com.pluralsight;
//For any meat toppings: charge meats size + extra price
public class Meat extends Topping{
    public Meat(String name, boolean extra) {
        super(name,extra);

    }
    @Override
    public double getPrice(PizzaSize size) {
        if(extra) {
            return size.meatPrice + size.extraMeatPrice;
        }
        return size.meatPrice;
    }
}
