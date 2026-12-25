public class VipGuest extends Guest {
    private int points;

    public VipGuest(String name, String phone, int age, int points) {
        super(name, phone, age);
        setPoints(points);
    }

    public int getPoints() { return points; }

    public void setPoints(int points) {
        if (points < 0) {
            throw new IllegalArgumentException("Points must not be negative");
        }
        this.points = points;
    }

    @Override
    public String getRole() {
        return "VIP Guest";
    }

    @Override
    public double getDiscount() {
        return 0.15;
    }

    @Override
    public String toString() {
        return super.toString() + ", points: " + points + ", discount: 15%";
    }
}
