public class Room {
    private int number;
    private String type;
    private double pricePerNight;
    private boolean available;

    public Room() {
        this(0, "Standard", 0);
    }

    public Room(int number, String type, double pricePerNight) {
        this.number = number;
        this.type = type;
        this.pricePerNight = pricePerNight;
        this.available = true;
    }

    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public double getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(double price) { this.pricePerNight = price; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public boolean isMoreExpensiveThan(Room other) {
        return pricePerNight > other.pricePerNight;
    }

    @Override
    public String toString() {
        return "Room #" + number + " (" + type + "), price: " + pricePerNight
                + ", available: " + available;
    }
}