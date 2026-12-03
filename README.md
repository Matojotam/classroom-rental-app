# Classroom Booking System

A Java console application for managing customers, classrooms, and classroom bookings using MySQL and JDBC.

## Features

The system allows users to:

- Register customers as companies or individuals.
- Create, view, update, and delete classrooms.
- Search for available classrooms based on:
  - Date and time
  - Minimum capacity
  - Required equipment
  - Accessibility
- Create bookings for customers.
- Add optional comments to bookings.
- Prevent double-booking of classrooms.
- View bookings for a specific classroom.
- View bookings for a specific customer.
- View upcoming bookings.
- Store and retrieve data using MySQL and JDBC.
- Interact with the system through a console menu.

## Technologies

- Java
- MySQL
- JDBC
- Maven
- Git

## Project Structure

```text
src/
└── main/
    └── java/
        └── se/
            └── lexicon/
                ├── Main.java
                │
                ├── db/
                │   └── DatabaseManager.java
                │
                ├── model/
                │   ├── Customer.java
                │   ├── CustomerType.java
                │   ├── Classroom.java
                │   └── Booking.java
                │
                ├── repository/
                │   ├── CustomerRepository.java
                │   ├── CustomerRepositoryImpl.java
                │   ├── ClassroomRepository.java
                │   ├── ClassroomRepositoryImpl.java
                │   ├── BookingRepository.java
                │   └── BookingRepositoryImpl.java
                │
                └── view/
                    └── ConsoleUI.java
```

## Requirements

Before running the application, make sure you have:

- Java JDK 17 or newer
- MySQL Server
- MySQL Workbench or another MySQL client
- Maven
- Git

## Database Setup

### 1. Create the database

Open MySQL Workbench or another MySQL client and create the database:

```sql
CREATE DATABASE booking_system;
USE booking_system;
```

### 2. Create the tables

Run the SQL script provided with the project to create the following tables:

- `Customer`
- `Classroom`
- `Booking`

The `Booking` table has foreign keys connecting bookings to customers and classrooms.

### 3. Add the initial data

Run the provided seed data to add the initial customers, classrooms, and bookings.

The database should contain the following relationships:

```text
Customer 1 ──────── * Booking * ──────── 1 Classroom
```

A customer can have multiple bookings, while each booking belongs to one customer and one classroom.

## Database Configuration

Update the database connection settings in `DatabaseManager.java` to match your local MySQL installation.

For example:

```java
String url = "jdbc:mysql://localhost:3306/booking_system";
String username = "your_username";
String password = "your_password";
```

Do not commit real database passwords or other sensitive credentials to Git.

## Running the Application

### Using an IDE

Open the project in IntelliJ IDEA or another Java IDE.

Make sure:

1. MySQL is running.
2. The `booking_system` database has been created.
3. The database connection settings are correct.
4. Maven dependencies have been loaded.

Run:

```text
Main.java
```

The application will start with the console menu.

### Using Maven

From the project root, run:

```bash
mvn clean compile
```

Then run the application using your IDE or the configured Maven execution command.

## Console Menu

The application provides options for managing the booking system, including:

```text
1. Register Customer
2. Manage Classrooms
3. Search Available Classrooms
4. Create Booking
5. View Bookings
6. Exit
```

## Booking Validation

Before a booking is created, the system validates that:

- The customer exists.
- The classroom exists.
- The booking date is not in the past.
- The start time is before the end time.
- The classroom is not already booked during the requested time.

Two bookings are considered conflicting when their time periods overlap.

## UML Class Diagram

The following class diagram represents the main classes and their relationships:

