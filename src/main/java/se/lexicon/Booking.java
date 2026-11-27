package se.lexicon;

import java.time.LocalDate;
import java.time.LocalTime;

public class Booking {
    private final int bookingId;
    private final int customerId;
    private final int classroomId;
    private final LocalDate date;
    private final LocalTime startTime;
    private final LocalTime endTime;
    private final String comments;

    public Booking(int bookingId, int customerId, int classroomId, LocalDate date, LocalTime startTime, LocalTime endTime, String comments) {
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.classroomId = classroomId;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.comments = comments;
    }

    public int getBookingId() {
        return bookingId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public int getClassroomId() {
        return classroomId;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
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