public class PizzaRolls {
    public static void main(String[] args) {
        // Pizza Rolls; double because they can be split
        double pizzaRollCount = 52d;

        // people; int because they're indivisible
        int personCount = 10;

        // calculate number of pizza rolls per person
        double pizzaRollsPerPerson = pizzaRollCount / personCount;

        // "%f" for floating point number, "%d" for decimal integer
        System.out.printf("Splitting %f Pizza Roll(s) between %d people yields %.2f per person", pizzaRollCount, personCount, pizzaRollsPerPerson);
    }
}
