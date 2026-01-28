package OOP_Package.sheet6.problem2;

public class Main {
    public static void main(String[] args) {
        Person p = new Person("John", "Cairo", 12345, "john@mail.com");

        Student s = new Student("Sara", "Alex", 67890, "sara@mail.com", Student.FRESHMAN);

        Employee e = new Employee("Mark", "Giza", 11111, "mark@mail.com",
                "Room 201", 5000, "2023-10-01");

        Faculty f = new Faculty("Dr. Mona", "Nasr City", 22222, "mona@mail.com",
                "Room 301", 15000, "2020-01-01", 10, 1);

        Staff st = new Staff("Adam", "Heliopolis", 33333, "adam@mail.com",
                "Room 102", 7000, "2022-06-15", "Administrator");

        System.out.println(p.toString());
        System.out.println(s.toString());
        System.out.println(e.toString());
        System.out.println(f.toString());
        System.out.println(st.toString());
    }
}
