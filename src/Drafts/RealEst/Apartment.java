package Drafts.RealEst;

import java.util.ArrayList;

public class Apartment {
    private double price;
    private ArrayList<Room> rooms;

    public Apartment(double price) {
        this.price = price;
        this.rooms = new ArrayList<>();
    }

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public void addRooms(String [] rooms) {
        for (String room : rooms) {
            addRoom(new Room(room));
        }
    }

    public void display() {
        System.out.print("Apartment price: " + price);
        System.out.print("Rooms: ");
        for (Room room : rooms) {
            System.out.println(room);
        }
    }



    static void main() {
        Apartment ap = new Apartment(120000);
        String [] rooms = {"bedroom", "bedroom", "livingroom", "wc"};
        ap.addRooms(rooms);
        ap.display();
    }



}
