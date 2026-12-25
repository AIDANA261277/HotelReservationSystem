public class Suite extends Room {
    private static final double SERVICE_FEE = 10000;

    public Suite(int number, double pricePerNight) {
        super(number, pricePerNight);
    }

    @Override
    public String getType() {
        return "Suite";
    }

    // one-time service fee is added to the price
    @Override
    public double calculatePrice(int nights) {
        return getPricePerNight() * nights + SERVICE_FEE;
    }

    @Override
    public String toString() {
        return super.toString() + ", one-time service fee: " + SERVICE_FEE;
    }
}
