package hotel.model;

public class CleaningService extends ServiceItem {
    public CleaningService() {
        super("Room Cleaning", 20.0);
    }

    @Override
    public double calculateCost() {
        return getUnitPrice();
    }

    @Override
    public String getDescription() {
        return "Room Cleaning";
    }
}