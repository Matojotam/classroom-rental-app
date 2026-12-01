package se.lexicon.repository;

import se.lexicon.model.Booking;
import se.lexicon.db.DatabaseManager;

import java.sql.SQLException;
import java.util.List;

public interface BookingRepository {

    // CREATE
    int saveBooking(Booking booking) throws SQLException;

    // READ - Find bookings by room
    List<Booking> findByRoom(int id) throws SQLException;

    // READ - Find bookings by customer
    List<Booking> findByCustomer(int id) throws SQLException;

    // READ - Find upcoming bookings
    List<Booking> findUpcoming() throws SQLException;

    // Database connection
    DatabaseManager getDatabaseManager();
}
