package player;

import model.SecretCode;

public class FilePlayer extends Player{
    public FilePlayer(String name) {
        super(name);
    }


    @Override
    String makeGuess() {
        return "";
    }
}
