package OOP_Package.sheet4;

public class Rectangle {
    public double width;
    double height;
    public Rectangle(double width, double height){
        this.width=width;
        this.height=height;
    }
    public double calculateArea(){
        return width*height;
    }
    public double calculatePerimeter(){
        return 2*(width+height);
    }
}
