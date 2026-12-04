
package Pizza;

import com.pluralsight.*;

import java.util.ArrayList;
import java.util.List;


public class Pizza implements Saleable {
        public Crust crustType;
        public PizzaSize size;
        public boolean stuffedCrust;


        //what cheeses cost here
        public List<Cheese> cheeses = new ArrayList<>();

        double cheeseTotal() {
                //goes through cheeses
                return cheeses.stream()
                        //gets prices
                        .mapToDouble(cheese -> cheese.getPrice(size))
                        //grab total for the size from
                        .sum();
        }


        // For our receipts
        String cheeseText() {
                return cheeses.stream() // Goes through the cheese list
                        .map(cheese -> cheese.toString())
                        .toList()
                        .toString();
        }

        // meat costs
        public List<Meat> meats = new ArrayList<>();

        double meatTotal() {
                return meats.stream()
                        .mapToDouble(meat -> meat.getPrice(size))
                        .sum();
        }

        String meatText() {
                return meats.stream()
                        .map(meat -> meat.toString())
                        .toList()
                        .toString();
        }

        //Toppings
        public List<Topping> toppings = new ArrayList<>();

        double toppingTotal() {
                return toppings.stream()
                        .mapToDouble(topping -> topping.getPrice(size))
                        //adding price of all toppings
                        .sum();
        }
        //adding sauces / sides
        public List<String> sauce = new ArrayList<>();
        public List<String> sides = new ArrayList<>();

        //Pizza Prices with all the addons while paying additional for cheese on a pizza
        @Override
        public double getPrice() {
               return size.basePrice + cheeseTotal()
                        + meatTotal() + toppingTotal();
        }
        public String getDescription(){
                //Descriptions for ingredients to make the pizza show
                return size.displaySize + " pizza" + ", " + crustType + " crust"
                        + "\nCheese: "  + cheeseText() + "\nMeats: " + meatText()
                        + "\nToppings: " + toppings + "\nSauce: "
                        + sauce + "\nSides: " + sides;

        }
}




