// UCAM21L | Session 48 | S48W2
// Override default label method in an implementing class

interface Label {
    default String label(String value) {
        return "Default:" + value;
    }
}

class CustomLabel implements Label {
    @Override
    public String label(String value) {
        return "Custom:" + value;
    }
}

public class WorkoutS48W2 {
    public static void main(String[] args) {
        Label label = new CustomLabel();
        System.out.println(label.label(args[0]));
    }
}
