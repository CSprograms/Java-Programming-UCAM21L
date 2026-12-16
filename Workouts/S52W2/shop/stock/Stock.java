package shop.stock;

public class Stock {
    private final int count;

    public Stock(int count) {
        this.count = count;
    }

    public int doubledCount() {
        return count * 2;
    }
}
