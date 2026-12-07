package ZORK;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Zork {
    private Player player;
    private ArrayList<Room> rooms;
    private Dragon dragon;
    private Chest golden;
    private Chest silver;

    public Zork() {
        rooms = new ArrayList<>();
        Room green =  new Room("green");
        rooms.add(green);
        Room red =  new Room("red");
        rooms.add(red);
        Room yellow =  new Room("yellow");
        rooms.add(yellow);
        Room blue =  new Room("blue");
        rooms.add(blue);
        Room white =  new Room("white");
        rooms.add(white);

        green.addDoor(red, "west");
        red.addDoor(green, "east");
        red.addDoor(yellow, "north");
        yellow.addDoor(red, "south");
        yellow.addDoor(blue, "north");
        blue.addDoor(yellow, "south");
        blue.addDoor(white, "east");
        white.addDoor(blue, "west");

        Random random = new Random();
        Room currentRoom = rooms.get(random.nextInt(rooms.size()));
        player = new Player(currentRoom);

        dragon = new Dragon();
        Room dragonRoom = rooms.get(random.nextInt(rooms.size()));
        dragonRoom.setDragon(dragon);

        golden = new Chest("golden");
        silver = new Chest("silver");
        int r = random.nextInt(2);
        if (r == 0) {
            golden.addKey();
            dragon.setChest(golden);
        }else {
            silver.addKey();
            dragon.setChest(silver);
        }
    }



    public void runGame() {
        Scanner input = new Scanner(System.in);
        String [] directions = {"north", "east", "south", "west"};

        while (true) {

            System.out.println(player.getCurrentRoom().describe());
            System.out.println("> ");
            String response = input.nextLine(); // Inputs: north/south/east/west

            if (Arrays.asList(directions).contains(response)) {
                player.move(response);
            } else if (response.equals("ask dragon")) {
                if (dragon.canAnswer()) {
                    System.out.println("\n(Pokes dragon with stick, dragon growls and stands up)");
                    System.out.println("Dragon asks: " + dragon.askQuestion());
                    System.out.println("Answer-> ");
                    response = input.nextLine();
                    String answer = dragon.riddleRespond(response);
                    System.out.println(answer);
                } else if (!dragon.canAnswer()) {
                    System.out.println("The Dragon didn't respond...");
                }
            }
        }
    }

    static void main() {
        Zork zork = new Zork();
        System.out.println("Starting Zork...\n");
        zork.runGame();
    }

}
