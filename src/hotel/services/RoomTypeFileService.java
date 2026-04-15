package hotel.services;

import hotel.models.RoomType;

import java.io.IOException;
import java.util.List;

public interface RoomTypeFileService {
    void saveRoomTypes(List<RoomType> roomTypes, String fileName) throws IOException;
    List<RoomType> loadRoomTypes(String fileName) throws IOException;
}