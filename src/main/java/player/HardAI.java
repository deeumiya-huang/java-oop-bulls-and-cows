package player;

import model.SecretCode;

public class HardAI extends AiPlayer{
    public HardAI(String name) {
        super(name);
    }

    @Override
    String makeGuess() {
        return "";
    }
}
