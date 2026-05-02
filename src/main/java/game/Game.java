package game;

import model.SecretCode;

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
    private final List<String> history = new ArrayList<>(List.of("--Bulls & Cows game result--")); // prevent someone modify history to other content accidentally.

    public Game(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
    }

    public void start() {
        player1.setupCode();
        player2.setupCode();
        logPlayerSecretCode();

        for (int i = 0; i < MAX_ROUND; i++) {
            Round round = new Round(current_round);
            displayAndLogRoundStartMessage();
            List<String> roundHistory = round.execute(player1, player2);
            history.addAll(roundHistory);

            if (checkAnyoneGuessCorrectOrMaxRound()) {
                break;
            }
            current_round++;
        }

        askPlayerSaveResult();
    }

    private boolean checkAnyoneGuessCorrectOrMaxRound() {
        if (player1.isGuessCorrect() && player2.isGuessCorrect()) {
            gameStatus = GameStatus.DRAW;
        } else if (player1.isGuessCorrect()) {
            gameStatus = GameStatus.WIN;
        } else if (player2.isGuessCorrect()) {
            gameStatus = GameStatus.LOSE;
        } else if (current_round == MAX_ROUND) {
            gameStatus = GameStatus.END;
        } else {
            return false;
        }

        logGameConclusion();
        displayFlavorMessage();
        return true;
    }

    private void displayFlavorMessage() {
        if (gameStatus == GameStatus.WIN) {
            player2.getDefeatMessage(player1);
        } else if (gameStatus == GameStatus.LOSE) {
            player2.getVictoryMessage(player1);
        } else if (gameStatus == GameStatus.DRAW) {
            player2.getDrawMessage(player1);
        } else if (gameStatus == GameStatus.END) {
            displaySecretCode();
        }
    }

    private void displaySecretCode() {
        System.out.println("No one wins the game!");
        System.out.println("The secret remains hidden... You've run out of chance!");
        System.out.println("The secret code were: ");
        System.out.println(player1.getName() + ": " + player1.getSecretCode().toString());
        System.out.println(player2.getName() + ": " + player2.getSecretCode().toString());
    }

    private void logGameConclusion() {
        Player winner = null;
        if (gameStatus == GameStatus.WIN){
            winner = player1;
        } else if (gameStatus == GameStatus.LOSE) {
            winner = player2;
        }
        String resultMessage;
        if (gameStatus == GameStatus.DRAW || gameStatus == GameStatus.END) {
            resultMessage = "Draw! No one wins!";
        } else{
            resultMessage = (winner != null)? (winner.getName() + " wins!"): "Unknown wins!";
        }
        String finishMessage = "The game finish in Round " + current_round + ".";

        history.add("");
        history.add(resultMessage);
        history.add(finishMessage);
        System.out.println(finishMessage);
    }

    private void logPlayerSecretCode() {
        SecretCode player1SecretCode = player1.getSecretCode();
        history.add(player1.getName()+ " secret code: " + player1SecretCode.toString());
        SecretCode player2SecretCode = player2.getSecretCode();
        history.add(player2.getName()+ " secret code: " + player2SecretCode.toString());
    }

    private void displayAndLogRoundStartMessage() {
        String separatorLine = "----------------";
        history.add(separatorLine);
        String roundStartString = "Round " + current_round + ":";
        history.add(roundStartString);
        System.out.println(roundStartString);
    }

    private void askPlayerSaveResult() {
        System.out.println("Do you want to save the result in a file?(enter 'y' if you want): ");
        String input = InputHandler.nextLine();
        if (input.equalsIgnoreCase("Y") || input.equalsIgnoreCase("yes")) {
            boolean isValidFile = false;
            String fileName = "";
            while(!isValidFile){
                System.out.println("Give me a file name that you want to record in: ");
                fileName = InputHandler.nextLine();
                isValidFile = isValidFileName(fileName);
                if (!isValidFile) {
                    System.out.println("Invalid file name!");
                }
            }
            String newFileName = normalizeFileName(fileName);

            FileLogger logger = new FileLogger(newFileName);
            if (logger.writeAll(history)) {
                System.out.println("Successfully saved your battle record!");
            } else {
                System.out.println("Oops! Something went wrong while saving. Please check your folder permissions.");
            }
        }
    }

    private String normalizeFileName(String fileName) {
        if (!fileName.toLowerCase().endsWith(".txt") && !fileName.toLowerCase().endsWith(".csv")) {
            fileName += ".txt";
        }
        return fileName.toLowerCase();
    }
    //TODO: use java packages?
    private boolean isValidFileName(String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) return false;
        if (fileName.length() > 200) return false;
        return fileName.matches("[^\\\\/:*?\"<>|]+");
    }


}