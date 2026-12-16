// UCAM21L | Session 16 | S16W2
// Define a TV class with channel and volume fields; create one object using two supplied
// values, then print both fields separated by a colon.

class TV {
    int channel;
    int volume;
}

public class WorkoutS16W2 {
    public static void main(String[] args) {
        TV tv = new TV();
        tv.channel = Integer.parseInt(args[0]);
        tv.volume = Integer.parseInt(args[1]);
        System.out.println(tv.channel + ":" + tv.volume);
    }
}
