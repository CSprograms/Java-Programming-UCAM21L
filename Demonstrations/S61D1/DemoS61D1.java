// UCAM21L | Session 61 | S61D1
// Show a handled division by zero versus valid integer division
public class DemoS61D1 {
    public static void main(String[] a) throws Exception {
        try{System.out.println(Integer.parseInt(a[0])/Integer.parseInt(a[1]));}catch(ArithmeticException e){System.out.println("ArithmeticException");}
    }
    
}
