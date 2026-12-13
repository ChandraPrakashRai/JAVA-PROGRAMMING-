import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class FileHandlingDemo {
    public static void main(String[] args) {
        Path file = Path.of("notes.txt");
        try {
            Files.writeString(file, "Java file handling example\n",
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            Files.writeString(file, "This line was appended.\n",
                    StandardOpenOption.APPEND);

            String content = Files.readString(file);
            System.out.println("File content:");
            System.out.print(content);
        } catch (IOException exception) {
            System.err.println("Could not process file: " + exception.getMessage());
        }
    }
}
