import java.util.Objects;

public abstract class Person {
    private String name;
    private String phone;
    private int age;

    public Person(String name, String phone, int age) {
        setName(name);
        setPhone(phone);
        setAge(age);
    }

    public String getName() { return name; }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be empty");
        }
        this.name = name;
    }

    public String getPhone() { return phone; }

    public void setPhone(String phone) {
        if (phone == null || phone.isBlank()) {
            throw new IllegalArgumentException("Phone must not be empty");
        }
        this.phone = phone;
    }

    public int getAge() { return age; }

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age must not be negative");
        }
        this.age = age;
    }

    // abstract methods: every subclass must implement them
    public abstract String getRole();

    public abstract double getDiscount();

    public boolean isOlderThan(Person other) {
        return age > other.age;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return age == person.age
                && name.equals(person.name)
                && phone.equals(person.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, phone, age);
    }

    @Override
    public String toString() {
        return getRole() + ": " + name + ", phone: " + phone + ", age: " + age;
    }
}
