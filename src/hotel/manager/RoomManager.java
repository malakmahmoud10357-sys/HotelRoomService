package hotel.manager;

import hotel.auth.AuthService;
import hotel.exception.RoomNotAvailableException;
import hotel.exception.RoomNotFoundException;
import hotel.exception.UnauthorizedException;
import hotel.model.Guest;
import hotel.model.Room;
import java.util.ArrayList;
import java.util.List;

public class RoomManager {
    private List<Room> rooms = new ArrayList<>();
    private AuthService auth;

    public RoomManager(AuthService auth) { this.auth = auth; }

    public void add(Room room) throws UnauthorizedException {
        auth.checkAccess();
        for (Room r : rooms) {
            if (r.getRoomNumber() == room.getRoomNumber())
                throw new IllegalArgumentException("Room number already exists");
        }
        rooms.add(room);
    }

    public Room find(int number) throws UnauthorizedException, RoomNotFoundException {
        auth.checkAccess();
        for (Room r : rooms) {
            if (r.getRoomNumber() == number) return r;
        }
        throw new RoomNotFoundException("Room " + number + " not found");
    }

    public List<Room> getAll() throws UnauthorizedException {
        auth.checkAccess();
        return new ArrayList<>(rooms);
    }

    public void updatePrice(int number, double price)
            throws UnauthorizedException, RoomNotFoundException {
        find(number).setPricePerNight(price);
    }

    public void delete(int number) throws UnauthorizedException, RoomNotFoundException {
        Room r = find(number);
        if (!r.isAvailable()) throw new IllegalStateException("Room is occupied");
        rooms.remove(r);
    }

    public void checkIn(int number, Guest guest, int nights)
            throws UnauthorizedException, RoomNotFoundException, RoomNotAvailableException {
        Room r = find(number);
        if (!r.isAvailable()) throw new RoomNotAvailableException();
        if (guest.isCheckedIn()) throw new IllegalStateException("Guest already checked in");
        guest.checkIn(number, nights);
        r.setAvailable(false);
    }

    public void checkOut(Guest guest) throws UnauthorizedException, RoomNotFoundException {
        Room r = find(guest.getRoomNumber());
        r.setAvailable(true);
        guest.checkOut();
    }
}