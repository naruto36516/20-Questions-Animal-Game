import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Reads the CSV data file. */
public class TreeLoader {

    // reads every row of the file and makes an Animal for each one
    public static List<Animal> loadAnimals(String filePath) throws IOException {
        List<Animal> animals = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(Path.of(filePath))) {
            reader.readLine(); // skip the header row
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    animals.add(parseAnimalLine(line));
                }
            }
        }
        return animals;
    }

    // uses the header row to get the 12 questions
    public static List<String> loadQuestions(String filePath) throws IOException {
        List<String> questions = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(Path.of(filePath))) {
            String header = reader.readLine();
            if (header == null) {
                throw new IOException("Data file is empty: " + filePath);
            }
            String[] columns = header.split(",");
            for (int i = 1; i < columns.length; i++) { // column 0 is the name
                String feature = columns[i].trim();
                String question = feature + "?"; // used if the column is not listed below
                // turn the column name into a question that sounds normal
                switch (feature) {
                    case "Mammal":
                        question = "Is it a mammal?";
                        break;
                    case "Bird":
                        question = "Is it a bird?";
                        break;
                    case "Fish":
                        question = "Is it a fish?";
                        break;
                    case "Reptile":
                        question = "Is it a reptile?";
                        break;
                    case "Carnivore":
                        question = "Does it eat meat?";
                        break;
                    case "Herbivore":
                        question = "Does it eat plants?";
                        break;
                    case "Domesticated":
                        question = "Is it domesticated?";
                        break;
                    case "Lives_in_water":
                        question = "Does it live in water?";
                        break;
                    case "Can_fly":
                        question = "Can it fly?";
                        break;
                    case "Has_fur":
                        question = "Does it have fur?";
                        break;
                    case "Larger_than_dog":
                        question = "Is it larger than a dog?";
                        break;
                    case "Found_in_North_America":
                        question = "Is it found in North America?";
                        break;
                }
                questions.add(question);
            }
        }
        return questions;
    }

    // splits one line: the name is first, then the 0s and 1s
    private static Animal parseAnimalLine(String line) {
        String[] parts = line.split(",");
        // every row needs a name and exactly 12 values
        if (parts.length != 13) {
            throw new IllegalArgumentException("Row does not have 12 values: " + line);
        }
        int[] features = new int[12];
        for (int i = 1; i < parts.length; i++) {
            String value = parts[i].trim();
            if (!value.equals("0") && !value.equals("1")) {
                throw new IllegalArgumentException("Values must be 0 or 1: " + line);
            }
            features[i - 1] = Integer.parseInt(value);
        }
        return new Animal(parts[0].trim(), features);
    }
}

