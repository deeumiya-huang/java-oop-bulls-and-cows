package player;

import model.SecretCode;

public class HumanPlayer extends Player{
    public HumanPlayer(String name) {
        super(name);
    }

    @Override
    void setupCode() {

    }

    @Override
    String makeGuess() {
        return "";
    }
}
