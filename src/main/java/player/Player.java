package player;

import model.SecretCode;

import java.io.IOException;

public abstract class Player implements AutoCloseable {
    protected String name;
    private SecretCode secretCode; // private would be better if we need to modify it in the future, we don't need to modify all the subclass who call this variable.
    private boolean guessCorrect = false;

    public Player(String name) {
        this.name = name;
    }

    // this method is called by subclass when they want to set their private SecretCode, and it will check if the code is valid before setting
    protected boolean setSecretCode(String code) {
        if (SecretCode.isValid(code)) {
            this.secretCode = new SecretCode(code);
            return true;
        } else {
            return false;
        }
    }

    // subclass will override this method because they all have different setting way.
    public abstract void setupCode();
    public abstract String makeGuess();

    public String getName() {
        return name;
    }

    public SecretCode getSecretCode() {
        return secretCode;
    }

    @Override
    public void close() throws IOException { //TODO: should I throw IOException in parent class or just throw in filePlayer and change it to runtime Exception?
        // default: do nothing
    }

    public abstract void getVictoryMessage(Player player1);
    public abstract void getDefeatMessage(Player player1);
    public abstract void getDrawMessage(Player player1);

    public boolean isGuessCorrect() {
        return guessCorrect;
    }

    public void setGuessCorrect(boolean guessCorrect) {
        this.guessCorrect = guessCorrect;
    }

    public void getFeedback(Result playerResult) {
        // noop, most players don't need this
    }
}
