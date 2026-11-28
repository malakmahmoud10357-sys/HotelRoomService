package hotel.model;

public class DeluxeRoom extends Room {
    public DeluxeRoom(int roomNumber, double price) { super(roomNumber, price); }

    @Override
    public String getType() { return "Deluxe"; }

    @Override
    public double calculateRoomCost(int nights) { return getPricePerNight() * nights * 1.15; }
}