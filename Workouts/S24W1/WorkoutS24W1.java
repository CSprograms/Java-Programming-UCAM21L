// UCAM21L | Session 24 | S24W1
// Abstract Employee pay; hourly employee earns hours times rate

abstract class Employee {
    abstract int pay();
}

class HourlyEmployee extends Employee {
    int hours, rate;

    HourlyEmployee(int hours, int rate) {
        this.hours = hours;
        this.rate = rate;
    }

    @Override
    int pay() { return hours * rate; }
}

public class WorkoutS24W1 {
    public static void main(String[] args) {
        Employee employee = new HourlyEmployee(Integer.parseInt(args[0]), Integer.parseInt(args[1]));
        System.out.println(employee.pay());
    }
}
