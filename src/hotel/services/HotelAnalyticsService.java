package hotel.services;

import hotel.models.Booking;
import hotel.models.Room;

import java.util.List;

public interface HotelAnalyticsService {
    int getTotalBookings(List<Booking> bookings);
    double getAverageBookingPrice(List<Booking> bookings);
    String getMostPopularBookings(List<Booking> bookings);
    long getAvailableRoomsCount(List<Room> rooms, List<Booking> bookings);
    long getOccupiedRoomsCount(List<Room> rooms, List<Booking> bookings);
}