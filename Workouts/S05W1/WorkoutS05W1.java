// UCAM21L | Session 5 | S05W1
// Calculate simple interest P*r*t/100

public class WorkoutS05W1 {
    public static void main(String[] args) {
        double principal = Double.parseDouble(args[0]);
        double rate = Double.parseDouble(args[1]);
        double years = Double.parseDouble(args[2]);
        double interest = principal * rate * years / 100;
        System.out.println(interest);
    }
}
