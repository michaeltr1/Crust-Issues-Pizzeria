package com.pluralsight;

public class GarlicKnots implements Saleable {
    //Price of Knots are 1.50 only price - final
    static final double Price = 1.50;

    int amountOfKnots;

    public GarlicKnots(int amountOfKnots) {
        this.amountOfKnots = amountOfKnots;
    }

    @Override
    public double getPrice() {
        return Price * amountOfKnots;
    }

    //double check this
    @Override
    public String getDescription() {
        if (amountOfKnots == 1) {
            return "1 Order of Garlic Knots";
        }else{
            return amountOfKnots + " orders of Garlic Knots";
        }
    }
}

