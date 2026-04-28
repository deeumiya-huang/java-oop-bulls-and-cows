package player;

import model.SecretCode;

import static model.SecretCode.generateRandomCode;

public class EasyAI extends AiPlayer{
    public EasyAI(String name) {
        super(name);
    }

    @Override
    String makeGuess() {
        return generateRandomCode().toString();
    }
}
