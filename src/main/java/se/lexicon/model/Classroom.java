package se.lexicon.model;

public class Classroom {
    private final int id;
    private final String name;
    private final int capacity;
    private final String equipment;
    private final boolean isAccessible;

    public Classroom(int id, String name, int capacity, String equipment, boolean isAccessible) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.equipment = equipment;
        this.isAccessible = isAccessible;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getCapacity() { return capacity; }
    public String getEquipment() { return equipment; }
    public boolean isAccessible() { return isAccessible; }
}
