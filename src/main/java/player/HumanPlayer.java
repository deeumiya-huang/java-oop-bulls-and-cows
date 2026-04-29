package player;

import model.SecretCode;
import util.InputHandler;

public class HumanPlayer extends Player{
    public HumanPlayer(String name) {
        super(name);
    }


    @Override
    public String makeGuess() {
        while (true) {
            System.out.println("What's your guess?");
            String guess = InputHandler.nextLine();
            if (SecretCode.isValid(guess)) {
                return guess;
            }
        }
    }
}
