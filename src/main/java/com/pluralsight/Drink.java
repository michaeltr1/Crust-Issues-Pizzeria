package com.pluralsight;

public class Drink {
    //Tracking sizes and flavors drinks here
    public class Drink implements Saleable {
        //sizes for drinks S, M , L and Flavor
        DrinkSize size;
        String drinkType;

        //Constructors for different drink types
        public Drink(Drinksize size, String drinkType) {
            this.size = size;
            this.drinkType = drinkType;
        }

        //Receiving price from enum branch
        @Override
        public String getDescription() {
            //grabbing from DrinkSize PS double check this is right variable name before merging
            return size.displayName + " " + flavor + " drink";
        }
    }
}
