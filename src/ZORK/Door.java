package ZORK;

public class Door {
    private Room destinationRoom;
    private String direction;

    public Door(Room room, String direction) {
        this.destinationRoom = room;
        this.direction = direction;
    }

    public String describe() {
        return "A " + destinationRoom.getColor() + " door towards the " + direction + "\n";
    }

    public boolean hasDirection(String direction) {
        return this.direction.equals(direction);
    }

    public Room getDestinationRoom() {
        return destinationRoom;
    }

}
