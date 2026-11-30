package se.lexicon.repository;

import se.lexicon.db.DatabaseManager;
import se.lexicon.model.Booking;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

// BookingRepository class implementing the UML diagram
public class BookingRepositoryImpl implements BookingRepository {

    // todo: inject connection and implement the crud operations

    @Override
    public int saveBooking(Booking booking) throws SQLException {
        return 0;
    }

    @Override
    public List<Booking> findByRoom(int id) throws SQLException {
        return List.of();
    }

    @Override
    public List<Booking> findByCustomer(int id) throws SQLException {
        return List.of();
    }

    @Override
    public List<Booking> findUpcoming() throws SQLException {
        return List.of();
    }

    @Override
    public DatabaseManager getDatabaseManager() {
        return null;
    }
}
