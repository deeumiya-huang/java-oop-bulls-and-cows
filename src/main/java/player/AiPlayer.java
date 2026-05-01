package player;

import static model.SecretCode.generateRandomCode;

public abstract class AiPlayer extends Player{

    public AiPlayer(String name) {
        super(name);
    }

    @Override
    public void setupCode() {
        String randomCode = generateRandomCode();
        this.setSecretCode(randomCode);
        System.out.println(this.getName() + " has chosen its secret already.");

    }

    public void generateAndSetRandomCode() {
        }



}
