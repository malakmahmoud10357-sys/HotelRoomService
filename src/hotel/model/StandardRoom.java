package hotel.model;

public class StandardRoom extends Room {
    public StandardRoom(int roomNumber, double price) { super(roomNumber, price); }

    @Override
    public String getType() { return "Standard"; }

    @Override
    public double calculateRoomCost(int nights) { return getPricePerNight() * nights; }
}