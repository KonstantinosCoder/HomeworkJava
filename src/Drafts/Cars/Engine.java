package Drafts.Cars;

public class Engine {
    private boolean off;
    private String type;

    public Engine(String type) {
        off = true;
        this.type = type;
    }

    public void turnOn() {
        off = false;
        System.out.println(type + "Engine on");
    }
    public void turnOff() {
        off = true;
        System.out.println(type + "Engine off");
    }
}
