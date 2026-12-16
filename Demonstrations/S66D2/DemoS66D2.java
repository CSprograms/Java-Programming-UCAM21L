public class DemoS66D2 {
    static class Worker extends Thread {
        private final int n;
        Worker(int n) { this.n = n; }
        public void run() {
            StringBuilder s = new StringBuilder();
            for (int i=n; i>=1; i--) {
                if (s.length()>0) s.append(" ");
                s.append(i);
            }
            System.out.println(s);
        }
    }
    public static void main(String[] args) throws InterruptedException {
        Worker w = new Worker(Integer.parseInt(args[0]));
        w.start(); w.join();
    }
}
