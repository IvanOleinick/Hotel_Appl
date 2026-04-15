package hotel.services;

import hotel.models.Booking;
import hotel.models.Guest;
import hotel.models.Room;
import hotel.models.RoomType;

import java.util.ArrayList;
import java.util.List;

public class HotelServiceImpl implements HotelService {
    private List<RoomType> roomTypes = new ArrayList<>();
    private List<Room> rooms = new ArrayList<>();
    private List<Guest> guests = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    @Override
    public void addRoomType(RoomType roomType) {
        roomTypes.add(roomType);
    }

    @Override
    public void addRoom(Room room) {
        rooms.add(room);
    }

    @Override
    public void addGuest(Guest guest) {
        guests.add(guest);
    }

    @Override
    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    @Override
    public List<RoomType> getRoomTypes() {
        return roomTypes;
    }

    @Override
    public List<Room> getRooms() {
        return rooms;
    }

    @Override
    public List<Guest> getGuests() {
        return guests;
    }

    @Override
    public List<Booking> getBookings() {
        return bookings;
    }
}