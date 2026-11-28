package hotel.model;

public abstract class Room {
    private int roomNumber;
    private double pricePerNight;
    private boolean available = true;

    public Room(int roomNumber, double pricePerNight) {
        if (roomNumber <= 0) throw new IllegalArgumentException("Room number must be > 0");
        this.roomNumber = roomNumber;
        setPricePerNight(pricePerNight);
    }

    public int getRoomNumber() { return roomNumber; }
    public double getPricePerNight() { return pricePerNight; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public void setPricePerNight(double price) {
        if (price <= 0) throw new IllegalArgumentException("Price must be > 0");
        this.pricePerNight = price;
    }

    public abstract String getType();
    public abstract double calculateRoomCost(int nights);

    @Override
    public String toString() {
        return "Room " + roomNumber + " | " + getType() + " | $" + pricePerNight
                + "/night | " + (available ? "Available" : "Occupied");
    }
}