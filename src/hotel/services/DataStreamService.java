package hotel.services;

import hotel.models.RoomType;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DataStreamService implements RoomTypeFileService {

    @Override
    public void saveRoomTypes(List<RoomType> roomTypes, String fileName) throws IOException {
        try (DataOutputStream out = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(fileName)))) {
            out.writeInt(roomTypes.size());
            for (RoomType type : roomTypes) {
                out.writeUTF(type.getName());
                out.writeDouble(type.getPricePerNight());
                out.writeInt(type.getCapacity());
            }
        }
    }

    @Override
    public List<RoomType> loadRoomTypes(String fileName) throws IOException {
        List<RoomType> res = new ArrayList<>();

        try (DataInputStream in = new DataInputStream(new BufferedInputStream(new FileInputStream(fileName)))) {
            int size = in.readInt();
            for (int i = 0; i < size; i++) {
                String name = in.readUTF();
                double pricePerNight = in.readDouble();
                int capacity = in.readInt();
                res.add(new RoomType(name, pricePerNight, capacity));
            }
        }
        return res;
    }
}