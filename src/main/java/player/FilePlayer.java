package player;

import model.SecretCode;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FilePlayer extends Player{
    private BufferedReader reader;
    private final Path filePath;

    public FilePlayer(String name, Path filePath) {
        super(name);
        this.filePath = filePath;
    }

    /* Create setup function rather than put the reader in constructor directly
    *  can postpone the time to open file until we need it.
    *  So the reader will be setup (new) when getNextline function was called at the first time.
    */
    private void setupReader() throws FileNotFoundException {
        if (this.reader == null) {
            this.reader = new BufferedReader(new FileReader(filePath.toFile()));
        }
    }

    public String getNextLine() throws IOException {
        if (reader == null) {setupReader();}
        return reader.readLine();
    }
    @Override
    public void close() throws IOException {
        if (reader != null) {
            reader.close();
            reader = null;
        }
    }


    public void findSecretCodeInFileAndSetup() throws IOException {
        while (true) {
            String line = getNextLine();
            if (setupCode(line)){
                System.out.println(name + " has chosen its secret already!");
                break;
            }
        }
    }



    @Override
    public String makeGuess() {
        while (true) {
            String line = null;
            try {
                line = getNextLine();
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
