// UCAM21L | Session 63 | S63D2
// Nested try: parse index, access array [7,8]
public class DemoS63D2 {
    public static void main(String[] a) throws Exception {
        try{int i=Integer.parseInt(a[0]);try{int[] x={7,8};System.out.println(x[i]);}catch(ArrayIndexOutOfBoundsException e){System.out.println("Index error");}}catch(NumberFormatException e){System.out.println("Number error");}
    }
    
}
