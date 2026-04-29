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
    protected GameStatus gameStatus = GameStatus.IN_PROGRESS; // default value when newing a game
    private final FileLogger logger = new FileLogger();
    private List<String> history = new ArrayList<>();

    public Game(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
    }

    public void start() {
        getPlayerSetupCode(player1);
        getPlayerSetupCode(player2);

        SecretCode player1SecretCode = player1.getSecretCode();
        SecretCode player2SecretCode = player2.getSecretCode();
        //TODO: should I put this loop in Round.loop()?
        for (int i = 0; i < MAX_ROUND; i++) {
            Round round = new Round(this, current_round); //TODO: consider delete this or not.
            current_round++;
            List<String> roundPlayer1ResultHistory = round.getPlayerGuessAndReturnResult(player1, player2SecretCode);
            history.addAll(roundPlayer1ResultHistory);
            List<String> roundPlayer2ResultHistory = round.getPlayerGuessAndReturnResult(player2, player1SecretCode);
            history.addAll(roundPlayer2ResultHistory);
            checkAnyoneGuessCorrect(); //TODO: change game status to only in-progress, end? Do I have to separate win and draw?
            if (gameStatus == GameStatus.WIN || gameStatus == GameStatus.DRAW) {
                System.out.println("Game Over!");
                break;
            }
        }

    }

    private void checkAnyoneGuessCorrect() {
        if (player1.guessCorrect && player2.guessCorrect) {
            gameStatus = GameStatus.DRAW;
            history.add("Draw!");
            if (player2 instanceof AiPlayer) {
                System.out.println("A perfect stalemate. Great minds (and circuits) think alike!");
            } else {
                System.out.println("A tie? That’s just a fancy way of saying you both need a rematch.");
            }

        } else if (player1.guessCorrect) {
            gameStatus = GameStatus.WIN;
            history.add("player1 " + player1.getName() + "wins!");
            if (player2 instanceof AiPlayer) {
                System.out.println("Wait, " + player1.getName() + "actually won? Let me check my code... Oh, I see the problem.");
                System.out.println("Enjoy this victory, human—it won't happen again.");
            } else {
                System.out.println("And the winner is..." + player1.getName() + "! " + player2.getName() + ", would you like a tissue for those salty tears?");
            }
        } else if (player2.guessCorrect) {
            gameStatus = GameStatus.WIN;
            history.add("player2 " + player2.getName() + "wins!");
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
            }
            return;
        } else { //TODO add fileplayer here}

        }
    }
}