// UCAM21L | Session 6 | S06W2
// Extract hundreds, tens and units of a three-digit number

public class WorkoutS06W2 {
    public static void main(String[] args) {
        int number = Integer.parseInt(args[0]);
        int hundreds = number / 100;
        int tens = number / 10 % 10;
        int units = number % 10;
        System.out.println(hundreds + " " + tens + " " + units);
    }
}
