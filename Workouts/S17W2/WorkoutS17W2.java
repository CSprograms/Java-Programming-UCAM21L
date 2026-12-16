// UCAM21L | Session 17 | S17W2
// Create a Product object and change its price using setter

class Product {
    private int price;

    void setPrice(int value) {
        price = value;
    }

    int getPrice() {
        return price;
    }
}

public class WorkoutS17W2 {
    public static void main(String[] args) {
        Product product = new Product();
        product.setPrice(Integer.parseInt(args[0]));
        product.setPrice(Integer.parseInt(args[1]));
        System.out.println(product.getPrice());
    }
}
