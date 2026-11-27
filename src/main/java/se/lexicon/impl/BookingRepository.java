package se.lexicon.impl;

import se.lexicon.Booking;
import se.lexicon.DatabaseManager;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface BookingRepository {
    int saveBooking(Booking booking) throws SQLException;
    List<Booking> findByRoom(int roomId) throws SQLException;
    List<Booking> findByCustomer(int customerId) throws SQLException;
    List<Booking> findUpcoming() throws SQLException;
    boolean checkConflict(int classroomId, LocalDate date, LocalTime startTime, LocalTime endTime) throws SQLException;
    DatabaseManager getDatabaseManager();
}
