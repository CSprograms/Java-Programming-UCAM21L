// UCAM21L | Session 23 | S23W2
// Declare final instance field through constructor; display assigned ID

class Student {
    final int id;

    Student(int id) {
        this.id = id;
    }
}

public class WorkoutS23W2 {
    public static void main(String[] args) {
        Student student = new Student(Integer.parseInt(args[0]));
        System.out.println(student.id);
    }
}
