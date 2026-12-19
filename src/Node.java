/** A tree node: internal nodes hold a question, leaves hold an animal. */
public class Node {
    private String question;
    private Animal animal;
    private Node left;  // "yes" child
    private Node right; // "no" child

    // leaf node, only holds an animal
    public Node(Animal animal) {
        this.animal = animal;
    }

    // inside node, holds a question and two children
    public Node(String question, Node left, Node right) {
        this.question = question;
        this.left = left;
        this.right = right;
    }

    // a leaf has no children
    public boolean isLeaf() {
        return left == null && right == null;
    }

    // getters and setters
    public String getQuestion() { return question; }
    public Animal getAnimal() { return animal; }
    public Node getLeft() { return left; }
    public Node getRight() { return right; }
    public void setQuestion(String question) { this.question = question; }
    public void setAnimal(Animal animal) { this.animal = animal; }
    public void setLeft(Node left) { this.left = left; }
    public void setRight(Node right) { this.right = right; }
}
