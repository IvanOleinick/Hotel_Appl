package hotel.generator;

import hotel.models.Booking;
import hotel.models.Guest;
import hotel.models.Room;
import hotel.models.RoomType;

import java.util.List;

public interface HotelDataGenerator {
    List<RoomType> getRoomTypes();
    List<Room> getRooms(List<RoomType> types);
    List<Guest> getGuests();
    List<Booking> getBookings(List<Room> rooms, List<Guest> guests);
}