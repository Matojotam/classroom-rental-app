# UML Class Diagram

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

    CustomerRepositoryImpl --> Customer : manages
    ClassroomRepositoryImpl --> Classroom : manages
    BookingRepositoryImpl --> Booking : manages

    Main --> DatabaseManager : obtains connection
    Main --> ConsoleUI : creates
    Main --> CustomerRepositoryImpl : creates
    Main --> ClassroomRepositoryImpl : creates
    Main --> BookingRepositoryImpl : creates

    Customer "1" --> "0..*" Booking : makes
    Classroom "1" --> "0..*" Booking : reserved by

```