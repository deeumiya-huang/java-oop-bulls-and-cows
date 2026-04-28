package player;

import model.SecretCode;

public abstract class Player {
    private String name;
    private SecretCode secretCode;

    public Player(String name) {
        this.name = name;
    }

    abstract void setupCode();
    abstract String makeGuess();

    public String getName() {
        return name;
    }

    public SecretCode getSecretCode() {
        return secretCode;
    }

}
