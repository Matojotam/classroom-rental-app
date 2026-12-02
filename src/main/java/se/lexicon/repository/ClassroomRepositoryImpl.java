 package se.lexicon.repository;

import se.lexicon.model.Classroom;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClassroomRepositoryImpl implements ClassroomRepository {

    private final Connection connection;

    public ClassroomRepositoryImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public int save(Classroom classroom) {
        String sql = "INSERT INTO Classroom " +
                "(name, capacity, equipment, isAccessible) " +
                "VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt =
                     connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, classroom.getName());
            stmt.setInt(2, classroom.getCapacity());
            stmt.setString(3, classroom.getEquipment());
            stmt.setBoolean(4, classroom.isAccessible());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    @Override
    public Classroom findById(int id) {
        String sql = "SELECT * FROM Classroom WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    return new Classroom(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getInt("capacity"),
                            rs.getString("equipment"),
                            rs.getBoolean("isAccessible")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<Classroom> findAll() {
        List<Classroom> classrooms = new ArrayList<>();

        String sql = "SELECT * FROM Classroom";

        try (
                Statement stmt = connection.createStatement();
                ResultSet rs = stmt.executeQuery(sql)
        ) {

            while (rs.next()) {
                classrooms.add(new Classroom(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("capacity"),
                        rs.getString("equipment"),
                        rs.getBoolean("isAccessible")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return classrooms;
    }

    @Override
    public boolean update(Classroom classroom) {
        String sql = "UPDATE Classroom " +
                "SET name = ?, capacity = ?, equipment = ?, isAccessible = ? " +
                "WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, classroom.getName());
            stmt.setInt(2, classroom.getCapacity());
            stmt.setString(3, classroom.getEquipment());
            stmt.setBoolean(4, classroom.isAccessible());
            stmt.setInt(5, classroom.getId());

            int rowsAffected = stmt.executeUpdate();

            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM Classroom WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int rowsAffected = stmt.executeUpdate();

            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}