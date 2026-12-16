// UCAM21L | Session 20 | S20W1
// Create static helper to convert Celsius to Fahrenheit (one decimal)

class Temperature {
    static double toFahrenheit(double celsius) {
        return celsius * 9 / 5 + 32;
    }
}

public class WorkoutS20W1 {
    public static void main(String[] args) {
        double celsius = Double.parseDouble(args[0]);
        System.out.printf(java.util.Locale.ROOT, "%.1f%n", Temperature.toFahrenheit(celsius));
    }
}
