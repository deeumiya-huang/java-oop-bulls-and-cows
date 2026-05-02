package util;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileLogger {
    private final String fileName;

    public FileLogger(String fileName) {
        this.fileName = fileName;
    }

    public boolean writeAll(List<String> history) {
        Path parent = Path.of("io_files/output/");
        Path filePath = parent.resolve(fileName);
        // TODO: do we need two layer of try?
        try {
            // create the folder if it isn't exist.
            Files.createDirectories(parent);

            try (PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter(filePath.toFile())))) {
                for (String line : history) {
                    writer.println(line);
                }
            }
            return true;
        } catch (IOException e) {
            // just catch local because I still want game continue even it can't save log.
            // if we need to stop the whole game when logging failed, we need to modify here and pass up this exception.
            System.err.println("Logging failed: " + e);
            return false;
        }
    }
}

