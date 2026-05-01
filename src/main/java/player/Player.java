package player;

import model.SecretCode;

import java.io.IOException;

public abstract class Player implements AutoCloseable {
    protected String name;
    private SecretCode secretCode;
    public boolean guessCorrect = false; // TODO:how to decide private, protected, public

    public Player(String name) {
        this.name = name;
    }

    //TODO: is public right? or protected? but game can't get protected function to setup code. should I refactor the repo structure?
    public boolean setupCode(String code) {
        if (SecretCode.isValid(code)) {
            this.secretCode = new SecretCode(code);
            return true;
        } else {
            return false;
        }
    }
    public abstract String makeGuess();

    public String getName() {
        return name;
    }

    public SecretCode getSecretCode() {
        return secretCode;
    }

    @Override
    public void close() throws IOException {
        // default: do nothing
    }
}
