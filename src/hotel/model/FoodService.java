package hotel.model;

public class FoodService extends ServiceItem {
    private int quantity;

    public FoodService(String name, double unitPrice, int quantity) {
        super(name, unitPrice);
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be > 0");
        this.quantity = quantity;
    }

    @Override
    public double calculateCost() {
        return getUnitPrice() * quantity;
    }

    @Override
    public String getDescription() {
        return "Food: " + getName() + " x" + quantity;
    }
}