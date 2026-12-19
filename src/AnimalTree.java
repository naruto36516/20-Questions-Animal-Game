import java.util.ArrayList;
import java.util.List;

/** Decision tree that picks the most even yes/no split at every node. */
public class AnimalTree {
    private Node root;
    private List<String> questions;

    public AnimalTree(List<Animal> animals, List<String> questions) {
        this.questions = questions;
        this.root = buildTree(animals);
    }

    // builds the tree recursively
    private Node buildTree(List<Animal> animals) {
        if (animals.size() == 1) {
            return new Node(animals.get(0)); // base case: only one animal left
        }
        int best = getBestQuestion(animals);
        if (best == -1) {
            throw new IllegalArgumentException("Cannot tell the animals apart (or there are none).");
        }
        // split the animals into a yes group and a no group
        List<Animal> yes = new ArrayList<>();
        List<Animal> no = new ArrayList<>();
        for (Animal animal : animals) {
            if (animal.getFeature(best) == 1) {
                yes.add(animal);
            } else {
                no.add(animal);
            }
        }
        // recursively build both sides
        return new Node(questions.get(best), buildTree(yes), buildTree(no));
    }

    /** Returns the index of the most even split, or -1 if nothing splits the group. */
    protected int getBestQuestion(List<Animal> animals) {
        int best = -1;
        int bestDifference = Integer.MAX_VALUE;
        int featureCount = animals.isEmpty() ? 0 : animals.get(0).getFeatures().length;
        // try every question and keep the one closest to a 50/50 split
        // a question where everyone has the same answer is skipped
        for (int i = 0; i < featureCount; i++) {
            int yes = 0;
            for (Animal animal : animals) {
                yes += animal.getFeature(i); // features are 0 or 1, so this counts the yeses
            }
            int no = animals.size() - yes;
            if (yes > 0 && no > 0 && Math.abs(yes - no) < bestDifference) {
                best = i;
                bestDifference = Math.abs(yes - no);
            }
        }
        return best;
    }

    public Node getRoot() {
        return root;
    }

    /** Turns a wrong-guess leaf into a question with the old and new animals below it. */
    public void updateTree(Node current, String newQuestion, Animal newAnimal, boolean newAnimalIsYes) {
        Node oldLeaf = new Node(current.getAnimal());
        Node newLeaf = new Node(newAnimal);
        current.setQuestion(newQuestion);
        // left is always yes, right is always no
        if (newAnimalIsYes) {
            current.setLeft(newLeaf);
            current.setRight(oldLeaf);
        } else {
            current.setLeft(oldLeaf);
            current.setRight(newLeaf);
        }
        current.setAnimal(null);
    }

    // number of leaves = number of animals
    public int getAnimalCount() {
        return getAnimalCount(root);
    }

    private int getAnimalCount(Node current) {
        if (current.isLeaf()) {
            return 1;
        }
        return getAnimalCount(current.getLeft()) + getAnimalCount(current.getRight());
    }

    // height = most questions on any path
    public int getHeight() {
        return getHeight(root);
    }

    private int getHeight(Node current) {
        if (current.isLeaf()) {
            return 0;
        }
        return 1 + Math.max(getHeight(current.getLeft()), getHeight(current.getRight()));
    }

    // total depth of all leaves divided by number of leaves
    public double getAverageQuestions() {
        return (double) getTotalDepth(root, 0) / getAnimalCount();
    }

    private int getTotalDepth(Node current, int depth) {
        if (current.isLeaf()) {
            return depth;
        }
        return getTotalDepth(current.getLeft(), depth + 1)
                + getTotalDepth(current.getRight(), depth + 1);
    }

    // Java has no log base 2, so divide by log(2)
    public double getIdealQuestions() {
        return Math.log(getAnimalCount()) / Math.log(2);
    }
}

