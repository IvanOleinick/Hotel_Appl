package hotel.models;

import java.io.Serializable;
import java.util.Objects;

public class RoomType implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private double pricePerNight;
    private int capacity;

    public RoomType(String name, double pricePerNight, int capacity) {
        this.name = name;
        this.pricePerNight = pricePerNight;
        this.capacity = capacity;
    }

    public String getName() {
        return name;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        return "RoomType{" +
                "name='" + name + '\'' +
                ", pricePerNight=" + pricePerNight +
                ", capacity=" + capacity +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RoomType roomType = (RoomType) o;
        return Double.compare(pricePerNight, roomType.pricePerNight) == 0
                && capacity == roomType.capacity
                && Objects.equals(name, roomType.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, pricePerNight, capacity);
    }
}