package hotel.services;

import hotel.models.Booking;
import hotel.models.Room;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HotelAnalyticsServiceImpl implements HotelAnalyticsService {

    @Override
    public int getTotalBookings(List<Booking> bookings) {
        if (bookings == null || bookings.isEmpty()) {
            return 0;
        }
        return bookings.size();
    }

    @Override
    public double getAverageBookingPrice(List<Booking> bookings) {
        if (bookings == null || bookings.isEmpty()) {
            return 0;
        }
        return bookings.stream()
                .mapToDouble(Booking::getTotalPrice)
                .average()
                .orElse(0);
    }

    @Override
    public String getMostPopularBookings(List<Booking> bookings) {
        if (bookings == null || bookings.isEmpty()) {
            return "no types";
        }

        return bookings.stream()
                .collect(Collectors.groupingBy(b -> b.getRoom().getType().getName(), Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("no types");
    }

    @Override
    public long getAvailableRoomsCount(List<Room> rooms, List<Booking> bookings) {
        if (rooms == null || rooms.isEmpty()) {
            return 0;
        }

        return rooms.stream()
                .filter(room -> bookings == null || bookings.stream().noneMatch(b -> b.getRoom().equals(room)))
                .count();
    }

    @Override
    public long getOccupiedRoomsCount(List<Room> rooms, List<Booking> bookings) {
        if (rooms == null || rooms.isEmpty()) {
            return 0;
        }

        return rooms.stream()
                .filter(room -> bookings != null && bookings.stream().anyMatch(b -> b.getRoom().equals(room)))
                .count();
    }
}