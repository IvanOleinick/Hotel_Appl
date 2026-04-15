package hotel.services;

import hotel.models.Booking;

import java.io.IOException;
import java.util.List;

public interface BookingFileService {
    void saveBookings(List<Booking> bookings, String fileName) throws IOException;
    List<Booking> loadBookings(String fileName) throws IOException, ClassNotFoundException;
}