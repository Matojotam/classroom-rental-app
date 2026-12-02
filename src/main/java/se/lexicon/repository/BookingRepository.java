package se.lexicon.repository;

import se.lexicon.model.Booking;

import java.sql.SQLException;
import java.util.List;

public interface BookingRepository {

    int saveBooking(Booking booking) throws SQLException;

    List<Booking> findByRoom(int id) throws SQLException;

    List<Booking> findByCustomer(int id) throws SQLException;

    List<Booking> findUpcoming() throws SQLException;
}