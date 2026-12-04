package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class OrderDetails {
    List<Saleable> saleables = new ArrayList<>();

    public void add(Saleable saleable) {
        saleables.add(saleable);
    }

    //nothing added
    public boolean isEmpty() {
        return saleables.isEmpty();
    }

    public double getTotal() {
        double total = 0;
        //for the salables in the list call it saleable
        for (Saleable saleable : saleables) {
            total += saleable.getPrice();
        }
        return total;
    }


    public String getSaleables() {
        String orders = "";
        if (saleables.isEmpty()) {
            return "no items added yet";
        }
        //sellables # and format
        int number = 1;
        for (Saleable saleable : saleables) {
            //Format (Ex: 3 "orders of" garlic knots
            orders += number + ". " + saleable.getDescription() + "\n";
            orders += String.format("$%.2f\n", saleable.getPrice());
            //keeps listing them 1, 2, 3
            number++;
        }
        return orders;
    }
    public String getOrders() {
        //cool format line
        return "Order Receipt\n"
                + "------------------------------\n"
                + getSaleables()
                + "------------------------------\n"
                + String.format("Total Price: $%.2f\n", getTotal());

    }

}




