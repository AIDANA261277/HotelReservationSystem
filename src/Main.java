import java.util.List;

public class Main {

    static void print(String title, List<?> list) {
        System.out.println("--- " + title + " ---");
        for (Object item : list) {
            System.out.println(item);
        }
    }

    public static void main(String[] args) {
        Hotel hotel = new Hotel("Grand");

        // data pool: different types of rooms in one list (polymorphism)
        hotel.addRoom(new StandardRoom(101, 20000));
        hotel.addRoom(new StandardRoom(102, 22000));
        hotel.addRoom(new DeluxeRoom(201, 35000));
        hotel.addRoom(new Suite(301, 60000));

        hotel.addGuest(new Guest("Aliya", "+7 700 000 0001", 25));
        hotel.addGuest(new Guest("Daniyar", "+7 700 000 0002", 31));
        hotel.addGuest(new VipGuest("Madina", "+7 700 000 0003", 40, 120));

        // equals() and hashCode(): duplicates are rejected
        boolean addedRoom = hotel.addRoom(new StandardRoom(101, 20000));
        boolean addedGuest = hotel.addGuest(new Guest("Aliya", "+7 700 000 0001", 25));
        System.out.println("Duplicate room added: " + addedRoom);
        System.out.println("Duplicate guest added: " + addedGuest);

        Guest sample1 = new Guest("Test", "+7 700 111 1111", 20);
        Guest sample2 = new Guest("Test", "+7 700 111 1111", 20);
        System.out.println("equals: " + sample1.equals(sample2));
        System.out.println("same hashCode: " + (sample1.hashCode() == sample2.hashCode()));

        print("All rooms", hotel.getRooms());
        print("All guests", hotel.getGuests());

        // polymorphism: the same method gives different results
        System.out.println("--- Price for 3 nights ---");
        for (Room room : hotel.getRooms()) {
            System.out.println(room.getType() + " #" + room.getNumber()
                    + ": " + room.calculatePrice(3));
        }

        // bookings
        List<Guest> guests = hotel.getGuests();
        hotel.bookRoom(guests.get(0), 101, 3);
        hotel.bookRoom(guests.get(1), 201, 2);
        hotel.bookRoom(guests.get(2), 301, 2);

        Booking again = hotel.bookRoom(guests.get(1), 101, 1);
        if (again == null) {
            System.out.println("Room 101 is not available");
        }

        print("Bookings", hotel.getBookings());

        // filtering
        print("Available rooms", hotel.filterAvailableRooms());
        print("Rooms up to 25000", hotel.filterRoomsByMaxPrice(25000));
        print("Standard rooms", hotel.filterRoomsByType("standard"));

        // searching
        print("Guests with 'ad' in name", hotel.searchGuestsByName("ad"));
        Room found = hotel.findRoomByNumber(201);
        System.out.println("--- Room 201 ---");
        System.out.println(found);

        // sorting
        print("Rooms sorted by price", hotel.sortRoomsByPrice());
        print("Guests sorted by name", hotel.sortGuestsByName());
        print("Guests sorted by age", hotel.sortGuestsByAge());
        print("Bookings sorted by total (high to low)",
                hotel.sortBookingsByTotalPriceDescending());

        // comparing
        Room r1 = hotel.findRoomByNumber(101);
        Room r2 = hotel.findRoomByNumber(301);
        System.out.println("--- Comparison ---");
        System.out.println("Room 301 more expensive than 101: " + r2.isMoreExpensiveThan(r1));
        System.out.println("Madina older than Aliya: " + guests.get(2).isOlderThan(guests.get(0)));

        System.out.println(hotel);
    }
}
