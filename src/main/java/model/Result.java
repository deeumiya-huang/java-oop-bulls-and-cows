package model;

import java.util.Objects;

public class Result {
    private final int bulls;
    private final int cows;

    public Result(int bulls, int cows) {
        this.bulls = bulls;
        this.cows = cows;
    }

    public boolean isFullMatch() {
        return bulls == 4;
    }
    @Override
    public String toString() {
        return "Result: bulls=" + bulls + ", cows=" + cows;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Result other) {
            return this.bulls == other.bulls && this.cows == other.cows;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(bulls, cows); //if we need to use HashSet or HashMap in the future, equal obj will have same hash code.
    }
}
