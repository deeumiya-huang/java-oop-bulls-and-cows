package player;

import model.SecretCode;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FilePlayer extends Player{
    private final BufferedReader reader;
    public FilePlayer(String name, Path filePath) throws IOException {
        super(name);
        this.reader = Files.newBufferedReader(filePath); //TODO: how to use try-with resource to readline in different function?
    }

    public void findSecretCodeInFileAndSetup() throws IOException {
        while (true) {
            String line = reader.readLine();
            if (setupCode(line)){
                System.out.println(name + " has chosen its secret already!");
                break;
            }
        }
    }

    public void close() throws IOException {
        reader.close(); //TODO: close it at where?
    }

    @Override
    public String makeGuess() {
        while (true) {
            String line = null; //TODO:
            try {
                line = reader.readLine();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            if (SecretCode.isValid(line)){
                System.out.println("Extracting old memories... I'll bet my corrupted sectors on this number: " + line +"!");
                return line;
            }
        }
    }
}
