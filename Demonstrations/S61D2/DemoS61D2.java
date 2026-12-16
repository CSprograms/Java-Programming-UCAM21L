public class DemoS61D2 {
    public static void main(String[] args) {
        int a = Integer.parseInt(args[0]), b = Integer.parseInt(args[1]);
        System.out.printf(java.util.Locale.ROOT, "wrong=%d correct=%.1f%n", (a + b) / 2, (a + b) / 2.0);
    }
}
