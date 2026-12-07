package ZORK;

import java.util.ArrayList;
import java.util.Random;

public class Dragon {
    private ArrayList<Riddle> riddles;
    private Riddle selectedRiddle;
    private boolean acceptsQuestions;
    private Chest chestWithKey;


    public Dragon() {
        acceptsQuestions = true;
        chestWithKey = null;
        riddles = new ArrayList<>();
        riddles.add(new Riddle("I have cities, but no houses. " +
                "I have mountains, but no trees. " + "I have water, but no fish. " +
                "What am I? ", "Map"));
        riddles.add(new Riddle("I speak with no mouth and hear without ears, " +
                "I have no body yet I come alive in the wind. " + "What am I?", "Echo"));
        riddles.add(new Riddle("I am thoroughly perforated, yet I still hold water. " +
                "What am I?", "Sponge"));
        riddles.add(new Riddle("What needs to break, before it can be used?", "Egg"));
        riddles.add(new Riddle("I have an eye, but I cannot see. " +
                "I have a sharp point, yet I am no weapon." + "What am I?", "Needle"));
        riddles.add(new Riddle("When you do not know what I am, I am something, " +
                "but when you do know what I am, I am nothing. " + "What am I?", "Riddle"));
        riddles.add(new Riddle("You shall only meet me once, but then you will know me forever. " +
                "What am I?", "Death"));
        riddles.add(new Riddle("If you are to keep it, you must first give it to me. " +
                "What am I?", "Your word"));
    }

    public void setChest(Chest chest) {
        this.chestWithKey = chest;
    }
    public boolean canAnswer() {
        return acceptsQuestions;
    }

    public boolean checkAnswer(String answer) {
        return selectedRiddle.checkAnswer(answer);
    }


    public String askQuestion() {
        if (!acceptsQuestions) {
            return "The Dragon didn't respond...";
        }
        Random rand = new Random();
        int pos = rand.nextInt(riddles.size());
        selectedRiddle = riddles.get(pos);
        return selectedRiddle.getQuestion();
    }


    public String riddleRespond(String answer) {
        if (checkAnswer(answer)) {
            return "Dragon: Correct... the thing you seek might be in a " + chestWithKey.getType() + " chest...\n";
        } else {
            acceptsQuestions = false;
            return "(Dragon angrily swipes at you)\n" + "Dragon: Incorrect... Do not bother me again...\n" + "(Dragon goes back to sleep)\n";
    }
    }

}
