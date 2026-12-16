// UCAM21L | Session 25 | S25W1
// Encapsulate nonnegative price with getter and validation; invalid leaves 0

class Product {
    private int price;

    public void setPrice(int price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    public int getPrice() { return price; }
}

public class WorkoutS25W1 {
    public static void main(String[] args) {
        Product product = new Product();
        product.setPrice(Integer.parseInt(args[0]));
        System.out.println(product.getPrice());
    }
}
