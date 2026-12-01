package se.lexicon.repository;

import se.lexicon.model.Customer;
import se.lexicon.db.DatabaseManager;
import se.lexicon.model.CustomerType;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerRepositoryImpl implements CustomerRepository {
    private final Connection connection;


    public CustomerRepositoryImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public int save(Customer customer) {
        String sql = "INSERT INTO Customer (name, type, contact_info) VALUES (?, ?, ?)";
        try (
                PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, customer.getName());
            stmt.setString(2, customer.getType().name());
            stmt.setString(3, customer.getContactInfo());
            int affectedRow = stmt.executeUpdate();
            if (affectedRow >= 1) {
                ResultSet rs = stmt.getGeneratedKeys();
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
    public Customer findById(int customerId) {
        String sql = "SELECT * FROM Customer WHERE id = ?";
        try (
                PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, customerId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Customer(
                        rs.getInt("id"),
                        rs.getString("name"),
                        CustomerType.valueOf(rs.getString("type")),
                        rs.getString("contact_info")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }


    // todo: modify the rest of the methods based on what we have done...
    @Override
    public List<Customer> findAll() {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM Customer";
        try (
                Statement stmt = connection.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                customers.add(new Customer(
                        rs.getInt("id"),
                        rs.getString("name"),
                        CustomerType.valueOf(rs.getString("type")),
                        rs.getString("contact_info")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return customers;
    }

    @Override
    public boolean update(Customer customer) {
        String sql = "UPDATE Customer SET name = ?, type = ?, contact_info = ? WHERE id = ?";
        try (
                PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, customer.getName());
            stmt.setString(2, customer.getType().name());
            stmt.setString(3, customer.getContactInfo());
            stmt.setInt(4, customer.getId());

            int rowsAffected = stmt.executeUpdate();

            return rowsAffected > 0;


        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM Customer WHERE id = ?";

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