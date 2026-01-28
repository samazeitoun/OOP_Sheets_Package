package OOP_Package.sheet3;

public class TV {
    int channel = 1;
    int volume = 1;
    boolean on = false;
    void turnOn() {
        on = true;
        System.out.println("TV is now ON.");
    }
    void turnOff() {
        on = false;
        System.out.println("TV is now OFF.");
    }
    void channelUp() {
        if (on && channel < 120) {
            channel++;
        }
    }
    void channelDown() {
        if (on && channel > 1) {
            channel--;
        }
    }
    void volumeUp() {
        if (on && volume < 7) {
            volume++;
        }
    }
    void volumeDown() {
        if (on && volume > 1) {
            volume--;
        }
    }
}
