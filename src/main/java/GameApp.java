import game.Game;
import player.*;
import util.InputHandler;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

//TODO: why sometimes can't input in terminal when program running, is that normal?
public class GameApp {
    public void start() {
        boolean continueToPlay = true;
        while(continueToPlay){
            List<Player> players = initPlayers();
            Player p1 = players.get(0);
            Player p2 = players.get(1);
            //TODO: is that right?
            try (p2){ // p2 might be filePlayer
                Game game = new Game(p1, p2);
                game.start();
                System.out.println("Game over!");
            } catch (Exception e) {
                e.printStackTrace(); //TODO:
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
        System.out.println("Hello, challenger! Ready for the challenge?");
        System.out.println("Every legend starts with a name. What’s yours?");
        String player1Name = InputHandler.nextLine();
        Player player1 = new HumanPlayer(player1Name);
        players.add(player1);
        Player player2 = getPlayer2(player1);
        players.add(player2);
        return players;
    }

    private Player getPlayer2(Player player1) {
        while (true) {
            System.out.println("--- SELECT YOUR OPPONENT ---");
            System.out.println("[1] AI: The Perfection of Code");
            System.out.println("[2] Human: A Mere Mortal");
            System.out.println("[3] Legacy: A Ghost from the Files");
            System.out.print("Enter your choice (1, 2, or 3): ");
            String choice = InputHandler.nextLine();

            switch (choice) {
                case "1": return createAiPlayer(player1);
                case "2": return createHumanPlayer();
                case "3": return createFilePlayer();
                default: System.out.println("Invalid choice, human. Try again.");
            }

        }
    }

    private Player createFilePlayer() {
        while (true) {
            System.out.println("What's the name of this 'Ghost' you're looking for? Enter the filename:");
            String input = InputHandler.nextLine();
            //check file valid
            Path filePath = Paths.get("io_files/input/", input);
            if (Files.exists(filePath) && Files.isRegularFile(filePath)) {
                System.out.println("Searching the archives... Ah, I remember this one.");
                return new FilePlayer("Ghost behind txt", filePath);
            }
            System.out.println("Can't find the file, try again!");
        }
    }

    private Player createHumanPlayer() {
        System.out.println("Wanna crush a fellow human? Go ahead, I won't tell their mom.");
        System.out.println("A challenger approaches! Identify yourself, Challenger 2: ");
        String player2Name = InputHandler.nextLine();
        return new HumanPlayer(player2Name);
    }

    private Player createAiPlayer(Player player1) {
        System.out.println("Think you can outsmart my circuits? Good luck, you'll need it.");
        while (true) {
            System.out.println("Challenger! Choose a mode:");
            System.out.println("Baby steps--1  Ready for Action--2  Legendary Status--3: ");
            String mode = InputHandler.nextLine();
            switch (mode) {
                case "1": return new EasyAI("Glitchy Bot");
                case "2": return new MediumAI("Binary Boss");
                case "3": return new HardAI("Neural Nightmare", player1);
                default: System.out.println("That's not a mode! Stop glitching.");
            }
        }
    }

    public static void main(String[] args) {
        new GameApp().start();
    }

}
