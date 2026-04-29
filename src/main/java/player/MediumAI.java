package player;

import model.SecretCode;

public class MediumAI extends AiPlayer{
    public MediumAI(String name) {
        super(name);
    }

    @Override
    public String makeGuess() {
        return "Calculating probabilities... Your choice must be 0000!";
    }
}
