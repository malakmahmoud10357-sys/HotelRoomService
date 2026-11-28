package hotel.manager;

import hotel.auth.AuthService;
import hotel.exception.RecordNotFoundException;
import hotel.exception.UnauthorizedException;
import hotel.model.Guest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GuestManager {
    private Map<Integer, Guest> guests = new HashMap<>();
    private int nextId = 1;
    private AuthService auth;

    public GuestManager(AuthService auth) { this.auth = auth; }

    public Guest add(String name, String phone) throws UnauthorizedException {
        auth.checkAccess();
        Guest g = new Guest(nextId++, name, phone);
        guests.put(g.getId(), g);
        return g;
    }

    public Guest get(int id) throws UnauthorizedException, RecordNotFoundException {
        auth.checkAccess();
        Guest g = guests.get(id);
        if (g == null) throw new RecordNotFoundException("Guest " + id + " not found");
        return g;
    }

    public List<Guest> getAll() throws UnauthorizedException {
        auth.checkAccess();
        return new ArrayList<>(guests.values());
    }

    public List<Guest> searchByName(String text) throws UnauthorizedException {
        auth.checkAccess();
        List<Guest> result = new ArrayList<>();
        for (Guest g : guests.values()) {
            if (g.getName().toLowerCase().contains(text.toLowerCase())) result.add(g);
        }
        return result;
    }

    public void update(int id, String name, String phone)
            throws UnauthorizedException, RecordNotFoundException {
        Guest g = get(id);
        g.setName(name);
        g.setPhone(phone);
    }

    public void delete(int id) throws UnauthorizedException, RecordNotFoundException {
        Guest g = get(id);
        if (g.isCheckedIn()) throw new IllegalStateException("Guest is still checked in");
        guests.remove(id);
    }
}