package se.lexicon;

import se.lexicon.db.DatabaseManager;
import se.lexicon.model.Customer;
import se.lexicon.model.CustomerType;
import se.lexicon.repository.CustomerRepository;
import se.lexicon.repository.CustomerRepositoryImpl;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class Main {

    static void main() {


        try {
            Connection connection = DatabaseManager.getMysqlDataSource().getConnection();

            CustomerRepository customerRepo = new CustomerRepositoryImpl(connection);

            // =========================
            // CREATE
            // =========================

            Customer newCustomer = new Customer(
                    0,
                    "Mehrdad Javan",
                    CustomerType.INDIVIDUAL,
                    "mehrdad.javan@lexicon.se"
            );

            //int customerId = customerRepo.save(newCustomer);

            //System.out.println("Customer created with ID: " + customerId);

            Customer retrievedCustomer =
                    customerRepo.findById(4);



           // System.out.println("\nRetrieved Customer:");
            //System.out.println(retrievedCustomer);

            //CustomerRepositoryImpl repository =
              //      new CustomerRepositoryImpl(connection);

            //List<Customer> customers = repository.findAll();

            //for (Customer customer : customers) {
             //   System.out.println(customer);
            //}

            //Customer customerToUpdate = new Customer(
              //      4,
                //    "Mehrdad Updated",
                  //  CustomerType.INDIVIDUAL,
                    //"updated@lexicon.se"
            //);

            //boolean updated = customerRepo.update(customerToUpdate);

            //System.out.println("\nCustomer updated: " + updated);

            //System.out.println("Updated customer:");
            //System.out.println(customerRepo.findById(4));

            // =========================
            // DELETE
            // =========================

            boolean deleted = customerRepo.delete(4);

            System.out.println("\nCustomer deleted: " + deleted);

            System.out.println("Checking if customer still exists:");

            Customer deletedCustomer = customerRepo.findById(4);

            System.out.println(deletedCustomer);

        } catch (SQLException e) {

            System.err.println("Database error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}