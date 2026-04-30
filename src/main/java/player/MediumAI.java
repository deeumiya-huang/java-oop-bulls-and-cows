package player;

import model.SecretCode;

import java.util.ArrayList;
import java.util.List;

import static model.SecretCode.generateRandomCode;

public class MediumAI extends AiPlayer{
    private final List<String> guessRecord = new ArrayList<>();
    public MediumAI(String name) {
        super(name);
    }

    @Override
    public String makeGuess() {
        boolean isValid = false;
        String guess = "";
        while (!isValid) {
            guess = generateRandomCode();
            isValid = !guessRecord.contains(guess);
        }
        System.out.println(this.name + ": Calculating probabilities... Your choice must be "+ guess+"!");
        guessRecord.add(guess);
        return guess;
    }
}
