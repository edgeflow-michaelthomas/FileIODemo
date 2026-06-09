import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileIODemoMain {
    public static void main(String[] args) {

        // Festlegen der zu lesenden Datei
        Path path = Path.of("test.txt");

        // Öffnen der Datei mit try-with-resources.
        // BufferedReader wird hierdurch beim Verlassen des try-catch-Blocks automatisch garantiert geschlossen,
        // auch wenn eine Exception auftritt!
        try (BufferedReader bufferedReader = Files.newBufferedReader(path)) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
