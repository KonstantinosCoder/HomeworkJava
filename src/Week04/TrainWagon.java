package Week04;

import java.util.Random;

public class TrainWagon {
    final int seats = 10;
    Random rand = new Random();
    int avseats = rand.nextInt(0, seats);

    public boolean findSeat() {
        if (avseats == 0) {
            return false;
        } else {
            return true;
        }
    }
}

