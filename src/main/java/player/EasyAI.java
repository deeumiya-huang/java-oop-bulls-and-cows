package player;

import model.SecretCode;

import static model.SecretCode.generateRandomCode;

public class EasyAI extends AiPlayer{
    public EasyAI(String name) {
        super(name);
    }

    @Override
    public String makeGuess() {
        String guess = generateRandomCode(); //TODO: import or add class name before function is better?
        System.out.println(this.name + ": I think your secret code is " + guess + "... or maybe it's a potato!\uD83E\uDD54");
        return guess;
    }
}
