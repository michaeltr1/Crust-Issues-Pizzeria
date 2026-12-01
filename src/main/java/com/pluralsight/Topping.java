package com.pluralsight;

public class Topping {
    final String name;
    final String toppingType;
    final boolean extra;

    public Topping(String name, String toppingType, boolean extra) {
        this.name = name;
        this.toppingType = toppingType;
        this.extra = extra;
    }
    //Getters
        public String getName(){
            return name;
        }

        public String getToppingType () {
            return toppingType;
        }

        public boolean isExtra () {
            return extra;
        }



    @Override
    public String toString() {
        if (extra) {
            return name + " " + toppingType;
        }else {
            return name + " " + toppingType;
    }
}
