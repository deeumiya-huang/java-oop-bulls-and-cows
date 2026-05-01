package player;

import model.SecretCode;

import java.io.IOException;

public abstract class Player implements AutoCloseable {
    protected String name;
    private SecretCode secretCode; // private would be better if we need to modify it in the future, we don't need to modify all the subclass who call this variable.
    public boolean guessCorrect = false; // TODO:how to decide private, protected, public

    public Player(String name) {
        this.name = name;
    }

    protected boolean setSecretCode(String code) {
        if (SecretCode.isValid(code)) {
            this.secretCode = new SecretCode(code);
            return true;
        } else {
            return false;
        }
    }
    public abstract void setupCode();
    public abstract String makeGuess();

    public String getName() {
        return name;
    }

    public SecretCode getSecretCode() {
        return secretCode;
    }

    @Override
    public void close() throws IOException { //TODO: should I throw IOException in parent class or just throw in filePlayer?
        // default: do nothing
    }
}
