package com.pluralsight;
//Apparently my pizza shop charges people extra money for just having cheese on their pizza so adding it here.
public class Cheese extends Topping {
    public Cheese(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public double getPrice(PizzaSize size) {
        if (extra) {
            return size.cheesePrice + size.extraCheesePrice;
        }
        //if no extra
        else {
            return size.cheesePrice;
        }
    }
}
