// UCAM21L | Session 8 | S08D2
// Switch menu: 1=add, 2=subtract; otherwise invalid
public class DemoS08D2 {
    public static void main(String[] args) {
        int choice = Integer.parseInt(args[0]);
        switch (choice) {
            case 1:
                System.out.println(Integer.parseInt(args[1]) + Integer.parseInt(args[2]));
                break;
            case 2:
                System.out.println(Integer.parseInt(args[1]) - Integer.parseInt(args[2]));
                break;
            default:
                System.out.println("Invalid");
        }
    }
}
