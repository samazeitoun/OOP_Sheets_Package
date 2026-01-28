package OOP_Package.sheet6.problem2;

public class Employee extends Person{
    public String office;
    public double salary;
    public String dateHired;

    public Employee(String name, String address, int phone, String email,
                    String office, double salary, String dateHired) {

        super(name, address, phone, email);
        this.office = office;
        this.salary = salary;
        this.dateHired = dateHired;
    }

    @Override
    public String toString() {
        return "Employee: " + name;
    }
}
