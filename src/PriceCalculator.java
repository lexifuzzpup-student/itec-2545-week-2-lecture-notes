public class PriceCalculator {
    public static void main(String[] args) {
        // item unit configuration
        String itemName = "scoop(s) of ice cream";
        double itemUnitPrice = 1.99d;

        // user action
        int unitsPurchased = 4;

        // calculation and output
        double finalPrice = itemUnitPrice * unitsPurchased;
        System.out.printf("%d %s at $%.2f/unit costs $%.2f", unitsPurchased, itemName, itemUnitPrice, finalPrice);
    }
}
