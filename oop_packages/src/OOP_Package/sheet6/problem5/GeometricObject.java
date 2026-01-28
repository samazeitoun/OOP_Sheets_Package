package OOP_Package.sheet6.problem5;
import java.util.Date;
public class GeometricObject {
    public String color;
    public boolean filled;
    public Date dateCreated;
    public GeometricObject(){
        dateCreated=new Date();
    }
    public GeometricObject(String color, boolean filled){
        this.color=color;
        this.filled=filled;
        dateCreated = new Date();
    }
    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isFilled() {
        return filled;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    @Override
    public String toString() {
        return "GeometricObject created on " + dateCreated +
                "\nColor: " + color +
                "\nFilled: " + filled;
    }
}