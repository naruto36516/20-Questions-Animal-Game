/** One animal from the dataset: a name and its binary feature values. */
public class Animal {
    private String name;
    private int[] features;

    // clone the array so it cannot be changed from outside
    public Animal(String name, int[] features) {
        this.name = name;
        this.features = features.clone();
    }

    public String getName() {
        return name;
    }

    // returns 1 for yes and 0 for no
    public int getFeature(int index) {
        return features[index];
    }

    public int[] getFeatures() {
        return features.clone();
    }
}