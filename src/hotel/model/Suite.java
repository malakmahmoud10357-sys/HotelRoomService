package hotel.model;

public class Suite extends Room {
    public Suite(int roomNumber, double price) { super(roomNumber, price); }

    @Override
    public String getType() { return "Suite"; }

    @Override
    public double calculateRoomCost(int nights) { return getPricePerNight() * nights + 50; }
}