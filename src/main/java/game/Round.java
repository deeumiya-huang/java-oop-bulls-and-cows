package game;

import model.Result;
import model.SecretCode;
import player.Player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Round {
    private final Game game;
    protected final int roundNumber;
    protected Result result;
    public Round(Game game, int roundNumber) {
        this.game = game;
        this.roundNumber = roundNumber;
    }

    protected List<String> getPlayerGuessAndReturnResult(Player player, SecretCode target) {
        List<String> history = new ArrayList<>();
        String playerGuess = player.makeGuess(); // return a valid guess
        String playerGuessString = player.getName() + " makes a guess: " + playerGuess;
        System.out.println(playerGuessString);
        history.add(playerGuessString);
        Result playerResult = SecretCode.compare(playerGuess, target);
        String playerResultString = playerResult.toString();
        System.out.println(playerResultString);
        history.add(playerResultString);
        if (playerResult.isFullMatch()) {
            String playerWinString = "Lucky guess! " + player.getName() + " found the secret!";
            System.out.println(playerWinString);
            history.add(playerWinString);
            player.guessCorrect = true;
        }
        return history;
    }
}
