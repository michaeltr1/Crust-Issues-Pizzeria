package Pizza;

public enum Crust{
    //Fixed Set of Constraints for Customers to Select
    THIN("Thin"),
    REGULAR("Regular"),
    THICK("Thick"),
    CAULIFLOWER("Cauliflower");
        public final String displayName;
        Crust(String displayName){

            this.displayName = displayName;
    }
}
