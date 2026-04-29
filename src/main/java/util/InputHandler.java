package util;

import java.util.Scanner;

public class InputHandler {
    private static final Scanner scanner = new Scanner(System.in);
    // prevent someone new an instance of this scanner.
    private InputHandler(){};

    public static String nextLine() {
        return scanner.nextLine();
    }
}
