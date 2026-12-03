package Drinks;


import com.pluralsight.Saleable;

//Tracking sizes and flavors drinks here
    public class Drink implements Saleable {
        //sizes for drinks S, M , L and Flavor
        DrinkSize size;
        String drinkType;

        //Constructors for different drink types
        public Drink(DrinkSize size, String drinkType) {
            this.size = size;
            this.drinkType = drinkType;

        }
        public double getPrice(){
            return size.price;
        }
        //Receiving price from enum branch DrinkSize
        public String getDescription() {
            //grabbing from DrinkSize PS double check this is right variable name before merging
            return size.displaySize + " " + drinkType + " drink";
        }
    }
