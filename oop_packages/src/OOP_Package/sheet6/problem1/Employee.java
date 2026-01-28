package OOP_Package.sheet6.problem1;

public class Employee {
    int id;
    double salary;
    public Employee(int id, double salary){
        this.id=id;
        this.salary=salary;
    }
    public String work(){
        return "working as Employee";
    }
    public double getSalary(){
        return salary;
    }
}

