package OOP_Package.sheet5;

public class Fan {
    String speed;
    boolean on;
    double radius;
    String color;
    public Fan(){
        speed="Slow";
        on=false;
        radius=5;
        color="blue";
    }
    public Fan(String speed, boolean on, int radius, String color){
        this.speed=speed;
        this.on=on;
        this.radius=radius;
        this.color=color;
    }

    @Override
    public String toString(){
        if (on==true){
            return ("Speed : "+speed+"\nColor : "+color+"\nRadius : "+radius);
        }
        else{
            return ("Color : "+color+"\nRadius : "+radius+"\nFan is off");
        }
    }
}
