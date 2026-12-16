// UCAM21L | Session 21 | S21D1
// Extend Employee with Manager allowance; display total salary
public class DemoS21D1 {
    public static void main(String[] a) throws Exception {
        Manager m=new Manager(Integer.parseInt(a[0]),Integer.parseInt(a[1]));System.out.println(m.total());
    }
    static class Employee{int salary;Employee(int s){salary=s;}}static class Manager extends Employee{int allowance;Manager(int s,int a){super(s);allowance=a;}int total(){return salary+allowance;}}
}
