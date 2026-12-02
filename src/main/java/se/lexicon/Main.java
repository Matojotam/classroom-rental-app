package se.lexicon;

import se.lexicon.db.DatabaseManager;
import se.lexicon.repository.*;
import se.lexicon.view.ConsoleUI;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {

    static void main() {

        try (Connection connection =
                     DatabaseManager.getMysqlDataSource().getConnection()) {

            CustomerRepository customerRepo =
                    new CustomerRepositoryImpl(connection);

            ClassroomRepository classroomRepo =
                    new ClassroomRepositoryImpl(connection);

            BookingRepository bookingRepo =
                    new BookingRepositoryImpl(connection);

            ConsoleUI consoleUI = new ConsoleUI(
                    customerRepo,
                    classroomRepo,
                    bookingRepo
            );

            consoleUI.start();

        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}