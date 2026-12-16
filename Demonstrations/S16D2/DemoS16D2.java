// UCAM21L | Session 16 | S16D2
// Model a Student class with name and mark fields
public class DemoS16D2 {
    public static void main(String[] a) throws Exception {
        Student s=new Student();s.name=a[0];s.mark=Integer.parseInt(a[1]);System.out.println(s.name+":"+s.mark);
    }
    static class Student{String name;int mark;}
}
