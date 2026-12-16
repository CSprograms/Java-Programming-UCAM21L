// UCAM21L | Session 25 | S25D1
// Encapsulate a private mark; reject values outside 0..100
public class DemoS25D1 {
    public static void main(String[] a) throws Exception {
        Student s=new Student();s.set(Integer.parseInt(a[0]));System.out.println(s.get());
    }
    static class Student{private int mark;public void set(int m){if(m>=0&&m<=100)mark=m;}public int get(){return mark;}}
}
