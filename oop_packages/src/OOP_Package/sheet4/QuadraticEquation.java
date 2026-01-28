package OOP_Package.sheet4;

import java.lang.Math;
public class QuadraticEquation {
    private double a,b,c;

    public QuadraticEquation(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }
    public double Discriminant(double a,double b,double c){
        return (b*b)-(4*a*c);
    }
    public double calcRoot1(){
        if (Discriminant(a,b,c)>=0){
            return ((-b)+Math.sqrt(Discriminant(a,b,c)))/(2*a);}
        else{
            return 0;
        }
    }
    public double calcRoot2(){
        if (Discriminant(a,b,c)>0){
            return ((-b)-Math.sqrt(Discriminant(a,b,c)))/(2*a);}
        else{
            return 0;
        }
    }
}
