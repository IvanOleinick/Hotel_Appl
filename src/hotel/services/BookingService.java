package hotel.services;

import hotel.models.Booking;
import hotel.models.Guest;
import hotel.models.Room;

import java.time.LocalDate;
import java.util.List;

public interface BookingService {
    boolean isRoomAvailable(Room room, LocalDate checkIn, LocalDate checkOut, List<Booking> bookings);
    Booking createBooking(Guest guest, Room room, LocalDate checkIn, LocalDate checkOut, List<Booking> bookings);
}