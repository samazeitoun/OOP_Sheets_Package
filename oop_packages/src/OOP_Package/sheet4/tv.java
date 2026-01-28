package OOP_Package.sheet4;

public class tv {
    int channel=0;
    int volume=0;
    boolean tv_onOrOff=false;
    public tv(int channel, int volume){
        this.channel=channel;
        this.volume=volume;
    }
    public void turnOn(){
        tv_onOrOff=true; // TV is On
        System.out.println("TV is On");
    }
    public void turnOff(){
        tv_onOrOff=false; // TV is Off
        System.out.println("TV is Off");
    }
    public void channelUp(){
        if (tv_onOrOff){
            channel++;
            System.out.println("Channel : "+channel);}
        else {
            System.out.println("Turn on the TV first!");
        }
    }
    public void channelDown(){
        if (tv_onOrOff){
            channel--;
            System.out.println("Channel : "+channel);}
        else {
            System.out.println("Turn on the TV first!");
        }
    }
    public void VolumeUp(){
        if (tv_onOrOff){
            volume++;
            System.out.println("Volume : "+volume);}
        else {
            System.out.println("Turn on the TV first!");
        }
    }
    public void VolumeDown(){
        if (tv_onOrOff){
            volume--;
            System.out.println("Volume : "+volume);}
        else {
            System.out.println("Turn on the TV first!");
        }
    }
}
