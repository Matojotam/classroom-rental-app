package se.lexicon;

import se.lexicon.model.Customer;
import se.lexicon.model.CustomerType;
import se.lexicon.repository.CustomerRepository;
import se.lexicon.repository.CustomerRepositoryImpl;

import java.sql.SQLException;
import java.util.List;

public class Main {

    static void main() {

        CustomerRepository customerRepo = new CustomerRepositoryImpl();

        try {

            // =========================
            // CREATE
            // =========================

            Customer newCustomer = new Customer(
                    0,
                    "John Doe",
                    CustomerType.INDIVIDUAL,
                    "john@example.com"
            );

            int customerId = customerRepo.save(newCustomer);

            System.out.println("Customer created with ID: " + customerId);


            // =========================
            // READ
            // =========================

            Customer retrievedCustomer =
                    customerRepo.findById(customerId);

            System.out.println("\nRetrieved Customer:");
            System.out.println(retrievedCustomer);


            // =========================
            // READ ALL
            // =========================

            List<Customer> allCustomers =
                    customerRepo.findAll();

            System.out.println("\nAll Customers:");

            for (Customer customer : allCustomers) {
                System.out.println(customer);
            }


            // =========================
            // UPDATE
            // =========================

            Customer updatedCustomer = new Customer(
                    retrievedCustomer.getId(),
                    retrievedCustomer.getName(),
                    retrievedCustomer.getType(),
                    "john_new@example.com"
            );

            boolean updated =
                    customerRepo.update(updatedCustomer);

            System.out.println("\nCustomer updated: " + updated);


            // =========================
            // READ AFTER UPDATE
            // =========================

            Customer customerAfterUpdate =
                    customerRepo.findById(customerId);

            System.out.println("\nCustomer after update:");
            System.out.println(customerAfterUpdate);


            // =========================
            // DELETE
            // =========================

            boolean deleted =
                    customerRepo.delete(customerId);

            System.out.println("\nCustomer deleted: " + deleted);

        } catch (SQLException e) {

            System.err.println("Database error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}