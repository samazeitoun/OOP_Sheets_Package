package OOP_Package.sheet5;
import java.util.Date;
public class Account {
    int id;
    double balance;
    double annualInterestRate;
    Date creationDate;

    public Account(){
        id=0;
        balance=0;
        annualInterestRate=0;

    }
    public Account(int id, double balance){
        this.id=id;
        this.balance=balance;
        creationDate = new Date();

    }
    public void setAIR(double annualInterestRate){
        this.annualInterestRate=annualInterestRate;
    }
    public double getMonthlyInterestRate(){
        return annualInterestRate/12;
    }
    public double getMonthlyInterest(){
        return balance*((annualInterestRate*100)/12);
    }
    public void withdraw(double amount){
        balance-=amount;
    }
    public void deposit(double amount){
        balance+=amount;
    }
}