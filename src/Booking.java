public class Booking {
    private Guest guest;
    private Room room;
    private int nights;

    public Booking(Guest guest, Room room, int nights) {
        this.guest = guest;
        this.room = room;
        this.nights = nights;
        room.setAvailable(false);
    }

    public Guest getGuest() { return guest; }
    public void setGuest(Guest guest) { this.guest = guest; }
    public Room getRoom() { return room; }
    public void setRoom(Room newRoom) {
        room.setAvailable(true);
        newRoom.setAvailable(false);
        room = newRoom;
    }
    public int getNights() { return nights; }
    public void setNights(int nights) { this.nights = nights; }

    public double getTotalPrice() {
        return room.getPricePerNight() * nights;
    }

    @Override
    public String toString() {
        return "Booking: " + guest.getName() + ", room #" + room.getNumber()
                + ", nights: " + nights + ", total: " + getTotalPrice();
    }
}
