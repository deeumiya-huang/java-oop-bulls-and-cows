package player;

import static model.SecretCode.generateRandomCode;

public abstract class AiPlayer extends Player{

    public AiPlayer(String name) {
        super(name);
    }

    @Override
    public void setupCode() {
        String randomCode = generateRandomCode();
        this.setSecretCode(randomCode);
        System.out.println(this.getName() + " has chosen its secret already.");

    }

    @Override
    public void getVictoryMessage(Player loser) {
        System.out.println("Victory is the only logical outcome. Better luck next time, biological lifeform.");
        System.out.println("See you next time, " + loser.getName());

    }

    @Override
    public void getDefeatMessage(Player winner) {
        System.out.println("Wait, " + winner.getName() + "actually won? Let me check my code... Oh, I see the problem.");
        System.out.println("Enjoy this victory, human—it won't happen again.");

    }

    @Override
    public void getDrawMessage(Player opponent) {
        System.out.println("A perfect stalemate. Great minds (and circuits) think alike!");
    }
}
