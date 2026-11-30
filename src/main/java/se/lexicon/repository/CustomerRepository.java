
package se.lexicon.repository;

import se.lexicon.model.Customer;

import java.sql.SQLException;
import java.util.List;

public interface CustomerRepository {

    // CREATE
    int save(Customer customer) throws SQLException;

    // READ
    Customer findById(int id) throws SQLException;

    List<Customer> findAll() throws SQLException;

    // UPDATE
    boolean update(Customer customer) throws SQLException;

    // DELETE
    boolean delete(int id) throws SQLException;
}
