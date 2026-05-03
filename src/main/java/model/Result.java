package model;

import java.util.Objects;
/* Or we can use record class for those class just used to store info,
 * it will automatically set up the constructor, getter, equals( according to the parameters we gave), hashCode and toString.
 * But remember the getter's function name will become parameter's name.
 * (ex. public record Result (int bulls, int cows){})
 * The getter methods would be bulls() and cows().
*/
public class Result {
    private final String guess;
    private final int bulls;
    private final int cows;

    public Result(String guess, int bulls, int cows) {
        this.guess = guess;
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

    public String getGuess() {
        return guess;
    }

    @Override
    public int hashCode() {
        return Objects.hash(bulls, cows); //if we need to use HashSet or HashMap in the future, equal obj will have same hash code.
    }
}
