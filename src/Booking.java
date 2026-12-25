import java.util.Objects;

public class Booking {
    private Guest guest;
    private Room room;
    private int nights;

    public Booking(Guest guest, Room room, int nights) {
        if (guest == null || room == null) {
            throw new IllegalArgumentException("Guest and room must not be null");
        }
        if (!room.isAvailable()) {
            throw new IllegalStateException("Room " + room.getNumber() + " is not available");
        }
        setNights(nights);
        this.guest = guest;
        this.room = room;
        room.setAvailable(false);
    }

    public Guest getGuest() { return guest; }

    public Room getRoom() { return room; }

    public int getNights() { return nights; }

    public void setNights(int nights) {
        if (nights <= 0) {
            throw new IllegalArgumentException("Nights must be positive");
        }
        this.nights = nights;
    }

    // polymorphism: the price depends on the real type of room and guest
    public double getTotalPrice() {
        return room.calculatePrice(nights) * (1 - guest.getDiscount());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Booking booking = (Booking) o;
        return nights == booking.nights
                && guest.equals(booking.guest)
                && room.equals(booking.room);
    }

    @Override
    public int hashCode() {
        return Objects.hash(guest, room, nights);
    }

    @Override
    public String toString() {
        return "Booking: " + guest.getName() + ", room #" + room.getNumber()
                + " (" + room.getType() + "), nights: " + nights
                + ", total: " + getTotalPrice();
    }
}
