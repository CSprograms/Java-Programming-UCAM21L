// UCAM21L | Session 18 | S18W2
// Initialize Time with hours and minutes; display total minutes

class Time {
    int hours, minutes;

    Time(int h, int m) {
        hours = h;
        minutes = m;
    }

    int totalMinutes() {
        return hours * 60 + minutes;
    }
}

public class WorkoutS18W2 {
    public static void main(String[] args) {
        Time time = new Time(Integer.parseInt(args[0]), Integer.parseInt(args[1]));
        System.out.println(time.totalMinutes());
    }
}
