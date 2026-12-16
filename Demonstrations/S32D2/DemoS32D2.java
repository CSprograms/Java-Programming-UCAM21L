public class DemoS32D2 {
    public static void main(String[] args) {
        int[] a = new int[args.length];
        for (int i = 0; i < a.length; i++) a[i] = Integer.parseInt(args[i]);
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) if (a[j] < a[min]) min = j;
            int temp = a[i]; a[i] = a[min]; a[min] = temp;
        }
        System.out.println(java.util.Arrays.toString(a));
    }
}
