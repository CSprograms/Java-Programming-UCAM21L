// UCAM21L | Session 51 | S51W1
// Import a public class from a package named school and print ID
import school.Student;

public class WorkoutS51W1 {
    public static void main(String[] args) {
        Student student = new Student(Integer.parseInt(args[0]));
        System.out.println(student.getId());
    }
}
