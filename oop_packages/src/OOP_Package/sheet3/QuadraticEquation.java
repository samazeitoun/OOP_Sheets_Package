package OOP_Package.sheet3;

import java.lang.Math;
public class QuadraticEquation {
    double a=0, b=0, c=0, discriminant;
    double calcDisc(){
        discriminant=(b*b)-(4*a*c);
        return discriminant;
    }
    double calcRoot1(){
        return (-b+Math.sqrt(discriminant))/(2*a);
    }
    double calcRoot2(){
        return (-b-Math.sqrt(discriminant))/(2*a);
    }
}