package se.lexicon;

import se.lexicon.db.DatabaseManager;
import se.lexicon.model.Classroom;
import se.lexicon.model.Customer;
import se.lexicon.model.CustomerType;
import se.lexicon.repository.ClassroomRepository;
import se.lexicon.repository.ClassroomRepositoryImpl;
import se.lexicon.repository.CustomerRepository;
import se.lexicon.repository.CustomerRepositoryImpl;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        try {
            Connection connection =
                    DatabaseManager.getMysqlDataSource().getConnection();


            // =====================================================
            // CUSTOMER TESTING
            // Uncomment this section when you want to test Customer
            // =====================================================

            /*
            CustomerRepository customerRepo =
                    new CustomerRepositoryImpl(connection);

            // =========================
            // CREATE
            // =========================

            Customer newCustomer = new Customer(
                    0,
                    "Mehrdad Javan",
                    CustomerType.INDIVIDUAL,
                    "mehrdad.javan@lexicon.se"
            );

            int customerId = customerRepo.save(newCustomer);

            System.out.println("\nCustomer created with ID: " + customerId);


            // =========================
            // FIND BY ID
            // =========================

            Customer retrievedCustomer =
                    customerRepo.findById(customerId);

            System.out.println("\nRetrieved Customer:");
            System.out.println(retrievedCustomer);


            // =========================
            // FIND ALL
            // =========================

            List<Customer> customers =
                    customerRepo.findAll();

            System.out.println("\nAll Customers:");

            for (Customer customer : customers) {
                System.out.println(customer);
            }


            // =========================
            // UPDATE
            // =========================

            Customer customerToUpdate = new Customer(
                    customerId,
                    "Mehrdad Updated",
                    CustomerType.INDIVIDUAL,
                    "updated@lexicon.se"
            );

            boolean updated =
                    customerRepo.update(customerToUpdate);

            System.out.println("\nCustomer updated: " + updated);

            System.out.println("Updated customer:");
            System.out.println(customerRepo.findById(customerId));


            // =========================
            // DELETE
            // =========================

            boolean deleted =
                    customerRepo.delete(customerId);

            System.out.println("\nCustomer deleted: " + deleted);

            System.out.println("Checking if customer still exists:");

            Customer deletedCustomer =
                    customerRepo.findById(customerId);

            System.out.println(deletedCustomer);
            */


            // =====================================================
            // CLASSROOM TESTING
            // Uncomment this section when you want to test Classroom
            // =====================================================


            ClassroomRepository classroomRepo =
                    new ClassroomRepositoryImpl(connection);

            // =========================
            // CREATE
            // =========================

            Classroom newClassroom = new Classroom(
                    0,
                    "Room D404",
                    25,
                    "Projector, Whiteboard, WiFi",
                    true
            );

            int classroomId =
                    classroomRepo.save(newClassroom);

            System.out.println("\nClassroom created with ID: " + classroomId);


            // =========================
            // FIND BY ID
            // =========================

            Classroom retrievedClassroom =
                    classroomRepo.findById(classroomId);

            System.out.println("\nRetrieved Classroom:");
            if (retrievedClassroom != null) {
                System.out.println("Name: " + retrievedClassroom.getName());
                System.out.println("Capacity: " + retrievedClassroom.getCapacity());
                System.out.println("Equipment: " + retrievedClassroom.getEquipment());
                System.out.println("Is Accessible: " + retrievedClassroom.isAccessible());
            } else {
                System.out.println("No classroom found with ID: " + classroomId);
            }


            // =========================
            // FIND ALL
            // =========================

            List<Classroom> classrooms = classroomRepo.findAll();

            System.out.println("\nAll Classrooms:");

            for (Classroom classroom : classrooms) {
                System.out.println("-------------------------");
                System.out.println("ID: " + classroom.getId());
                System.out.println("Name: " + classroom.getName());
                System.out.println("Capacity: " + classroom.getCapacity());
                System.out.println("Equipment: " + classroom.getEquipment());
                System.out.println("Is Accessible: " + classroom.isAccessible());
            }

            System.out.println("-------------------------");


            // =========================
            // UPDATE
            // =========================

            Classroom classroomToUpdate = new Classroom(
                    classroomId,
                    "Room D404 Updated",
                    30,
                    "Projector, Whiteboard, WiFi, Computers",
                    true
            );

            boolean updated =
                    classroomRepo.update(classroomToUpdate);

            System.out.println("\nClassroom updated: " + updated);

            System.out.println("Updated classroom:");
            System.out.println(classroomRepo.findById(classroomId));


            // =========================
            // DELETE
            // =========================

            boolean deleted =
                    classroomRepo.delete(classroomId);

            System.out.println("\nClassroom deleted: " + deleted);

            System.out.println("Checking if classroom still exists:");

            Classroom deletedClassroom =
                    classroomRepo.findById(classroomId);

            System.out.println(deletedClassroom);



        } catch (SQLException e) {

            System.err.println("Database error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}