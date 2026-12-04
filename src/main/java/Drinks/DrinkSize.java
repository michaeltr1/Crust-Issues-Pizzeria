package Drinks;
// Tracks 3 Drink Sizes with Prices
public enum DrinkSize {
    SMALL("Small", 2.00),
    MEDIUM("Medium", 2.50),
    LARGE("Large", 3.00);
    //Display Size to customer
    public final String displaySize;
    public final double price;

    DrinkSize(String displaySize, double price) {
        this.displaySize = displaySize;
        this.price = price;
    }
}
