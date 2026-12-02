package se.lexicon.repository;

import se.lexicon.model.Booking;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BookingRepositoryImpl implements BookingRepository {

    private final Connection connection;

    public BookingRepositoryImpl(Connection connection) {
        this.connection = connection;
    }

    // =========================
    // CREATE
    // =========================

    @Override
    public int saveBooking(Booking booking) throws SQLException {

        if (!booking.validate()) {
            throw new IllegalArgumentException("Invalid booking details");
        }

        String sql = "INSERT INTO Booking " +
                "(customer_id, classroom_id, start_time, end_time, comments) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement stmt =
                     connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, booking.getCustomerId());
            stmt.setInt(2, booking.getClassroomId());
            stmt.setTimestamp(3, Timestamp.valueOf(booking.getStartTime()));
            stmt.setTimestamp(4, Timestamp.valueOf(booking.getEndTime()));
            stmt.setString(5, booking.getComments());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        return 0;
    }


    // =========================
    // FIND BY ROOM
    // =========================

    @Override
    public List<Booking> findByRoom(int id) throws SQLException {

        List<Booking> bookings = new ArrayList<>();

        String sql = "SELECT * FROM Booking " +
                "WHERE classroom_id = ? " +
                "ORDER BY start_time";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    bookings.add(mapBooking(rs));
                }
            }
        }

        return bookings;
    }


    // =========================
    // FIND BY CUSTOMER
    // =========================

    @Override
    public List<Booking> findByCustomer(int id) throws SQLException {

        List<Booking> bookings = new ArrayList<>();

        String sql = "SELECT * FROM Booking " +
                "WHERE customer_id = ? " +
                "ORDER BY start_time";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    bookings.add(mapBooking(rs));
                }
            }
        }

        return bookings;
    }


    // =========================
    // FIND UPCOMING
    // =========================

    @Override
    public List<Booking> findUpcoming() throws SQLException {

        List<Booking> bookings = new ArrayList<>();

        String sql = "SELECT * FROM Booking " +
                "WHERE start_time >= ? " +
                "ORDER BY start_time";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setTimestamp(1, Timestamp.valueOf(LocalDateTime.now()));

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    bookings.add(mapBooking(rs));
                }
            }
        }

        return bookings;
    }


    // =========================
    // MAP RESULT SET TO BOOKING
    // =========================

    private Booking mapBooking(ResultSet rs) throws SQLException {

        return new Booking(
                rs.getInt("id"),
                rs.getInt("customer_id"),
                rs.getInt("classroom_id"),
                rs.getTimestamp("start_time").toLocalDateTime(),
                rs.getTimestamp("end_time").toLocalDateTime(),
                rs.getString("comments")
        );
    }
}