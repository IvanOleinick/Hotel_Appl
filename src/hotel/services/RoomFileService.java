package hotel.services;

import hotel.models.Room;

import java.io.IOException;
import java.util.List;

public interface RoomFileService {
    void saveRooms(List<Room> rooms, String fileName) throws IOException;
    List<Room> loadRooms(String fileName) throws IOException, ClassNotFoundException;
}