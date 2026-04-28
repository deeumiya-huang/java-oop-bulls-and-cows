package player;

import model.SecretCode;

public class FilePlayer extends Player{
    public FilePlayer(String name, SecretCode secretCode) {
        super(name, secretCode);
    }


    @Override
    String makeGuess() {
        return "";
    }
}
