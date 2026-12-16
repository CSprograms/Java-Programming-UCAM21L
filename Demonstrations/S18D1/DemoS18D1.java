public class DemoS18D1 {
    static class Duck {
        final int size;
        Duck(int size) { this.size = size; }
    }
    public static void main(String[] args) {
        Duck duck = new Duck(Integer.parseInt(args[0]));
        System.out.println(duck.size);
    }
}
