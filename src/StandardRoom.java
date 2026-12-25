public class StandardRoom extends Room {

    public StandardRoom(int number, double pricePerNight) {
        super(number, pricePerNight);
    }

    @Override
    public String getType() {
        return "Standard";
    }

    @Override
    public double calculatePrice(int nights) {
        return getPricePerNight() * nights;
    }
}
