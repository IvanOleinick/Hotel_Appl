package hotel;

import hotel.generator.HotelDataGenerator;
import hotel.generator.RandomHotelDataGenerator;
import hotel.models.Booking;
import hotel.models.Guest;
import hotel.models.Room;
import hotel.models.RoomType;
import hotel.services.BookingFileService;
import hotel.services.DataStreamService;
import hotel.services.HotelAnalyticsService;
import hotel.services.HotelAnalyticsServiceImpl;
import hotel.services.HotelService;
import hotel.services.HotelServiceImpl;
import hotel.services.ObjectsStreamService;
import hotel.services.RoomFileService;
import hotel.services.RoomFileServiceImpl;
import hotel.services.RoomTypeFileService;

import java.util.List;

public class HotelAppl {

    private static final String ROOM_TYPES_FILE = "room_types.txt";
    private static final String BOOKING_FILE = "booking.txt";
    private static final String ROOMS_FILE = "rooms.dat";

    public static void main(String[] args) {
        try {
            HotelDataGenerator generator = new RandomHotelDataGenerator();
            HotelService hotelService = new HotelServiceImpl();
            RoomTypeFileService roomTypeFileService = new DataStreamService();
            BookingFileService bookingFileService = new ObjectsStreamService();
            RoomFileService roomFileService = new RoomFileServiceImpl();
            HotelAnalyticsService analyticsService = new HotelAnalyticsServiceImpl();

            List<RoomType> roomTypes = generator.getRoomTypes();
            for (RoomType roomType : roomTypes) {
                hotelService.addRoomType(roomType);
            }

            List<Room> rooms = generator.getRooms(hotelService.getRoomTypes());
            for (Room room : rooms) {
                hotelService.addRoom(room);
            }

            List<Guest> guests = generator.getGuests();
            for (Guest guest : guests) {
                hotelService.addGuest(guest);
            }

            List<Booking> bookings = generator.getBookings(hotelService.getRooms(), hotelService.getGuests());
            for (Booking booking : bookings) {
                hotelService.addBooking(booking);
            }

            roomTypeFileService.saveRoomTypes(hotelService.getRoomTypes(), ROOM_TYPES_FILE);
            bookingFileService.saveBookings(hotelService.getBookings(), BOOKING_FILE);
            roomFileService.saveRooms(hotelService.getRooms(), ROOMS_FILE);

            List<RoomType> restoredRoomTypes = roomTypeFileService.loadRoomTypes(ROOM_TYPES_FILE);
            List<Booking> restoredBookings = bookingFileService.loadBookings(BOOKING_FILE);
            List<Room> restoredRooms = roomFileService.loadRooms(ROOMS_FILE);

            System.out.println("Room types restore");
            restoredRoomTypes.forEach(System.out::println);
            System.out.println("=".repeat(30));

            System.out.println("Rooms restore");
            restoredRooms.forEach(System.out::println);
            System.out.println("=".repeat(30));

            System.out.println("Bookings restore");
            restoredBookings.forEach(System.out::println);
            System.out.println("=".repeat(30));

            System.out.println("average price " + analyticsService.getAverageBookingPrice(restoredBookings));
            System.out.println("most popular " + analyticsService.getMostPopularBookings(restoredBookings));
            System.out.println("available rooms " + analyticsService.getAvailableRoomsCount(restoredRooms, restoredBookings));
            System.out.println("occupied rooms " + analyticsService.getOccupiedRoomsCount(restoredRooms, restoredBookings));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}