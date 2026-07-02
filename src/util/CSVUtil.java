package util;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Generic CSV helper methods.
 */
public final class CSVUtil {

    private CSVUtil() {}

    public static void createFileIfNotExists(String filePath) throws IOException {
        Path path = Path.of(filePath);

        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }

        if (!Files.exists(path)) {
            Files.createFile(path);
        }
    }

    public static List<String> readAllLines(String filePath) throws IOException {
        createFileIfNotExists(filePath);
        return Files.readAllLines(Path.of(filePath));
    }

    public static void writeAllLines(String filePath, List<String> lines) throws IOException {
        createFileIfNotExists(filePath);
        Files.write(Path.of(filePath), lines);
    }

    public static void appendLine(String filePath, String line) throws IOException {
        createFileIfNotExists(filePath);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            writer.write(line);
            writer.newLine();
        }
    }
}
