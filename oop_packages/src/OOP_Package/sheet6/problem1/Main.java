package OOP_Package.sheet6.problem1;

public class Main {
    public static void main(String[] args) {
        Employee e=new Employee(1,2000);
        HRManager m=new HRManager(3,4000);
        System.out.println(e.work());
        System.out.println(e.getSalary());
        System.out.println(m.work());
        System.out.println(m.getSalary());
        m.addEmployee();
    }
}
