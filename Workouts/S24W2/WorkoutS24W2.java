// UCAM21L | Session 24 | S24W2
// Abstract Converter with implementations for minutes to seconds or hours to seconds

abstract class Converter {
    abstract long seconds(int value);
}

class Minutes extends Converter {
    @Override
    long seconds(int value) { return value * 60L; }
}

class Hours extends Converter {
    @Override
    long seconds(int value) { return value * 3600L; }
}

public class WorkoutS24W2 {
    public static void main(String[] args) {
        Converter converter = args[0].equals("min") ? new Minutes() : new Hours();
        System.out.println(converter.seconds(Integer.parseInt(args[1])));
    }
}
