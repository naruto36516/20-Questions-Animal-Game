import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class TreeLoaderTest {
    @TempDir
    Path folder;

    // make a small fake file and check it loads correctly
    @Test
    public void testLoadAnimalsAndQuestions() throws IOException {
        Path file = folder.resolve("test.csv");
        Files.writeString(file,
                "Animal,Mammal,Bird,Fish,Reptile,Carnivore,Herbivore,Domesticated,"
                        + "Lives_in_water,Can_fly,Has_fur,Larger_than_dog,Found_in_North_America\n"
                        + "Dog,1,0,0,0,1,1,1,0,0,1,0,1\n"
                        + "Salmon,0,0,1,0,1,0,0,1,0,0,0,1\n");

        List<Animal> animals = TreeLoader.loadAnimals(file.toString());

        assertEquals(2, animals.size());
        assertEquals(12, TreeLoader.loadQuestions(file.toString()).size());
        assertEquals("Dog", animals.get(0).getName());
        assertArrayEquals(new int[] {1, 0, 0, 0, 1, 1, 1, 0, 0, 1, 0, 1},
                animals.get(0).getFeatures());
    }
}
