package player;

import model.SecretCode;

public class MediumAI extends AiPlayer{
    public MediumAI(String name, SecretCode secretCode) {
        super(name, secretCode);
    }

    @Override
    String makeGuess() {
        return "";
    }
}
