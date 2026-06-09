import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GsonFileMain {
    public static void main(String[] args) {

        // Erzeugen von Testdaten
        Address a1 = new Address("Hauptstraße", "Hamburg");
        Address a2 = new Address("Badstraße", "Berlin");

        Person p = new Person("Hans", 25, "hans@yahoo.com", a1);
        Person p2 = new Person("Paul", 54, "paul@gmx.com", a2);

        // Speichern der Personen in (Array-) Liste
        List<Person> people = new ArrayList<>();
        people.add(p);
        people.add(p2);

        // Speichern der Liste in Json-Datei
        savePeople(people);

        // Laden der Personenliste aus der Json-Datei und anschließende Ausgabe
        List<Person> people2 = loadPeople();
        System.out.println(people2);

    }

    public static void savePeople(List<Person> people) {
        // Erstellen eines Gson-Serializers mit Pretty-Printing (Einrücken und Zeilenumbrüche)
        GsonBuilder  gsonBuilder = new GsonBuilder();
        gsonBuilder.setPrettyPrinting();
        Gson gson = gsonBuilder.create();

        // Festlegen der Json-Datei
        Path jsonPath = Path.of("persons.json");
        try {
            // Umwandeln der Liste in Json-String
            String jsonString = gson.toJson(people);

            // Speichern des Strings in Datei
            Files.writeString(jsonPath, jsonString);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<Person> loadPeople() {
        // Festlegen der zu lesenden Json-Datei
        Path jsonPath = Path.of("persons.json");

        // Erstellen des "Json-Objekt" Konverters (Serializer/DeSerializer)
        Gson gson = new Gson();

        try {
            // Lesen des Json-Strings aus der Datei
            String jsonString = Files.readString(jsonPath);

            // Umwandeln der Json-Daten in Array von Personen
            Person[] array = gson.fromJson(jsonString, Person[].class);

            // Array als Liste zurückgeben
            return Arrays.asList(array);

        } catch (IOException e){
            e.printStackTrace();
        }

        // Im Fehlerfall wird der try-Block abgebrochen und das Return-Statement übersprungen
        // In diesem Fall wird null zurückgegeben
        return null;
    }
}
