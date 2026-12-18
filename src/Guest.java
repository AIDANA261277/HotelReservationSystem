public class Guest {
    private String name;
    private String phone;
    private int age;

    public Guest() {
        this("Unknown", "-", 0);
    }

    public Guest(String name, String phone, int age) {
        this.name = name;
        this.phone = phone;
        this.age = age;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public boolean isOlderThan(Guest other) {
        return age > other.age;
    }

    @Override
    public String toString() {
        return "Guest: " + name + ", phone: " + phone + ", age: " + age;
    }
}
