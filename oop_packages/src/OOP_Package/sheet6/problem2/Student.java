package OOP_Package.sheet6.problem2;

public class Student extends Person{
    public static final String FRESHMAN = "Freshman";
    public static final String JUNIOR = "Junior";
    public static final String SENIOR = "Senior";

    public final String classStatus;

    public Student(String name, String address, int phone, String email, String classStatus) {
        super(name, address, phone, email);
        this.classStatus = classStatus;
    }

    @Override
    public String toString() {
        return "Student: " + name;
    }
}

