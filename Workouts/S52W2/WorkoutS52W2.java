// UCAM21L | Session 52 | S52W2
// Create package shop.stock; public Stock class returns doubled item count
import shop.stock.Stock;

public class WorkoutS52W2 {
    public static void main(String[] args) {
        Stock stock = new Stock(Integer.parseInt(args[0]));
        System.out.println(stock.doubledCount());
    }
}
