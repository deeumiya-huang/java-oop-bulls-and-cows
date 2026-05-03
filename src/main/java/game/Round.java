package game;

import model.Result;
import model.SecretCode;
import player.Player;

import java.util.ArrayList;
import java.util.List;

public class Round {
    protected final int roundNumber;
    private final List<String> history = new ArrayList<>();
    public Round(int roundNumber) {
        this.roundNumber = roundNumber;
    }

    public List<String> execute(Player player1, Player player2) {
        getPlayerGuessAndResult(player1, player2.getSecretCode());
        getPlayerGuessAndResult(player2, player1.getSecretCode());
        return history;
    }

    protected void getPlayerGuessAndResult(Player player, SecretCode target) {
        String playerGuess = player.makeGuess(); // return a valid guess
        String playerGuessString = player.getName() + " makes a guess: " + playerGuess;
        System.out.println(playerGuessString);
        history.add(playerGuessString);

        Result playerResult = SecretCode.compare(playerGuess, target.toString());
        String playerResultString = playerResult.toString();
        System.out.println(playerResultString);
        history.add(playerResultString);

        player.getFeedback(playerResult);

        if (playerResult.isFullMatch()) {
            String playerWinString = "Lucky guess! " + player.getName() + " found the secret!";
            System.out.println(playerWinString);
            history.add(playerWinString);
            player.setGuessCorrect(true);
        }
    }


}
