package hotel.services;

import hotel.models.Booking;
import hotel.models.Guest;
import hotel.models.Room;

import java.time.LocalDate;
import java.util.List;

public class BookingServiceImpl implements BookingService {

    @Override
    public boolean isRoomAvailable(Room room, LocalDate checkIn, LocalDate checkOut, List<Booking> bookings) {
        for (Booking booking : bookings) {
            if (booking.getRoom().equals(room)) {
                boolean overlaps = checkIn.isBefore(booking.getCheckOut())
                        && checkOut.isAfter(booking.getCheckIn());

                if (overlaps) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public Booking createBooking(Guest guest, Room room, LocalDate checkIn, LocalDate checkOut, List<Booking> bookings) {
        if (!isRoomAvailable(room, checkIn, checkOut, bookings)) {
            return null;
        }

        Booking booking = new Booking(guest, room, checkIn, checkOut);
        bookings.add(booking);
        return booking;
    }
}