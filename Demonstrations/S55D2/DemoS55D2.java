// UCAM21L | Session 55 | S55D2
// Combine package model and service classes: gross = basic + allowance
public class DemoS55D2 {
    public static void main(String[] a) throws Exception {
        System.out.println(service.Pay.gross(new model.Employee(Integer.parseInt(a[0]),Integer.parseInt(a[1]))));
    }
    
}
