package Week04;

import java.util.Scanner;

public class Reservations {
    static void main() {
        Scanner in = new Scanner(System.in);
        TrainWagon train = new TrainWagon();
        Routes routes = new Routes();

        System.out.println("Loading JavaRails reservation portal...");
        System.out.println("------------------------------------------\n");
        System.out.println("Enter passenger name for reservation");
        String name = in.nextLine();
        System.out.println("\nChoose route: ");
        for (int i = 0; i < routes.routelib.length; i++) {
            System.out.println(i + ". Departure: " + routes.routelib[i][0] + "Destination: " +
                    routes.routelib[i][1] + "Dep. Time: " + routes.routelib[i][2]);
        }
        int selroute = in.nextInt();
        System.out.println("Looking for available seats for " + name);
        boolean seatfound = train.findSeat();
        if  (!seatfound) {
            System.out.println("No seats available, reservation failed.");
            System.exit(0);
        } else {
            System.out.println("Available seat found, reservation complete.");
        }

        System.out.println("\nReservation receipt: ");
        System.out.println("Route " + selroute + " for " + name);

    }
}
