
package se.lexicon.view;

import se.lexicon.model.Booking;
import se.lexicon.model.Classroom;
import se.lexicon.model.Customer;
import se.lexicon.model.CustomerType;

import se.lexicon.repository.BookingRepository;
import se.lexicon.repository.ClassroomRepository;
import se.lexicon.repository.CustomerRepository;

import java.sql.SQLException;
import java.time.LocalDate;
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
                    manageClassrooms();
                    break;

                case "3":
                    searchAvailableClassrooms();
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

    private void displayMenu() {

        System.out.println("\n================================");
        System.out.println("        BOOKING SYSTEM");
        System.out.println("================================");
        System.out.println("1. Register Customer");
        System.out.println("2. Manage Classrooms");
        System.out.println("3. Search Available Classrooms");
        System.out.println("4. Create Booking");
        System.out.println("5. View Bookings");
        System.out.println("6. Exit");
        System.out.println("================================");
    }

    private void registerCustomer() throws SQLException {

        System.out.println("\n--- Register Customer ---");

        System.out.print("Enter customer name: ");
        String name = scanner.nextLine();

        System.out.println("\nCustomer type:");
        System.out.println("1. Company");
        System.out.println("2. Individual");

        System.out.print("Choose customer type: ");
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
            System.out.println("\nCustomer registered successfully!");
            System.out.println("Customer ID: " + customerId);
        } else {
            System.out.println("Could not register customer.");
        }
    }

    private void manageClassrooms() throws SQLException {

        boolean running = true;

        while (running) {

            System.out.println("\n================================");
            System.out.println("       MANAGE CLASSROOMS");
            System.out.println("================================");
            System.out.println("1. Register Classroom");
            System.out.println("2. View All Classrooms");
            System.out.println("3. Find Classroom by ID");
            System.out.println("4. Update Classroom");
            System.out.println("5. Delete Classroom");
            System.out.println("6. Back to Main Menu");
            System.out.println("================================");

            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    registerClassroom();
                    break;

                case "2":
                    viewAllClassrooms();
                    break;

                case "3":
                    findClassroom();
                    break;

                case "4":
                    updateClassroom();
                    break;

                case "5":
                    deleteClassroom();
                    break;

                case "6":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }


    private void registerClassroom() throws SQLException {

        System.out.println("\n--- Register Classroom ---");

        System.out.print("Enter classroom name: ");
        String name = scanner.nextLine();

        System.out.print("Enter classroom capacity: ");
        int capacity = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter equipment: ");
        String equipment = scanner.nextLine();

        System.out.print("Is the classroom accessible? (yes/no): ");
        boolean accessible = scanner.nextLine().equalsIgnoreCase("yes");

        Classroom classroom = new Classroom(
                0,
                name,
                capacity,
                equipment,
                accessible
        );

        int classroomId = classroomRepo.save(classroom);

        if (classroomId > 0) {
            System.out.println("\nClassroom registered successfully!");
            System.out.println("Classroom ID: " + classroomId);
        } else {
            System.out.println("Could not register classroom.");
        }
    }

    private void viewAllClassrooms() throws SQLException {

        System.out.println("\n--- All Classrooms ---");

        List<Classroom> classrooms = classroomRepo.findAll();

        if (classrooms.isEmpty()) {
            System.out.println("No classrooms found.");
            return;
        }

        for (Classroom classroom : classrooms) {
            printClassroom(classroom);
        }
    }

    private void printClassroom(Classroom classroom) {

        System.out.println("--------------------------------");
        System.out.println("ID: " + classroom.getId());
        System.out.println("Name: " + classroom.getName());
        System.out.println("Capacity: " + classroom.getCapacity());
        System.out.println("Equipment: " + classroom.getEquipment());
        System.out.println("Accessible: " + classroom.isAccessible());
        System.out.println("--------------------------------");
    }

    private void findClassroom() throws SQLException {

        System.out.println("\n--- Find Classroom ---");

        System.out.print("Enter classroom ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        Classroom classroom = classroomRepo.findById(id);

        if (classroom == null) {
            System.out.println("No classroom found with ID: " + id);
        } else {
            printClassroom(classroom);
        }
    }

    private void updateClassroom() throws SQLException {

        System.out.println("\n--- Update Classroom ---");

        System.out.print("Enter classroom ID to update: ");
        int id = Integer.parseInt(scanner.nextLine());

        Classroom existing = classroomRepo.findById(id);

        if (existing == null) {
            System.out.println("No classroom found with ID: " + id);
            return;
        }

        System.out.println("\nCurrent classroom details:");
        printClassroom(existing);

        System.out.print("Enter new classroom name: ");
        String name = scanner.nextLine();

        System.out.print("Enter new capacity: ");
        int capacity = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter new equipment: ");
        String equipment = scanner.nextLine();

        System.out.print("Is the classroom accessible? (yes/no): ");
        boolean accessible = scanner.nextLine().equalsIgnoreCase("yes");

        Classroom updated = new Classroom(
                id,
                name,
                capacity,
                equipment,
                accessible
        );

        boolean success = classroomRepo.update(updated);

        if (success) {
            System.out.println("Classroom updated successfully!");
        } else {
            System.out.println("Could not update classroom.");
        }
    }

    private void deleteClassroom() throws SQLException {

        System.out.println("\n--- Delete Classroom ---");

        System.out.print("Enter classroom ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());

        Classroom classroom = classroomRepo.findById(id);

        if (classroom == null) {
            System.out.println("No classroom found with ID: " + id);
            return;
        }

        System.out.println("\nClassroom to delete:");
        printClassroom(classroom);

        System.out.print("Are you sure you want to delete this classroom? (yes/no): ");
        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("yes")) {

            boolean success = classroomRepo.delete(id);

            if (success) {
                System.out.println("Classroom deleted successfully!");
            } else {
                System.out.println("Could not delete classroom.");
                System.out.println("It may have existing bookings.");
            }

        } else {
            System.out.println("Deletion cancelled.");
        }
    }



    private void searchAvailableClassrooms() throws SQLException {

        System.out.println("\n--- Search Available Classrooms ---");

        String date = readDate();

        LocalDateTime startTime =
                readDateTime(date, "Enter start time (HH:mm): ");

        LocalDateTime endTime =
                readDateTime(date, "Enter end time (HH:mm): ");

        if (!startTime.isBefore(endTime)) {
            System.out.println("End time must be after start time.");
            return;
        }

        System.out.print("Enter minimum capacity: ");
        int minCapacity = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter required equipment (leave empty for any): ");
        String requiredEquipment = scanner.nextLine();

        System.out.print("Must the classroom be accessible? (yes/no): ");
        boolean accessibilityRequired =
                scanner.nextLine().equalsIgnoreCase("yes");

        List<Classroom> classrooms = classroomRepo.findAll();

        List<Classroom> availableClassrooms = classrooms.stream()

                .filter(classroom ->
                        classroom.getCapacity() >= minCapacity)

                .filter(classroom ->
                        requiredEquipment.isBlank()
                                || (classroom.getEquipment() != null
                                && classroom.getEquipment().toLowerCase()
                                .contains(requiredEquipment.toLowerCase())))

                .filter(classroom ->
                        !accessibilityRequired || classroom.isAccessible())

                .filter(classroom -> {
                    try {
                        List<Booking> bookings =
                                bookingRepo.findByRoom(classroom.getId());

                        return bookings.stream().noneMatch(booking ->
                                booking.getStartTime().isBefore(endTime)
                                        && booking.getEndTime().isAfter(startTime));

                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                })
                .toList();

        if (availableClassrooms.isEmpty()) {
            System.out.println("No available classrooms match your requirements.");
        } else {
            System.out.println("\nAvailable classrooms:");

            availableClassrooms.forEach(this::printClassroom);
        }
    }


    private void createBooking() throws SQLException {

        System.out.println("\n--- Create Booking ---");

        System.out.print("Enter customer ID: ");
        int customerId = Integer.parseInt(scanner.nextLine());

        Customer customer = customerRepo.findById(customerId);

        if (customer == null) {
            System.out.println("No customer found with ID: " + customerId);
            return;
        }

        System.out.print("Enter classroom ID: ");
        int classroomId = Integer.parseInt(scanner.nextLine());

        Classroom classroom = classroomRepo.findById(classroomId);

        if (classroom == null) {
            System.out.println("No classroom found with ID: " + classroomId);
            return;
        }

        String date = readDate();

        LocalDateTime startTime =
                readDateTime(date, "Enter start time (HH:mm): ");

        if (startTime.isBefore(LocalDateTime.now())) {
            System.out.println("You cannot book a time that has already passed.");
            return;
        }

        LocalDateTime endTime =
                readDateTime(date, "Enter end time (HH:mm): ");



        if (!startTime.isBefore(endTime)) {
            System.out.println("End time must be after start time.");
            return;
        }

        List<Booking> existingBookings =
                bookingRepo.findByRoom(classroomId);

        for (Booking booking : existingBookings) {

            boolean overlaps =
                    booking.getStartTime().isBefore(endTime)
                            && booking.getEndTime().isAfter(startTime);

            if (overlaps) {
                System.out.println("\nThe classroom is already booked during this time.");
                System.out.println("Existing booking:");
                System.out.println("Start: " + booking.getStartTime());
                System.out.println("End: " + booking.getEndTime());
                return;
            }
        }

        System.out.print("Enter comments (optional): ");
        String comments = scanner.nextLine();

        Booking booking = new Booking(
                0,
                customerId,
                classroomId,
                startTime,
                endTime,
                comments
        );

        int bookingId = bookingRepo.saveBooking(booking);

        if (bookingId > 0) {
            System.out.println("\nBooking created successfully!");
            System.out.println("Booking ID: " + bookingId);
            System.out.println("Customer: " + customer.getName());
            System.out.println("Classroom: " + classroom.getName());
            System.out.println("Start: " + startTime);
            System.out.println("End: " + endTime);
        } else {
            System.out.println("Could not create booking.");
        }
    }
    private void viewBookings() throws SQLException {

        boolean running = true;

        while (running) {

            System.out.println("\n================================");
            System.out.println("         VIEW BOOKINGS");
            System.out.println("================================");
            System.out.println("1. View bookings for a classroom");
            System.out.println("2. View bookings for a customer");
            System.out.println("3. View all upcoming bookings");
            System.out.println("4. Back to Main Menu");
            System.out.println("================================");

            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    viewRoomBookings();
                    break;

                case "2":
                    viewCustomerBookings();
                    break;

                case "3":
                    viewUpcomingBookings();
                    break;

                case "4":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
    private void viewRoomBookings() throws SQLException {

        System.out.println("\n--- Bookings for Classroom ---");

        System.out.print("Enter classroom ID: ");
        int classroomId = Integer.parseInt(scanner.nextLine());

        Classroom classroom = classroomRepo.findById(classroomId);

        if (classroom == null) {
            System.out.println("No classroom found with ID: " + classroomId);
            return;
        }

        List<Booking> bookings = bookingRepo.findByRoom(classroomId);

        if (bookings.isEmpty()) {
            System.out.println("No bookings found for this classroom.");
            return;
        }

        System.out.println("\nClassroom: " + classroom.getName());

        for (Booking booking : bookings) {
            printBooking(booking);
        }
    }
    private void printBooking(Booking booking) {

        System.out.println("--------------------------------");
        System.out.println("Booking ID: " + booking.getId());
        System.out.println("Customer ID: " + booking.getCustomerId());
        System.out.println("Classroom ID: " + booking.getClassroomId());
        System.out.println("Start: " +
                booking.getStartTime().format(
                        java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));

        System.out.println("End: " +
                booking.getEndTime().format(
                        java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
        System.out.println("Comments: " + booking.getComments());
        System.out.println("--------------------------------");
    }
    private void viewCustomerBookings() throws SQLException {

        System.out.println("\n--- Bookings for Customer ---");

        System.out.print("Enter customer ID: ");
        int customerId = Integer.parseInt(scanner.nextLine());

        Customer customer = customerRepo.findById(customerId);

        if (customer == null) {
            System.out.println("No customer found with ID: " + customerId);
            return;
        }

        List<Booking> bookings = bookingRepo.findByCustomer(customerId);

        if (bookings.isEmpty()) {
            System.out.println("No bookings found for this customer.");
            return;
        }

        System.out.println("\nCustomer: " + customer.getName());

        for (Booking booking : bookings) {
            printBooking(booking);
        }
    }
    private void viewUpcomingBookings() throws SQLException {

        System.out.println("\n--- Upcoming Bookings ---");

        List<Booking> bookings = bookingRepo.findUpcoming();

        if (bookings.isEmpty()) {
            System.out.println("No upcoming bookings found.");
            return;
        }

        for (Booking booking : bookings) {
            printBooking(booking);
        }
    }
    private String readDate() {
        while (true) {
            try {
                System.out.print("Enter booking date (yyyy-MM-dd): ");
                String date = scanner.nextLine();

                if (date.isBlank()) {
                    System.out.println("Date cannot be empty. Try again.");
                    continue;
                }

                LocalDate bookingDate = LocalDate.parse(date);

                if (bookingDate.isBefore(LocalDate.now())) {
                    System.out.println("You cannot book a date in the past. Try again.");
                    continue;
                }

                return date;

            } catch (java.time.format.DateTimeParseException e) {
                System.out.println("Invalid date. Please use yyyy-MM-dd.");
            }
        }
    }
    private LocalDateTime readDateTime(String date, String prompt) {

        while (true) {
            try {
                System.out.print(prompt);
                String time = scanner.nextLine();

                if (time.isBlank()) {
                    System.out.println("Time cannot be empty. Try again.");
                    continue;
                }

                return LocalDateTime.parse(date + "T" + time);

            } catch (java.time.format.DateTimeParseException e) {
                System.out.println("Invalid time format. Please use HH:mm, for example 09:30.");
            }
        }
    }
}
