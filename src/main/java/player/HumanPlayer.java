package player;

import model.SecretCode;

public class HumanPlayer extends Player{
    public HumanPlayer(String name) {
        super(name);
    }


    @Override
    String makeGuess() {
        return "";
    }
}
