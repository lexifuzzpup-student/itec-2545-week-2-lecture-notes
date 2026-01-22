public class StringModification {
    public static void main(String[] args) {
        // location input
        String city = "Minneapolis";
        String state = "mn";

        // string formatting
        String formattedLocation = city + ", " + state.toUpperCase();

        // write formatted string to console
        System.out.println(formattedLocation);
    }
}
