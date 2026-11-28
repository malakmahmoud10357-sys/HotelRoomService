package hotel.model;

public abstract class Person {
    private int id;
    private String name;
    private String phone;

    public Person(int id, String name, String phone) {
        this.id = id;
        setName(name);
        setPhone(phone);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Name cannot be empty");
        this.name = name.trim();
    }

    public void setPhone(String phone) {
        if (phone == null || phone.trim().isEmpty())
            throw new IllegalArgumentException("Phone cannot be empty");
        this.phone = phone.trim();
    }

    public abstract String getRole();

    @Override
    public String toString() {
        return "[" + getRole() + "] ID=" + id + " | " + name + " | " + phone;
    }
}