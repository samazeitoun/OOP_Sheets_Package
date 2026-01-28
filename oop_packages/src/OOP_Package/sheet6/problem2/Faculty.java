package OOP_Package.sheet6.problem2;

public class Faculty extends Employee{
    public int officeHours;
    public int rank;

    public Faculty(String name, String address, int phone, String email,
                   String office, double salary, String dateHired,
                   int officeHours, int rank) {

        super(name, address, phone, email, office, salary, dateHired);
        this.officeHours = officeHours;
        this.rank = rank;
    }

    @Override
    public String toString() {
        return "Faculty: " + name;
    }
}
