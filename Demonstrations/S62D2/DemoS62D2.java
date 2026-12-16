// UCAM21L | Session 62 | S62D2
// Access String character at requested index; handle out of range
public class DemoS62D2 {
    public static void main(String[] a) throws Exception {
        try{System.out.println(a[0].charAt(Integer.parseInt(a[1])));}catch(IndexOutOfBoundsException e){System.out.println("Invalid index");}
    }
    
}
