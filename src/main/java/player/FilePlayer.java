package player;

import model.SecretCode;

public class FilePlayer extends Player{
    public FilePlayer(String name, SecretCode secretCode) {
        super(name, secretCode);
    }

    @Override
    void setupCode() {

    }

    @Override
    String makeGuess() {
        return "";
    }
}
