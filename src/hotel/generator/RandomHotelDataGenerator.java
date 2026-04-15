package hotel.generator;

import hotel.models.Booking;
import hotel.models.Guest;
import hotel.models.Room;
import hotel.models.RoomType;
import hotel.services.BookingService;
import hotel.services.BookingServiceImpl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomHotelDataGenerator implements HotelDataGenerator {
    private static final Random RND = new Random();
    private static final int NUMBER_ROOMS = 20;
    private static final int NUMBER_OF_GUEST = 10;
    private static final int NUMBER_OF_BOOKINGS = 10;

    private BookingService bookingService = new BookingServiceImpl();

    @Override
    public List<RoomType> getRoomTypes() {
        List<RoomType> list = new ArrayList<>();
        list.add(new RoomType("Standard", 120.0, 2));
        list.add(new RoomType("Deluxe", 180.0, 3));
        list.add(new RoomType("Suite", 300.0, 4));
        return list;
    }

    @Override
    public List<Room> getRooms(List<RoomType> types) {
        List<Room> list = new ArrayList<>();
        for (int i = 0; i < NUMBER_ROOMS; i++) {
            int roomNumber = 101 + i;
            RoomType type = types.get(RND.nextInt(types.size()));
            list.add(new Room(roomNumber, type));
        }
        return list;
    }

    @Override
    public List<Guest> getGuests() {
        List<Guest> list = new ArrayList<>();
        for (int i = 0; i < NUMBER_OF_GUEST; i++) {
            list.add(new Guest(i, "Guest" + i, "guest_" + i + "@gmail.com", "Password" + i));
        }
        return list;
    }

    @Override
    public List<Booking> getBookings(List<Room> rooms, List<Guest> guests) {
        List<Booking> bookings = new ArrayList<>();
        int attempts = 0;
        int maxAttempts = 1000;

        while (bookings.size() < NUMBER_OF_BOOKINGS && attempts < maxAttempts) {
            attempts++;

            Guest guest = guests.get(RND.nextInt(guests.size()));
            Room room = rooms.get(RND.nextInt(rooms.size()));
            LocalDate checkIn = LocalDate.now().plusDays(RND.nextInt(100));
            LocalDate checkOut = checkIn.plusDays(1 + RND.nextInt(7));

            bookingService.createBooking(guest, room, checkIn, checkOut, bookings);
        }
        return bookings;
    }
}