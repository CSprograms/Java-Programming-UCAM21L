// UCAM21L | Session 62 | S62D1
// Parse integer and handle invalid input
public class DemoS62D1 {
    public static void main(String[] a) throws Exception {
        try{System.out.println(Integer.parseInt(a[0]));}catch(NumberFormatException e){System.out.println("Invalid integer");}
    }
    
}
