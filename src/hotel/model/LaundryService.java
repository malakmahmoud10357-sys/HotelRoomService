package hotel.model;

public class LaundryService extends ServiceItem {
    private int pieces;

    public LaundryService(int pieces) {
        super("Laundry", 5.0);
        if (pieces <= 0) throw new IllegalArgumentException("Pieces must be > 0");
        this.pieces = pieces;
    }

    @Override
    public double calculateCost() {
        return getUnitPrice() * pieces;
    }

    @Override
    public String getDescription() {
        return "Laundry: " + pieces + " pieces";
    }
}