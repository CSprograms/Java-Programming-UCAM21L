// UCAM21L | Session 50 | S50W2
// Create package finance with public Interest class; static method returns 10% of integer
// amount
import finance.Interest;

public class WorkoutS50W2 {
    public static void main(String[] args) {
        double interest = Interest.calculate(Integer.parseInt(args[0]));
        if (interest == (int) interest) {
            System.out.println((int) interest);
        } else {
            System.out.println(interest);
        }
    }
}
