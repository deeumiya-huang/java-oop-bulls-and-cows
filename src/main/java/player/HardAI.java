package player;

import model.SecretCode;

public class HardAI extends AiPlayer{
    public HardAI(String name, SecretCode secretCode) {
        super(name, secretCode);
    }

    @Override
    String makeGuess() {
        return "";
    }
}
