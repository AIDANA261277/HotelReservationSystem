import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Hotel {
    private String name;
    private List<Room> rooms = new ArrayList<>();
    private List<Guest> guests = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    public Hotel(String name) {
        this.name = name;
    }

    public String getName() { return name; }

    // copies are returned, so the lists cannot be changed from outside
    public List<Room> getRooms() { return new ArrayList<>(rooms); }

    public List<Guest> getGuests() { return new ArrayList<>(guests); }

    public List<Booking> getBookings() { return new ArrayList<>(bookings); }

    // ----- data pool -----

    public boolean addRoom(Room room) {
        if (rooms.contains(room)) {      // uses equals()
            return false;
        }
        rooms.add(room);
        return true;
    }

    public boolean addGuest(Guest guest) {
        if (guests.contains(guest)) {    // uses equals()
            return false;
        }
        guests.add(guest);
        return true;
    }

    public Booking bookRoom(Guest guest, int roomNumber, int nights) {
        Room room = findRoomByNumber(roomNumber);
        if (room == null || !room.isAvailable()) {
            return null;
        }
        Booking booking = new Booking(guest, room, nights);
        bookings.add(booking);
        return booking;
    }

    // ----- searching -----

    public Room findRoomByNumber(int number) {
        for (Room room : rooms) {
            if (room.getNumber() == number) {
                return room;
            }
        }
        return null;
    }

    public List<Guest> searchGuestsByName(String part) {
        List<Guest> result = new ArrayList<>();
        for (Guest guest : guests) {
            if (guest.getName().toLowerCase().contains(part.toLowerCase())) {
                result.add(guest);
            }
        }
        return result;
    }

    // ----- filtering -----

    public List<Room> filterAvailableRooms() {
        List<Room> result = new ArrayList<>();
        for (Room room : rooms) {
            if (room.isAvailable()) {
                result.add(room);
            }
        }
        return result;
    }

    public List<Room> filterRoomsByMaxPrice(double maxPrice) {
        List<Room> result = new ArrayList<>();
        for (Room room : rooms) {
            if (room.getPricePerNight() <= maxPrice) {
                result.add(room);
            }
        }
        return result;
    }

    public List<Room> filterRoomsByType(String type) {
        List<Room> result = new ArrayList<>();
        for (Room room : rooms) {
            if (room.getType().equalsIgnoreCase(type)) {
                result.add(room);
            }
        }
        return result;
    }

    // ----- sorting -----

    public List<Room> sortRoomsByPrice() {
        List<Room> sorted = new ArrayList<>(rooms);
        Collections.sort(sorted, Comparator.comparingDouble(Room::getPricePerNight));
        return sorted;
    }

    public List<Guest> sortGuestsByName() {
        List<Guest> sorted = new ArrayList<>(guests);
        Collections.sort(sorted, Comparator.comparing(Guest::getName));
        return sorted;
    }

    public List<Guest> sortGuestsByAge() {
        List<Guest> sorted = new ArrayList<>(guests);
        Collections.sort(sorted, Comparator.comparingInt(Guest::getAge));
        return sorted;
    }

    public List<Booking> sortBookingsByTotalPriceDescending() {
        List<Booking> sorted = new ArrayList<>(bookings);
        Collections.sort(sorted, Comparator.comparingDouble(Booking::getTotalPrice).reversed());
        return sorted;
    }

    @Override
    public String toString() {
        return "Hotel " + name + ": rooms " + rooms.size() + ", guests " + guests.size()
                + ", bookings " + bookings.size();
    }
}
