package booking;

public class Passenger {

    private int id, age;
    private String name, gender, phone;

    public Passenger(int id, String n, int a, String g, String p) {
        this.id = id;
        name = n;
        age = a;
        gender = g;
        phone = p;
    }

    public Passenger(String n, int a, String g, String p) {
        this(0, n, a, g, p);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getPhone() {
        return phone;
    }
}
