package hotel.model;

public class Staff extends Person {
    private String position;

    public Staff(int id, String name, String phone, String position) {
        super(id, name, phone);
        this.position = position;
    }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    @Override
    public String getRole() { return "Staff - " + position; }
}