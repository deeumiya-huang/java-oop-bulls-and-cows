package player;

import model.SecretCode;
import util.InputHandler;

public class HumanPlayer extends Player{
    public HumanPlayer(String name) {
        super(name);
    }

    @Override
    public void setupCode() {
        boolean setupSuccess = false;
        while (!setupSuccess) {
            System.out.println("Choose your secret, " + this.name + " : ");
            String input = InputHandler.nextLine();
            setupSuccess = this.setSecretCode(input);
            if (!setupSuccess) {
                System.out.println("you choose an invalid secret code! try again: ");
            }
        }
    }


    @Override
    public String makeGuess() {
        while (true) {
            System.out.println("What's your guess? " + this.name + " :");
            String guess = InputHandler.nextLine();
            if (SecretCode.isValid(guess)) {
                return guess;
            }
            System.out.println("You choose an invalid code! try again!");
        }
    }

    @Override
    public void getVictoryMessage(Player loser) {
        System.out.println("And the winner is..." + name + "! " + loser.getName() + ", would you like a tissue for those salty tears?");

    }

    @Override
    public void getDefeatMessage(Player winner) {
        System.out.println("And the winner is..." + winner.getName() + "! " + name + ", would you like a tissue for those salty tears?");

    }

    @Override
    public void getDrawMessage(Player opponent) {
        System.out.println("A tie? That’s just a fancy way of saying you both need a rematch.");
    }
}
