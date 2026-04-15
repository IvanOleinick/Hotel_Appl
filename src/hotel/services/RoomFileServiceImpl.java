package hotel.services;

import hotel.models.Room;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;

public class RoomFileServiceImpl implements RoomFileService {

    @Override
    public void saveRooms(List<Room> rooms, String fileName) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName))) {
            out.writeObject(rooms);
        }
    }

    @Override
    public List<Room> loadRooms(String fileName) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {
            return (List<Room>) in.readObject();
        }
    }
}