// UCAM21L | Session 63 | S63D1
// Handle NumberFormatException and ArithmeticException separately
public class DemoS63D1 {
    public static void main(String[] a) throws Exception {
        try{System.out.println(Integer.parseInt(a[0])/Integer.parseInt(a[1]));}catch(NumberFormatException e){System.out.println("Bad number");}catch(ArithmeticException e){System.out.println("Zero divisor");}
    }
    
}
