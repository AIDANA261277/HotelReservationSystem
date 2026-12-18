public class Main {
    public static void main(String[] args) {
        Room room1 = new Room(101, "Standard", 20000);
        Room room2 = new Room(202, "Deluxe", 35000);
        Room room3 = new Room(303, "Suite", 60000);

        Guest guest1 = new Guest("Aliya", "+7 700 000 0001", 25);
        Guest guest2 = new Guest("Daniyar", "+7 700 000 0002", 31);

        Booking booking1 = new Booking(guest1, room1, 3);
        Booking booking2 = new Booking(guest2, room2, 2);

        System.out.println("--- Rooms ---");
        System.out.println(room1);
        System.out.println(room2);
        System.out.println(room3);

        System.out.println("--- Guests ---");
        System.out.println(guest1);
        System.out.println(guest2);

        System.out.println("--- Bookings ---");
        System.out.println(booking1);
        System.out.println(booking2);

        System.out.println("--- Comparison ---");
        Room expensive = room1.isMoreExpensiveThan(room2) ? room1 : room2;
        System.out.println("More expensive room: #" + expensive.getNumber());

        Guest older = guest1.isOlderThan(guest2) ? guest1 : guest2;
        System.out.println("Older guest: " + older.getName());

        if (booking1.getTotalPrice() > booking2.getTotalPrice()) {
            System.out.println("Booking 1 costs more than booking 2");
        } else if (booking1.getTotalPrice() < booking2.getTotalPrice()) {
            System.out.println("Booking 2 costs more than booking 1");
        } else {
            System.out.println("Both bookings cost the same");
        }

        System.out.println("--- Setters ---");
        booking1.setNights(5);
        System.out.println(booking1);
    }
}