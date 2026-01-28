package OOP_Package.sheet6.problem1;

public class HRManager extends Employee{
    int members=0;
    public HRManager(int id, double salary){
        super(id,salary);}
    @Override
    public String work(){
        return "Managing Employee";
    }
    public void addEmployee(){
        members+=1;
    }
}
