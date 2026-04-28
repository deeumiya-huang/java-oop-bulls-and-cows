import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Test {
    public void start(){
        System.out.println(generateSecretCode());
    }
    public static void main(String[] args) {
        new Test().start();
    }
    private String generateSecretCode() {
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
}
