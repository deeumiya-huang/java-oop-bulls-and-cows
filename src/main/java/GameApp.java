import game.Game;
import model.SecretCode;
import player.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class GameApp {
    public void start() {
        Scanner scanner = new Scanner(System.in);
        List<Player> players = initPlayers(scanner);
        Game game = new Game(players.get(0), players.get(1));


        scanner.close();

    }

    private List<Player> initPlayers(Scanner scanner) {
        List<Player> players = new ArrayList<>();
        System.out.println("Hello, challenger! Ready for the challenge?");
        System.out.println("Every legend starts with a name. What’s yours?");
        String player1Name = scanner.nextLine();
        Player player1 = new HumanPlayer(player1Name);
        players.add(player1);
        Player player2 = getPlayer2(scanner);
        players.add(player2);
        return players;
    }

    private Player getPlayer2(Scanner scanner) {
        while (true) {
            System.out.println("Can you handle the Perfection of Code, or stick to a Mere Mortal (enter 1 or 2)?");
            String choose = scanner.nextLine();
            if (Objects.equals(choose, "1")) {
                System.out.println("Think you can outsmart my circuits? Good luck, you'll need it.");
                while (true) {
                    System.out.println("Challenger! Choose a mode.");
                    System.out.println("Baby steps--1  Ready for Action--2  Legendary Status--3: ");
                    String mode = scanner.nextLine();
                    if (Objects.equals(mode, "1")) {
                        return new EasyAI("Glitchy Bot");
                    } else if (Objects.equals(mode, "2")) {
                        return new MediumAI("Binary Boss");
                    } else if (Objects.equals(mode, "3")) {
                        return new HardAI("Neural Nightmare");
                    }
                }
            } else if (Objects.equals(choose, "2")) {
                System.out.println("Wanna crush a fellow human? Go ahead, I won't tell their mom.");
                System.out.println("A challenger approaches! Identify yourself, Challenger 2: ");
                String player2Name = scanner.nextLine();
                return new HumanPlayer(player2Name);
            }
        }
    }

    public static void main(String[] args) {
        new GameApp().start();
    }
}
