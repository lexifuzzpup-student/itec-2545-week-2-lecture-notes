public class Temp {
    public static void main(String[] args) {
        // date configuration
        String currentMonth = "January";
        int currentDay = 11;

        // forecast information
        double forecastHigh = 19.4d;
        double forecastLow = -3.7d;

        // calculations and output
        double forecastDifference = forecastHigh - forecastLow;
        System.out.printf("On %s %d, the difference between the forecasted high and low is %.1fF", currentMonth, currentDay, forecastDifference);
    }
}
