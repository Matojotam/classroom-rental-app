package se.lexicon;

import java.time.LocalDate;
import java.time.LocalTime;

public class Booking {
    private int bookingId;
    private int customerId;
    private int classroomId;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private String comments;

    // Constructor for database insertion
    public Booking(int customerId, int classroomId, LocalDate date, LocalTime startTime, LocalTime endTime, String comments) {
        this.customerId = customerId;
        this.classroomId = classroomId;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.comments = comments;
    }

    public Booking(int bookingId, int customerId, int classroomId, LocalDate date, LocalTime startTime, LocalTime endTime, String comments) {

    }

    // Getters for database operations
    public int getCustomerId() { return customerId; }
    public int getClassroomId() { return classroomId; }
    public LocalDate getDate() { return date; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }
    public String getComments() { return comments; }

    public boolean validate() {
        // Implementation for validation
        return true;
    }

    public boolean hasConflict() {
        // Implementation for conflict checking
        return false;
    }
}
