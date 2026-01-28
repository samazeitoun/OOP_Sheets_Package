package OOP_Package.sheet6.problem2;

public class Staff extends Employee{
    public String title;

    public Staff(String name, String address, int phone, String email,
                 String office, double salary, String dateHired, String title) {

        super(name, address, phone, email, office, salary, dateHired);
        this.title = title;
    }

    @Override
    public String toString() {
        return "Staff: " + name;
    }
}
