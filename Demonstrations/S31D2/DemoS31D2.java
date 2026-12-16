public class DemoS31D2 {
    public static void main(String[] args) {
        int[] a = new int[args.length];
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            a[i] = Integer.parseInt(args[i]);
            sum += a[i];
        }
        double average = (double) sum / a.length;
        int count = 0;
        for (int x : a) if (x > average) count++;
        System.out.println(count);
    }
}
