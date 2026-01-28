package OOP_Package.sheet6.problem2;

public class Person {
    public String name;
    public String address;
    public int phone;
    public String email;

    public Person(String name, String address, int phone, String email) {
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Person: " + name;
    }
}
