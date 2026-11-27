package se.lexicon;

public class Classroom {
    private final int roomId;
    private final String name;
    private final int capacity;
    private final String equipment;
    private final boolean isAccessible;

    public Classroom(int roomId, String name, int capacity, String equipment, boolean isAccessible) {
        this.roomId = roomId;
        this.name = name;
        this.capacity = capacity;
        this.equipment = equipment;
        this.isAccessible = isAccessible;
    }

    public int getRoomId() { return roomId; }
    public String getName() { return name; }
    public int getCapacity() { return capacity; }
    public String getEquipment() { return equipment; }
    public boolean isAccessible() { return isAccessible; }
}
