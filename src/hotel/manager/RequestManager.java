package hotel.manager;

import hotel.auth.AuthService;
import hotel.exception.RecordNotFoundException;
import hotel.exception.UnauthorizedException;
import hotel.model.Guest;
import hotel.model.Request;
import hotel.model.ServiceItem;
import hotel.model.Staff;
import java.util.ArrayList;
import java.util.List;

public class RequestManager {
    private List<Request> requests = new ArrayList<>();
    private int nextId = 1;
    private AuthService auth;

    public RequestManager(AuthService auth) { this.auth = auth; }

    public Request create(Guest guest, ServiceItem service) throws UnauthorizedException {
        auth.checkAccess();
        if (!guest.isCheckedIn()) throw new IllegalStateException("Guest must be checked in");
        Request r = new Request(nextId++, guest, service);
        requests.add(r);
        return r;
    }

    public Request find(int id) throws UnauthorizedException, RecordNotFoundException {
        auth.checkAccess();
        for (Request r : requests) {
            if (r.getId() == id) return r;
        }
        throw new RecordNotFoundException("Request " + id + " not found");
    }

    public List<Request> getAll() throws UnauthorizedException {
        auth.checkAccess();
        return new ArrayList<>(requests);
    }

    public List<Request> getByGuest(Guest guest) throws UnauthorizedException {
        auth.checkAccess();
        List<Request> result = new ArrayList<>();
        for (Request r : requests) {
            if (r.getGuest().getId() == guest.getId()) result.add(r);
        }
        return result;
    }

    public void assignStaff(int id, Staff staff) throws UnauthorizedException, RecordNotFoundException {
        find(id).setAssignedStaff(staff);
    }

    public void markDone(int id) throws UnauthorizedException, RecordNotFoundException {
        find(id).setStatus(Request.Status.DONE);
    }

    public void delete(int id) throws UnauthorizedException, RecordNotFoundException {
        requests.remove(find(id));
    }
}