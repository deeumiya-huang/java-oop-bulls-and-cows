import game.Game;
import player.*;
import util.InputHandler;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class GameApp {
    public void start() {
        boolean continueToPlay = true;
        while(continueToPlay){
            List<Player> players = initPlayers();
            Player p1 = players.get(0);
            Player p2 = players.get(1);

            try (p1; p2){ // p2 might be filePlayer
                Game game = new Game(p1, p2);
                game.start();
                System.out.println("Game over!");
            } catch (Exception e) {
                e.printStackTrace();
            }
            continueToPlay = getPlayerRestartGame();
        }

    }

    private boolean getPlayerRestartGame() {
        System.out.println("Insert soul to continue. Just kidding, just type 'Yes' if wanna play again:");
        String input = InputHandler.nextLine();
        if (input.equalsIgnoreCase("Yes") || input.equalsIgnoreCase("y")) {
            return true;
        } else {
            System.out.println("Running away? I didn't know 'Quit' was your favorite move.");
            return false;
        }

    }

    private List<Player> initPlayers() {
        List<Player> players = new ArrayList<>();
        System.out.println("Hello, Human! Ready for the fight?");
        Player player1 = getPlayer1();
        players.add(player1);
        Player player2 = getPlayer2(player1);
        players.add(player2);
        return players;
    }

    private Player getPlayer1() {
        while (true) {
            System.out.println("--- SELECT PLAYER 1 ---");
            System.out.println("[1] AI: The Perfection of Code");
            System.out.println("[2] Human: A Mere Mortal");
            System.out.println("[3] Legacy: A Ghost from the Files");
            System.out.print("Enter your choice (1, 2, or 3): ");
            String choice = InputHandler.nextLine();

            switch (choice) {
                case "1": return createAiPlayer(1);
                case "2": return createHumanPlayer(1);
                case "3": return createFilePlayer(1);
                default: System.out.println("Invalid choice, human. Try again.");
            }
        }
    }

    private Player getPlayer2(Player opponent) {
        while (true) {
            System.out.println("--- SELECT PLAYER 2 ---");
            System.out.println("[1] AI: The Perfection of Code");
            System.out.println("[2] Human: A Mere Mortal");
            System.out.println("[3] Legacy: A Ghost from the Files");
            System.out.print("Enter your choice (1, 2, or 3): ");
            String choice = InputHandler.nextLine();

            switch (choice) {
                case "1": return createAiPlayer(2);
                case "2": {
                    if (opponent instanceof HumanPlayer) {
                        System.out.println("Wanna crush a fellow human? Don't be so mean! Choose another opponent!");
                        break;
                    } else {
                        return createHumanPlayer(2);
                    }
                }
                case "3": return createFilePlayer(2);
                default: System.out.println("Invalid choice, human. Try again.");
            }

        }
    }

    private Player createFilePlayer(int playerNum) {
        while (true) {
            System.out.println("What's the name of this 'Ghost' you're looking for? Enter the filename:");
            String input = InputHandler.nextLine();
            //check file valid
            Path filePath = Paths.get("io_files/input/", input);
            if (Files.exists(filePath) && Files.isRegularFile(filePath)) {
                System.out.println("Searching the archives... Ah, I remember this one.");
                return new FilePlayer("player" + playerNum +" Ghost behind txt", filePath);
            }
            System.out.println("Can't find the file, try again!");
        }
    }

    private Player createHumanPlayer(int playerNum) {
        System.out.println("Every legend starts with a name. What’s yours?");
        String playerName = InputHandler.nextLine();
        return new HumanPlayer("player" + playerNum +" " +playerName);
    }

    private Player createAiPlayer(int playerNum) {
        System.out.println("Think you can outsmart my circuits? Good luck, you'll need it.");
        while (true) {
            System.out.println("Challenger! Choose a mode:");
            System.out.println("Baby steps--1  Ready for Action--2  Legendary Status--3: ");
            String mode = InputHandler.nextLine();
            switch (mode) {
                case "1": return new EasyAI("player" + playerNum +" Glitchy Bot");
                case "2": return new MediumAI("player" + playerNum +" Binary Boss");
                case "3": return new HardAI("player" + playerNum +" Neural Nightmare");
                default: System.out.println("That's not a mode! Stop glitching.");
            }
        }
    }

    public static void main(String[] args) {
        new GameApp().start();
    }

}
