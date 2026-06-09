import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class DirectoryOpsMain {
    public static void main(String[] args) {

        // Verzeichnis für Datei. Aktueller Projektordner als Basis "./logs/06"
        Path logDir = Path.of("logs", "06");
        try {
            // Erzeuge das Verzeichnis und alle Zwischenordner, falls sie noch nicht existieren
            // Falls das Verzeichnis bereits existiert, passiert nichts.
            Files.createDirectories(logDir);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Pfad zur Logdatei (innerhalb des erstellten Verzeichnisses)
        Path logFile = logDir.resolve("log.txt");

        // Zielpfad für kopierte Datei
        Path copyFile = logDir.resolve("copy.txt");

        // Zielpfad für verschobene Datei
        Path moveFile = Path.of("./log.txt");

        // Zielpfad für umbenannte Datei
        Path renameFile = logDir.resolve("newFilename.txt");

        try {
            // Datei schreiben
            Files.writeString(logFile, "Testausgabe");

            // Datei kopieren
            Files.copy(logFile, copyFile);

            // Datei verschieben
            Files.move(logFile, moveFile);

            // Datei umbenennen (ebenfalls move!)
            Files.move(copyFile, renameFile);

            Files.deleteIfExists(logFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
