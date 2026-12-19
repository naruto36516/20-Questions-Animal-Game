import java.util.List;

/** Alternate strategy: take the first question, in file order, that splits the group. */
public class AlternateAnimalTree extends AnimalTree {

    public AlternateAnimalTree(List<Animal> animals, List<String> questions) {
        super(animals, questions);
    }

    @Override
    protected int getBestQuestion(List<Animal> animals) {
        // go through the questions in order and use the first one
        // that puts at least one animal on each side
        int featureCount = animals.isEmpty() ? 0 : animals.get(0).getFeatures().length;
        for (int i = 0; i < featureCount; i++) {
            int yes = 0;
            for (Animal animal : animals) {
                yes += animal.getFeature(i);
            }
            if (yes > 0 && yes < animals.size()) {
                return i;
            }
        }
        return -1;
    }
}
