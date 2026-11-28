package hotel.model;

public class Guest extends Person {
    private int roomNumber;
    private int nights;

    public Guest(int id, String name, String phone) {
        super(id, name, phone);
    }

    public int getRoomNumber() { return roomNumber; }
    public int getNights() { return nights; }

    public void checkIn(int roomNumber, int nights) {
        if (nights <= 0) throw new IllegalArgumentException("Nights must be > 0");
        this.roomNumber = roomNumber;
        this.nights = nights;
    }

    public void checkOut() {
        this.roomNumber = 0;
        this.nights = 0;
    }

    public boolean isCheckedIn() { return roomNumber != 0; }

    @Override
    public String getRole() { return "Guest"; }

    @Override
    public String toString() {
        return super.toString() + (isCheckedIn()
                ? " | Room " + roomNumber + " (" + nights + " nights)"
                : " | Not checked in");
    }
}