import java.util.Objects;

public abstract class Room {
    private int number;
    private double pricePerNight;
    private boolean available;

    public Room(int number, double pricePerNight) {
        setNumber(number);
        setPricePerNight(pricePerNight);
        this.available = true;
    }

    public int getNumber() { return number; }

    public void setNumber(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("Room number must be positive");
        }
        this.number = number;
    }

    public double getPricePerNight() { return pricePerNight; }

    public void setPricePerNight(double pricePerNight) {
        if (pricePerNight < 0) {
            throw new IllegalArgumentException("Price must not be negative");
        }
        this.pricePerNight = pricePerNight;
    }

    public boolean isAvailable() { return available; }

    public void setAvailable(boolean available) { this.available = available; }

    // abstract methods: every type of room calculates the price in its own way
    public abstract String getType();

    public abstract double calculatePrice(int nights);

    public boolean isMoreExpensiveThan(Room other) {
        return pricePerNight > other.pricePerNight;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Room room = (Room) o;
        return number == room.number;
    }

    @Override
    public int hashCode() {
        return Objects.hash(number);
    }

    @Override
    public String toString() {
        return getType() + " #" + number + ", price per night: " + pricePerNight
                + ", available: " + available;
    }
}
