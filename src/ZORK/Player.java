package ZORK;

public class Player {
    private Room currentRoom;

    public Player(Room currentRoom) {
        this.currentRoom = currentRoom;
    }

    public void move(String direction) {
        Room nextRoom = currentRoom.getNextRoom(direction);
        if (nextRoom != null) {
            currentRoom = nextRoom;
        } else {
            System.out.println("There isn't any door towards the " + direction);
        }
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }


}
