package se.lexicon.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Booking {
    private final int id;
    private final int customerId;
    private final int classroomId;
    private final LocalDateTime startTime;
    private final LocalDateTime endTime;
    private final String comments;

    public Booking(int id, int customerId, int classroomId, LocalDateTime startTime, LocalDateTime endTime, String comments) {
        this.id = id;
        this.customerId = customerId;
        this.classroomId = classroomId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.comments = comments;
    }

    public int getId() {
        return id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public int getClassroomId() {
        return classroomId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public String getComments() {
        return comments;
    }

    public boolean validate() {
        // Implementation for validation
        return true;
    }

    public boolean hasConflict() {
        // Implementation for conflict checking
        return false;
    }
}