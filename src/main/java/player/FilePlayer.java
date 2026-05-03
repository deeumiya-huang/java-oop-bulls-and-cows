package player;

import model.SecretCode;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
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
    public void close() {
        if (reader != null) {
            try {
                reader.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            reader = null;
        }
    }

    @Override
    public void setupCode() {
        while (true) {
            String line;
            try {
                line = getNextLine();
            } catch (IOException e) {
                line = null;
            } // if file can't read^ or file read to the end but can't find valid code, then generate random code to set secret code.
            if (line == null){
                line = SecretCode.generateRandomCode();
            }
            if (setSecretCode(line)){
                System.out.println(name + " has chosen its secret already!");
                break;
            }
        }
    }

    @Override
    public String makeGuess() {
        while (true) {
            String line;
            try {
                line = getNextLine();
            } catch (IOException e) {
                line = null;
            }
            if (line == null){
                line = SecretCode.generateRandomCode();
            }
            if (SecretCode.isValid(line)){
                System.out.println("Extracting old memories... I'll bet my corrupted sectors on this number: " + line +"!");
                return line;
            }
        }
    }

    @Override
    public void getVictoryMessage(Player player1) {
        System.out.println("It seems my 'corrupted' sectors were still working!");
    }

    @Override
    public void getDefeatMessage(Player player1) {
        System.out.println("System Failure... My memory fragments couldn't hold the sequence. Initiating self-deletion in 3... 2... 1... 📉");
    }

    @Override
    public void getDrawMessage(Player player1) {
        System.out.println("Total deadlock. My old data matches your current moves exactly. It's like looking in a mirror from 2010.");
    }
}
