// UCAM21L | Session 38 | S38D1
// Count nonoverlapping occurrences of nonempty substring
public class DemoS38D1 {
    public static void main(String[] a) throws Exception {
        String s=a[0],p=a[1];int c=0,i=0;while((i=s.indexOf(p,i))>=0){c++;i+=p.length();}System.out.println(c);
    }
    
}
