package OOP_Package.sheet5;

import java.lang.Math;
public class RegularPolygon {
    int n=3;
    double side=1;
    double x=0;
    private double y=0;

    public RegularPolygon() {
    }
    public RegularPolygon(int n, double side){
        this.n=n;
        this.side=side;
    }
    public RegularPolygon(int n, double side, double x, double y){
        this.n=n;
        this.side=side;
        this.x=x;
        this.y=y;
    }
    double getPerimeter(){
        return n*side;
    }
    double getArea(){
        return (n*side*side)/(4*Math.tan(Math.PI/n));
    }

}
