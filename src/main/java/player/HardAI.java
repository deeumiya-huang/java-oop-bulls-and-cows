package player;

import model.Result;
import model.SecretCode;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class HardAI extends AiPlayer{
    private int guessCount = 1;
    private String guessRecord;
    private Result lastResultRecord;
    private int candidateAmount = 10 * 9 * 8 * 7;// Initialize with a predefined capacity to avoid frequent resizing and memory copying.
    private final List<String> candidates = new ArrayList<>(candidateAmount); // TODO: better way?
    public HardAI(String name) { //TODO: does it good to pass player1 as a parameter of constructor?
        super(name);
    }

    @Override
    public String makeGuess() {
        String guess;
        if (guessCount == 1) {
            guess = SecretCode.generateRandomCode();
            initialCandidates(); // initial candidate in first guess.
        } else {
            candidates.removeIf(candidate -> !hasSameResult(candidate));
            candidateAmount = candidates.size();
            guess = generateRandomGuessFromCandidates(candidateAmount);
        }

        guessCount++;
        System.out.println("I've simulated 10 million realities, and you lose in all of them. Your code is "+ guess + "!");
        return guess;
    }

    // filter candidates by feedback result from game
    @Override
    public void getFeedback(Result playerResult) {
        guessRecord = playerResult.getGuess();
        lastResultRecord = playerResult;
        candidates.removeIf(candidate -> !hasSameResult(candidate));
        candidateAmount = candidates.size();
    }

    private String generateRandomGuessFromCandidates(int candidateAmount) {
        Random random = new Random();
        int index = random.nextInt(candidateAmount);
        return candidates.get(index);
    }

    private boolean hasSameResult(String candidate) {
        Result result = SecretCode.compare(candidate, guessRecord);
        return result.equals(lastResultRecord);
    }

    private void initialCandidates() {
        for (int i = 123; i < 9876; i++) {
            String candidate;
            if (i < 999) {
                candidate = "0" + i;
            } else {
                candidate = Integer.toString(i);
            }
            if (SecretCode.isValid(candidate)) {
                candidates.add(candidate);
            }
        }
    }
}
