package se.lexicon;

import java.util.List;
import java.time.LocalDate;
import java.time.LocalTime;

public class Classroom {
    private int roomId;
    private String name;
    private int capacity;
    private String equipment; // Store as comma-separated string
    private boolean IsAccessible;

    public Classroom(int roomId, String name, int capacity, String equipment, boolean accessible) {
        this.roomId = roomId;
        this.name = name;
        this.capacity = capacity;
        this.equipment = equipment;
        this.IsAccessible = accessible;
    }

    // Getters for database operations
    public int getRoomId() { return roomId; }
    public String getName() { return name; }
    public int getCapacity() { return capacity; }
    public String getEquipment() { return equipment; }
    public boolean isAccessible() { return IsAccessible; }
}
