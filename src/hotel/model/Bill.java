package hotel.model;

import java.util.ArrayList;
import java.util.List;

public class Bill {
    private Guest guest;
    private Room room;
    private int nights;
    private List<Billable> items = new ArrayList<>();

    public Bill(Guest guest, Room room, int nights) {
        this.guest = guest;
        this.room = room;
        this.nights = nights;
    }

    public void addItem(Billable item) {
        items.add(item);
    }

    public double calculateTotal() {
        double total = room.calculateRoomCost(nights);
        for (Billable b : items) {
            total += b.calculateCost();
        }
        return total;
    }

    public void print() {
        System.out.println("========== BILL ==========");
        System.out.println("Guest: " + guest.getName());
        System.out.println("Room " + room.getRoomNumber() + " (" + room.getType() + ") x " + nights
                + " nights = $" + String.format("%.2f", room.calculateRoomCost(nights)));

        for (Billable b : items) {
            System.out.println(b.getDescription() + " = $" + String.format("%.2f", b.calculateCost()));
        }

        System.out.println("TOTAL: $" + String.format("%.2f", calculateTotal()));
        System.out.println("==========================");
    }
}