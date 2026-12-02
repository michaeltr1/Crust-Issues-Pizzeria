package com.pluralsight;

public enum Crust{
    //Fixed Set of Constraints for Customers to Select
    THIN("Thin"),
    REGULAR("Regular"),
    THICK("Thick"),
    CAULIFLOWER("Cauliflower");
        final String displayName;
        Crust(String displayName){

            this.displayName = displayName;
    }
}
