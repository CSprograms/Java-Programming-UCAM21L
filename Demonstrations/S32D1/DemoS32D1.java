// UCAM21L | Session 32 | S32D1
// Find first index of key; first argument key, remaining array
public class DemoS32D1 {
    public static void main(String[] a) throws Exception {
        int key=Integer.parseInt(a[0]),idx=-1;for(int i=1;i<a.length;i++){if(Integer.parseInt(a[i])==key){idx=i-1;break;}}System.out.println(idx);
    }
    
}
