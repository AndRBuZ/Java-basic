import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileHandler {
    private static final Path path = Paths.get("./file.txt");

    public static void readFile() throws MyException {
        try {
            String line = Files.readString(path, StandardCharsets.UTF_8);
            System.out.println(line);
        } catch (IOException e) {
            throw new MyException("Error reading from file: " + e.getClass().getSimpleName(), e);
        }
    }

    public static void writeFile(String input) throws MyException {
        try {
            Files.writeString(path, input, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new MyException("Error writing to file: " + e.getClass().getSimpleName(), e);
        }
    }
}
