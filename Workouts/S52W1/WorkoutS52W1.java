// UCAM21L | Session 52 | S52W1
// Create package college.staff; define public Staff class returning name
import college.staff.Staff;

public class WorkoutS52W1 {
    public static void main(String[] args) {
        Staff staff = new Staff(args[0]);
        System.out.println(staff.getName());
    }
}
