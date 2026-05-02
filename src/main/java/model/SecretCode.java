package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class SecretCode {
    private final String value;

    public SecretCode(String value) {
        this.value = value;
    }

    public static boolean isValid(String code) {
        if (code == null || code.length() != 4) { return false;}

        boolean[] seen = new boolean[10]; // default is false!
        for (char c : code.toCharArray()) {
            if (c < '0' || c > '9') { return false;}
            int index = c - '0';
            if(seen[index]) { return false;}
            seen[index] = true;
        }
        return true;
    }

    public static String generateRandomCode() {
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            numbers.add(i);
        }
        Collections.shuffle(numbers);
        return numbers.stream()
                .limit(4)
                .map(String::valueOf)
                .collect(Collectors.joining());
    }
    //TODO: is that good that compare two different type? if not, change which one?
    public static Result compare(String guess, String secretCode) {
        int bulls = 0;
        int cows = 0;

        int[] count = new int[10];
        for (int i = 0; i < guess.length(); i++) {
            char g = guess.charAt(i);
            char c = secretCode.charAt(i);

            if (g == c) {
                bulls++;
            } else {
                if (count[g - '0'] < 0) {
                    cows++;
                }
                if (count[c - '0'] > 0) { cows++; }
                count[g - '0']++;
                count[c - '0']--;
            }
        }
        return new Result(bulls, cows);
    }

    @Override
    public String toString() {
        return value;
    }
}
