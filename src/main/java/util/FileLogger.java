package util;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class FileLogger {
    private final String fileName;
    public FileLogger(String fileName) {
        this.fileName = fileName;
    }

    public void writeAll(List<String> history) {
        Path parent = Path.of("io_files/");
        Path filePath = parent.resolve(fileName);
        try(PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter(filePath.toFile())))) {
            for (String string : history) {
                writer.println(string);
            }
        } catch (IOException e) {
//            throw new RuntimeException(e); //TODO: what we usually do here?
            e.printStackTrace();
        }
    }
}

