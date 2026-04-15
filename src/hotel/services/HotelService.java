package hotel.services;

import hotel.models.Booking;
import hotel.models.Guest;
import hotel.models.Room;
import hotel.models.RoomType;

import java.util.List;

public interface HotelService {
    void addRoomType(RoomType roomType);
    void addRoom(Room room);
    void addGuest(Guest guest);
    void addBooking(Booking booking);

    List<RoomType> getRoomTypes();
    List<Room> getRooms();
    List<Guest> getGuests();
    List<Booking> getBookings();
}