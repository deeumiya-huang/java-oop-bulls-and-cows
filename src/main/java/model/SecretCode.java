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

    @Override
    public String toString() {
        return value;
    }
}
