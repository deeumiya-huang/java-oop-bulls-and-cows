package model;

public class Result {
    private final int bulls;
    private final int cows;

    public Result(int bulls, int cows) {
        this.bulls = bulls;
        this.cows = cows;
    }

    public boolean isFullMatch() {
        return bulls == 4 && cows == 4;
    }
    @Override
    public String toString() {
        return "Result: bulls=" + bulls + ", cows=" + cows;
    }
}
