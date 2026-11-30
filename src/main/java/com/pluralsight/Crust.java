package com.pluralsight;


public enum Crust{
    THIN("Thin"),
    REGULAR("Regular"),
    THICK("Thick"),
    CAULIFLOWER("Cauliflower");
        final String displayName;
    Crust(String displayName){
        this.displayName = displayName;
    }
}
