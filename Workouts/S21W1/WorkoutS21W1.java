// UCAM21L | Session 21 | S21W1
// Extend Person with Student roll number and print both

class Person {
    String name;

    Person(String name) {
        this.name = name;
    }
}

class Student extends Person {
    int rollNumber;

    Student(String name, int rollNumber) {
        super(name);
        this.rollNumber = rollNumber;
    }
}

public class WorkoutS21W1 {
    public static void main(String[] args) {
        Student student = new Student(args[0], Integer.parseInt(args[1]));
        System.out.println(student.name + ":" + student.rollNumber);
    }
}
