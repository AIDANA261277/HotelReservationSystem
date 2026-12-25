public class DeluxeRoom extends Room {
    private static final double BREAKFAST_PER_NIGHT = 3000;

    public DeluxeRoom(int number, double pricePerNight) {
        super(number, pricePerNight);
    }

    @Override
    public String getType() {
        return "Deluxe";
    }

    // price includes breakfast every night
    @Override
    public double calculatePrice(int nights) {
        return (getPricePerNight() + BREAKFAST_PER_NIGHT) * nights;
    }

    @Override
    public String toString() {
        return super.toString() + ", breakfast included";
    }
}
