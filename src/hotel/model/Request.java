package hotel.model;

public class Request {
    public enum Status { PENDING, DONE }

    private int id;
    private Guest guest;
    private ServiceItem service;
    private Staff assignedStaff;
    private Status status = Status.PENDING;

    public Request(int id, Guest guest, ServiceItem service) {
        this.id = id;
        this.guest = guest;
        this.service = service;
    }

    public int getId() { return id; }
    public Guest getGuest() { return guest; }
    public ServiceItem getService() { return service; }
    public Staff getAssignedStaff() { return assignedStaff; }
    public void setAssignedStaff(Staff staff) { this.assignedStaff = staff; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    @Override
    public String toString() {
        return "Request #" + id + " | Guest: " + guest.getName() + " | " + service.getDescription()
                + " | " + status + " | Staff: "
                + (assignedStaff == null ? "-" : assignedStaff.getName());
    }
}