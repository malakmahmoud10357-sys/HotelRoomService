package hotel.model;

public abstract class ServiceItem implements Billable {
    private String name;
    private double unitPrice;

    public ServiceItem(String name, double unitPrice) {
        if (unitPrice < 0) throw new IllegalArgumentException("Price cannot be negative");
        this.name = name;
        this.unitPrice = unitPrice;
    }

    public String getName() { return name; }
    public double getUnitPrice() { return unitPrice; }

    @Override
    public String toString() {
        return getDescription() + " = $" + calculateCost();
    }
}