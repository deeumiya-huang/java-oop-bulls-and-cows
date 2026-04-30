package player;

import static model.SecretCode.generateRandomCode;

public abstract class AiPlayer extends Player{

    public AiPlayer(String name) {
        super(name);
    }

    public void generateAndSetRandomCode() {
        String randomCode = generateRandomCode();
        this.setupCode(randomCode);
        System.out.println(this.getName() + " has chosen its secret already.");
    }


}
