public class Guest extends Person {

    public Guest() {
        this("Unknown", "-", 0);
    }

    public Guest(String name, String phone, int age) {
        super(name, phone, age);
    }

    @Override
    public String getRole() {
        return "Guest";
    }

    @Override
    public double getDiscount() {
        return 0.0;
    }
}
