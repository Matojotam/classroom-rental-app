package se.lexicon;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        DatabaseManager dbManager = new DatabaseManager();
        try {
            dbManager.connect();
            BookingRepository repo = new BookingRepository(dbManager);

            // Example: Save a booking
            Booking booking = new Booking(1, 101, 201, LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(12, 0), "No comments");
            repo.saveBooking(booking);

            // Example: Find upcoming bookings
            List<Booking> upcoming = repo.findUpcoming();
            for (Booking b : upcoming) {
                System.out.println(b.getDate() + " - " + b.getStartTime());
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                dbManager.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
