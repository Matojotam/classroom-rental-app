package se.lexicon.view;

import se.lexicon.model.Booking;
import se.lexicon.model.Classroom;
import se.lexicon.model.Customer;
import se.lexicon.model.CustomerType;
import se.lexicon.repository.BookingRepository;
import se.lexicon.repository.ClassroomRepository;
import se.lexicon.repository.CustomerRepository;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {

    private final CustomerRepository customerRepo;
    private final ClassroomRepository classroomRepo;
    private final BookingRepository bookingRepo;

    private final Scanner scanner = new Scanner(System.in);

    public ConsoleUI(
            CustomerRepository customerRepo,
            ClassroomRepository classroomRepo,
            BookingRepository bookingRepo) {

        this.customerRepo = customerRepo;
        this.classroomRepo = classroomRepo;
        this.bookingRepo = bookingRepo;
    }

    // =========================
    // MAIN MENU
    // =========================

    public void start() throws SQLException {

        boolean running = true;

        while (running) {

            displayMenu();

            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    registerCustomer();
                    break;

                case "2":
                    manageClassroom();
                    break;

                case "3":
                    searchRooms();
                    break;

                case "4":
                    createBooking();
                    break;

                case "5":
                    viewBookings();
                    break;

                case "6":
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    public void displayMenu() {

        System.out.println("\n==========================");
        System.out.println("      BOOKING SYSTEM");
        System.out.println("==========================");
        System.out.println("1. Register Customer");
        System.out.println("2. Manage Classroom");
        System.out.println("3. Search Rooms");
        System.out.println("4. Create Booking");
        System.out.println("5. View Bookings");
        System.out.println("6. Exit");
        System.out.println("==========================");
    }


    // =========================
    // REGISTER CUSTOMER
    // =========================

    public void registerCustomer() throws SQLException {

        System.out.println("\n--- Register Customer ---");

        System.out.print("Enter customer name: ");
        String name = scanner.nextLine();

        System.out.println("Customer type:");
        System.out.println("1. COMPANY");
        System.out.println("2. INDIVIDUAL");

        System.out.print("Choose type: ");
        String typeChoice = scanner.nextLine();

        CustomerType type;

        if (typeChoice.equals("1")) {
            type = CustomerType.COMPANY;
        } else if (typeChoice.equals("2")) {
            type = CustomerType.INDIVIDUAL;
        } else {
            System.out.println("Invalid customer type.");
            return;
        }

        System.out.print("Enter contact information: ");
        String contactInfo = scanner.nextLine();

        Customer customer = new Customer(
                0,
                name,
                type,
                contactInfo
        );

        int customerId = customerRepo.save(customer);

        if (customerId > 0) {
            System.out.println("Customer registered successfully!");
            System.out.println("Customer ID: " + customerId);
        } else {
            System.out.println("Could not register customer.");
        }
    }


    // =========================
    // MANAGE CLASSROOM
    // =========================

    public void manageClassroom() throws SQLException {

        System.out.println("\n--- Register Classroom ---");

        System.out.print("Enter classroom name: ");
        String name = scanner.nextLine();

        System.out.print("Enter capacity: ");
        int capacity = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter equipment: ");
        String equipment = scanner.nextLine();

        System.out.print("Is the classroom accessible? (yes/no): ");
        boolean accessible =
                scanner.nextLine().equalsIgnoreCase("yes");

        Classroom classroom = new Classroom(
                0,
                name,
                capacity,
                equipment,
                accessible
        );

        int classroomId = classroomRepo.save(classroom);

        if (classroomId > 0) {
            System.out.println("Classroom registered successfully!");
            System.out.println("Classroom ID: " + classroomId);
        } else {
            System.out.println("Could not register classroom.");
        }
    }


    // =========================
    // SEARCH ROOMS
    // =========================

    public void searchRooms() throws SQLException {

        System.out.println("\n--- Available Classrooms ---");

        List<Classroom> classrooms = classroomRepo.findAll();

        if (classrooms.isEmpty()) {
            System.out.println("No classrooms found.");
            return;
        }

        for (Classroom classroom : classrooms) {

            System.out.println("-------------------------");
            System.out.println("ID: " + classroom.getId());
            System.out.println("Name: " + classroom.getName());
            System.out.println("Capacity: " + classroom.getCapacity());
            System.out.println("Equipment: " + classroom.getEquipment());
            System.out.println("Is Accessible: " + classroom.isAccessible());
        }

        System.out.println("-------------------------");
    }


    // =========================
    // CREATE BOOKING
    // =========================

    public void createBooking() throws SQLException {

        System.out.println("\n--- Create Booking ---");

        System.out.print("Enter customer ID: ");
        int customerId = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter classroom ID: ");
        int classroomId = Integer.parseInt(scanner.nextLine());

        System.out.println("Enter start time (yyyy-MM-ddTHH:mm): ");
        LocalDateTime startTime =
                LocalDateTime.parse(scanner.nextLine());

        System.out.println("Enter end time (yyyy-MM-ddTHH:mm): ");
        LocalDateTime endTime =
                LocalDateTime.parse(scanner.nextLine());

        System.out.print("Enter comments: ");
        String comments = scanner.nextLine();

        Booking booking = new Booking(
                0,
                customerId,
                classroomId,
                startTime,
                endTime,
                comments
        );

        if (!booking.validate()) {
            System.out.println("Invalid booking details.");
            return;
        }

        int bookingId = bookingRepo.saveBooking(booking);

        if (bookingId > 0) {
            System.out.println("Booking created successfully!");
            System.out.println("Booking ID: " + bookingId);
        } else {
            System.out.println("Could not create booking.");
        }
    }


    // =========================
    // VIEW BOOKINGS
    // =========================

    public void viewBookings() throws SQLException {

        System.out.println("\n--- View Bookings ---");
        System.out.println("1. Upcoming bookings");
        System.out.println("2. Bookings by classroom");
        System.out.println("3. Bookings by customer");

        System.out.print("Choose an option: ");
        String choice = scanner.nextLine();

        List<Booking> bookings;

        switch (choice) {

            case "1":
                bookings = bookingRepo.findUpcoming();
                break;

            case "2":
                System.out.print("Enter classroom ID: ");
                int classroomId = Integer.parseInt(scanner.nextLine());

                bookings = bookingRepo.findByRoom(classroomId);
                break;

            case "3":
                System.out.print("Enter customer ID: ");
                int customerId = Integer.parseInt(scanner.nextLine());

                bookings = bookingRepo.findByCustomer(customerId);
                break;

            default:
                System.out.println("Invalid option.");
                return;
        }

        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Booking booking : bookings) {

            System.out.println("-------------------------");
            System.out.println("Booking ID: " + booking.getId());
            System.out.println("Customer ID: " + booking.getCustomerId());
            System.out.println("Classroom ID: " + booking.getClassroomId());
            System.out.println("Start time: " + booking.getStartTime());
            System.out.println("End time: " + booking.getEndTime());
            System.out.println("Comments: " + booking.getComments());
        }

        System.out.println("-------------------------");
    }
}