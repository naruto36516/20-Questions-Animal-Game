import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

public class AnimalTreeUpdateTest {

    // teach the tree a cat and make sure it ends up in the right spot
    @Test
    public void testLearnAndReachNewAnimal() {
        AnimalTree tree = new AnimalTree(
                List.of(new Animal("Dog", new int[] {1}), new Animal("Eagle", new int[] {0})),
                List.of("Mammal?"));
        Node wrong = tree.getRoot().getLeft(); // the "Dog" guess

        tree.updateTree(wrong, "Does it meow?", new Animal("Cat", new int[] {1}), true);

        Node mammals = tree.getRoot().getLeft();
        assertEquals("Does it meow?", mammals.getQuestion());
        assertEquals("Cat", mammals.getLeft().getAnimal().getName());
        assertEquals("Dog", mammals.getRight().getAnimal().getName());
        assertEquals(3, tree.getAnimalCount());
    }
}
