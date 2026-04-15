package hotel.services;

import hotel.models.Booking;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;

public class ObjectsStreamService implements BookingFileService {

    @Override
    public void saveBookings(List<Booking> bookings, String fileName) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName))) {
            out.writeObject(bookings);
        }
    }

    @Override
    public List<Booking> loadBookings(String fileName) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {
            return (List<Booking>) in.readObject();
        }
    }
}