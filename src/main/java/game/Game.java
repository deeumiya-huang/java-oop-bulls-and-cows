package game;

import model.SecretCode;
import player.AiPlayer;
import player.HumanPlayer;
import player.Player;
import util.FileLogger;
import util.InputHandler;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private final Player player1;
    private final Player player2;
    private int current_round = 1;
    private final int MAX_ROUND = 7;
    protected GameStatus gameStatus = GameStatus.IN_PROGRESS; // default value when newing a game.
    private final FileLogger logger = new FileLogger();
    private final List<String> history = new ArrayList<>(List.of("--Bulls & Cows game result--")); // prevent someone modify history to other content accidentally.

    public Game(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
    }

    public void start() {
        getPlayerSetupCode(player1);
        getPlayerSetupCode(player2);

        SecretCode player1SecretCode = player1.getSecretCode();
        SecretCode player2SecretCode = player2.getSecretCode();
        //TODO: should I put this loop in Round.start()? is it clear enough? if it is, the Round class only use to put specific function?
        for (int i = 0; i < MAX_ROUND; i++) {
            Round round = new Round(this, current_round); //TODO: consider delete this(game) or not.

            String separatorLine = "----------------";
            history.add(separatorLine);
            String roundStartString = "Round " + current_round + ":";
            history.add(roundStartString);
            System.out.println(roundStartString);

            List<String> roundPlayer1ResultHistory = round.getPlayerGuessAndReturnResult(player1, player2SecretCode);
            history.addAll(roundPlayer1ResultHistory);
            List<String> roundPlayer2ResultHistory = round.getPlayerGuessAndReturnResult(player2, player1SecretCode);
            history.addAll(roundPlayer2ResultHistory);

            checkAnyoneGuessCorrect(current_round); // change the gameStatus in this function.
            if (gameStatus == GameStatus.WIN || gameStatus == GameStatus.DRAW || gameStatus == GameStatus.LOSE) {
                break;
            }
            current_round++;
        }
        gameOverWithoutWinner();
        System.out.println(history);

    }

    private void gameOverWithoutWinner() {
        gameStatus = GameStatus.DRAW;
        System.out.println("The secret remains hidden... You've run out of chance!");
        System.out.println("The secret code were: ");
        System.out.println(player1.getName() + ": " + player1.getSecretCode().toString());
        System.out.println(player2.getName() + ": " + player2.getSecretCode().toString());
        history.add("");
        history.add("Draw! No one wins the game!");
    }

    private void checkAnyoneGuessCorrect(int current_round) {
        String finishRoundString = "The game finish in Round " + current_round + ".";
        if (player1.guessCorrect && player2.guessCorrect) {
            gameStatus = GameStatus.DRAW;
            history.add("");
            history.add("Draw! No one wins the game!");
            history.add(finishRoundString);
            System.out.println(finishRoundString);
            if (player2 instanceof AiPlayer) {
                System.out.println("A perfect stalemate. Great minds (and circuits) think alike!");
            } else {
                System.out.println("A tie? That’s just a fancy way of saying you both need a rematch.");
            }

        } else if (player1.guessCorrect) {
            gameStatus = GameStatus.WIN;
            history.add("");
            history.add("player1 " + player1.getName() + "wins!");
            history.add(finishRoundString);
            System.out.println(finishRoundString);
            if (player2 instanceof AiPlayer) {
                System.out.println("Wait, " + player1.getName() + "actually won? Let me check my code... Oh, I see the problem.");
                System.out.println("Enjoy this victory, human—it won't happen again.");
            } else {
                System.out.println("And the winner is..." + player1.getName() + "! " + player2.getName() + ", would you like a tissue for those salty tears?");
            }
        } else if (player2.guessCorrect) {
            gameStatus = GameStatus.LOSE;
            history.add("");
            history.add("player2 " + player2.getName() + "wins!");
            history.add(finishRoundString);
            System.out.println(finishRoundString);
            if (player2 instanceof AiPlayer) {
                System.out.println("Victory is the only logical outcome. Better luck next time, biological lifeform.");
                System.out.println("See you next time, " + player1.getName());
            } else {
                System.out.println("And the winner is..." + player2.getName() + "! " + player1.getName() + ", would you like a tissue for those salty tears?");
            }
        }
    }

    private void getPlayerSetupCode(Player player) {
        if (player instanceof AiPlayer) {
            ((AiPlayer) player).generateAndSetRandomCode();
        } else if (player instanceof HumanPlayer) {
            boolean setupSuccess = false;
            while (!setupSuccess) {
                System.out.println("Choose your secret, " + player.getName() + " : ");
                String input = InputHandler.nextLine();
                setupSuccess = player.setupCode(input);
                if (!setupSuccess) {
                    System.out.println("you choose an invalid secret code! try again: ");
                }
            }
        } else { //TODO add fileplayer here}

        }
        SecretCode playerSecretCode = player.getSecretCode();
        history.add(player.getName()+ " secret code: " + playerSecretCode.toString());
    }
}