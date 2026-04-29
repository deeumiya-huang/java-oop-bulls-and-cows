package player;

import model.SecretCode;

public class HardAI extends AiPlayer{
    public HardAI(String name) {
        super(name);
    }

    @Override
    public String makeGuess() {
        return "I've simulated 10 million realities, and you lose in all of them. Your code is 0000!";
    }
}
