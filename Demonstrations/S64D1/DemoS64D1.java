// UCAM21L | Session 64 | S64D1
// Throw IllegalArgumentException for negative age
public class DemoS64D1 {
    public static void main(String[] a) throws Exception {
        try{if(Integer.parseInt(a[0])<0)throw new IllegalArgumentException("Invalid age");System.out.println("Valid");}catch(IllegalArgumentException e){System.out.println(e.getMessage());}
    }
    
}
