import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;

public class AnimalTreeTest {

    // check both trees have 100 leaves and every animal can be found
    @Test
    public void testTreeConstructionAndLeafCount() throws IOException {
        List<Animal> animals = TreeLoader.loadAnimals("animals.csv");
        List<String> questions = TreeLoader.loadQuestions("animals.csv");
        assertEquals(100, animals.size());

        for (AnimalTree tree : List.of(new AnimalTree(animals, questions),
                new AlternateAnimalTree(animals, questions))) {
            assertNotNull(tree.getRoot());
            assertEquals(animals.size(), tree.getAnimalCount());
            for (Animal animal : animals) {
                // Follow the animal's own answers down to a leaf.
                Node node = tree.getRoot();
                while (!node.isLeaf()) {
                    int index = questions.indexOf(node.getQuestion());
                    node = animal.getFeature(index) == 1 ? node.getLeft() : node.getRight();
                }
                assertEquals(animal.getName(), node.getAnimal().getName());
            }
        }
    }
}
