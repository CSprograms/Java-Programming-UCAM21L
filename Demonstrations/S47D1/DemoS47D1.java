// UCAM21L | Session 47 | S47D1
// Extend interface Named with Scored; implement both methods
public class DemoS47D1 {
    public static void main(String[] a) throws Exception {
        Scored s=new Student(a[0],Integer.parseInt(a[1]));System.out.println(s.name()+":"+s.score());
    }
    interface Named{String name();}interface Scored extends Named{int score();}static class Student implements Scored{String name;int mark;Student(String n,int m){name=n;mark=m;}public String name(){return name;}public int score(){return mark;}}
}
