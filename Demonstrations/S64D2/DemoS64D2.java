// UCAM21L | Session 64 | S64D2
// Show finally runs after success or failure
public class DemoS64D2 {
    public static void main(String[] a) throws Exception {
        try{System.out.println(Integer.parseInt(a[0])/Integer.parseInt(a[1]));}catch(ArithmeticException e){System.out.println("Error");}finally{System.out.println("Done");}
    }
    
}
