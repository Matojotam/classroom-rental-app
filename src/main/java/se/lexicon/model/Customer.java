package se.lexicon.model;

import java.util.List;

public class Customer {
    private final int id;
    private final String name;
    private final CustomerType type;
    private final String contactInfo;

    public Customer(int id, String name, CustomerType type, String contactInfo) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.contactInfo = contactInfo;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public CustomerType getType() {
        return type;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public void register() {
        // Implementation for registering customer
    }

    public List<Booking> getBookings() {
        // Implementation for retrieving bookings
        return null;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type=" + type +
                ", contactInfo='" + contactInfo + '\'' +
                '}';
    }
}
