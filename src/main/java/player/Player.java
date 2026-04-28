package player;

import model.SecretCode;

public abstract class Player {
    private String name;
    private SecretCode secretCode;

    public Player(String name) {
        this.name = name;
    }

    protected boolean setupCode(String code) {
        if (SecretCode.isValid(code)) {
            this.secretCode = new SecretCode(code);
            return true;
        } else {
            return false;
        }
    };
    abstract String makeGuess();

    public String getName() {
        return name;
    }

    public SecretCode getSecretCode() {
        return secretCode;
    }

}