```mermaid
classDiagram

    class Customer {
        -int id
        -String name
        -CustomerType type
        -String contactInfo
        +Customer(int id, String name, CustomerType type, String contactInfo)
        +getId() int
        +getName() String
        +getType() CustomerType
        +getContactInfo() String
    }

    class CustomerType {
        <<enumeration>>
        COMPANY
        INDIVIDUAL
    }

    class Classroom {
        -int id
        -String name
        -int capacity
        -String equipment
        -boolean isAccessible
        +Classroom(int id, String name, int capacity, String equipment, boolean isAccessible)
        +getId() int
        +getName() String
        +getCapacity() int
        +getEquipment() String
        +isAccessible() boolean
    }

    class Booking {
        -int id
        -int customerId
        -int classroomId
        -LocalDateTime startTime
        -LocalDateTime endTime
        -String comments
        +Booking(int id, int customerId, int classroomId, LocalDateTime startTime, LocalDateTime endTime, String comments)
        +getId() int
        +getCustomerId() int
        +getClassroomId() int
        +getStartTime() LocalDateTime
        +getEndTime() LocalDateTime
        +getComments() String
        +validate() boolean
    }

    class CustomerRepository {
        <<interface>>
        +save(Customer customer) int
        +findById(int id) Customer
        +findAll() List~Customer~
        +update(Customer customer) boolean
        +delete(int id) boolean
    }

    class CustomerRepositoryImpl {
        -Connection connection
        +save(Customer customer) int
        +findById(int id) Customer
        +findAll() List~Customer~
        +update(Customer customer) boolean
        +delete(int id) boolean
    }

    class ClassroomRepository {
        <<interface>>
        +save(Classroom classroom) int
        +findById(int id) Classroom
        +findAll() List~Classroom~
        +update(Classroom classroom) boolean
        +delete(int id) boolean
    }

    class ClassroomRepositoryImpl {
        -Connection connection
        +save(Classroom classroom) int
        +findById(int id) Classroom
        +findAll() List~Classroom~
        +update(Classroom classroom) boolean
        +delete(int id) boolean
    }

    class BookingRepository {
        <<interface>>
        +saveBooking(Booking booking) int
        +findByRoom(int id) List~Booking~
        +findByCustomer(int id) List~Booking~
        +findUpcoming() List~Booking~
    }

    class BookingRepositoryImpl {
        -Connection connection
        +saveBooking(Booking booking) int
        +findByRoom(int id) List~Booking~
        +findByCustomer(int id) List~Booking~
        +findUpcoming() List~Booking~
        -mapBooking(ResultSet rs) Booking
    }

    class DatabaseManager {
        +getMysqlDataSource() MysqlDataSource
    }

    class ConsoleUI {
        -CustomerRepository customerRepo
        -ClassroomRepository classroomRepo
        -BookingRepository bookingRepo
        -Scanner scanner
        +ConsoleUI(CustomerRepository, ClassroomRepository, BookingRepository)
        +start()
        -displayMenu()
        -registerCustomer()
        -manageClassrooms()
        -registerClassroom()
        -viewAllClassrooms()
        -findClassroom()
        -updateClassroom()
        -deleteClassroom()
        -searchAvailableClassrooms()
        -createBooking()
        -viewBookings()
        -viewRoomBookings()
        -viewCustomerBookings()
        -viewUpcomingBookings()
        -printClassroom(Classroom)
        -printBooking(Booking)
        -readDate() String
        -readDateTime(String date, String prompt) LocalDateTime
    }

    class Main {
        +main(String[] args)
    }

    Customer --> CustomerType

    CustomerRepository <|.. CustomerRepositoryImpl
    ClassroomRepository <|.. ClassroomRepositoryImpl
    BookingRepository <|.. BookingRepositoryImpl

    ConsoleUI --> CustomerRepository : uses
    ConsoleUI --> ClassroomRepository : uses
    ConsoleUI --> BookingRepository : uses

    CustomerRepositoryImpl --> Customer : persists
    ClassroomRepositoryImpl --> Classroom : persists
    BookingRepositoryImpl --> Booking : persists

    Main --> DatabaseManager : obtains connection
    Main --> ConsoleUI : creates
    Main --> CustomerRepositoryImpl : creates
    Main --> ClassroomRepositoryImpl : creates
    Main --> BookingRepositoryImpl : creates

    Customer "1" --> "0..*" Booking : makes
    Classroom "1" --> "0..*" Booking : reserved by

```

## Architecture

The project uses a repository-based structure.

### Model

The model classes represent the application's data:

- `Customer`
- `Classroom`
- `Booking`
- `CustomerType`

### Repository

Repository interfaces define the operations available for database access.

The implementation classes use JDBC and SQL to communicate with MySQL.

For example:

```text
CustomerRepository
        |
        v
CustomerRepositoryImpl
        |
        v
      MySQL
```

This separates database operations from the rest of the application.

### Console UI

`ConsoleUI` handles interaction with the user through the console.

It receives input, calls the appropriate repository methods, validates booking information, and displays results.

## Object-Oriented Design

The project demonstrates several object-oriented principles:

- **Encapsulation:** Model fields are private and accessed through methods.
- **Abstraction:** Repository interfaces define database operations without exposing their implementation.
- **Polymorphism:** `ConsoleUI` works with repository interfaces while the implementation is provided by classes such as `CustomerRepositoryImpl`.
- **Composition/relationships:** Bookings are associated with customers and classrooms through their IDs.

## Collections and Streams

The application uses Java collections such as `List` to handle groups of customers, classrooms, and bookings.

Streams and lambda expressions are used when searching and filtering available classrooms, including:

- Filtering classrooms by capacity.
- Filtering by equipment.
- Filtering by accessibility.
- Checking booking conflicts using stream operations.

## Version Control

The project is managed using Git.

Development is organized into small commits with descriptive commit messages.

Feature development is performed on separate branches and merged back into the main branch when completed.

Example:

```bash
git checkout -b feature/classroom-search

git add .
git commit -m "Add classroom availability search"

git add .
git commit -m "Add booking conflict validation"

git checkout main
git merge feature/classroom-search
```