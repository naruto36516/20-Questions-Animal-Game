import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/** Runs the game. Pass "alternate" as an argument to use the alternate tree. */
public class Main {

    public static void main(String[] args) throws IOException {
        String file = "animals.csv";
        List<Animal> animals = TreeLoader.loadAnimals(file);
        List<String> questions = TreeLoader.loadQuestions(file);
        // run "java Main alternate" to use the other tree
        boolean alternate = args.length > 0 && args[0].equalsIgnoreCase("alternate");
        AnimalTree tree;
        if (alternate) {
            System.out.println("Alternate version");
            tree = new AlternateAnimalTree(animals, questions);
        } else {
            System.out.println("Main version");
            tree = new AnimalTree(animals, questions);
        }
        displayStatistics(tree);

        Scanner input = new Scanner(System.in);
        do {
            System.out.println("\nThink of an animal and answer yes or no.");
            playRound(tree.getRoot(), tree, input, 0);
        } while (askPlayAgain(input));
        System.out.println("Thanks for playing!");
    }

    // asks questions recursively until it gets to a leaf
    private static void playRound(Node current, AnimalTree tree, Scanner input, int questionCount) {
        if (current.isLeaf()) {
            String guess = "Is your animal: " + current.getAnimal().getName() + "?";
            if (getYesNoInput(input, guess)) {
                handleWin(questionCount + 1); // the final guess counts too
            } else {
                handleLoss(current, tree, input);
            }
            return;
        }
        boolean yes = getYesNoInput(input, current.getQuestion());
        if (yes) {
            playRound(current.getLeft(), tree, input, questionCount + 1);
        } else {
            playRound(current.getRight(), tree, input, questionCount + 1);
        }
    }

    // keeps asking until the user types yes or no
    private static boolean getYesNoInput(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt + " (yes/no): ");
            String answer = input.nextLine().trim().toLowerCase();
            if (answer.equals("yes") || answer.equals("y")) {
                return true;
            }
            if (answer.equals("no") || answer.equals("n")) {
                return false;
            }
            System.out.println("Please type yes or no.");
        }
    }

    private static void handleWin(int questionCount) {
        System.out.println("I got it in " + questionCount + " questions. Thanks for a great game!");
    }

    // learns the new animal when the guess was wrong
    private static void handleLoss(Node wrongNode, AnimalTree tree, Scanner input) {
        Animal wrong = wrongNode.getAnimal();
        String name = "";
        while (name.isEmpty()) {
            System.out.print("You win! What animal were you thinking of? ");
            name = input.nextLine().trim();
        }
        String question = "";
        while (question.isEmpty()) {
            System.out.print("Type a yes/no question that tells " + name
                    + " apart from " + wrong.getName() + ": ");
            question = input.nextLine().trim();
        }
        boolean isYes = getYesNoInput(input, "For " + name + ", what is the answer?");
        // These features are only a placeholder copied from the wrong guess and may not
        // all be true for the new animal. The game never reads them again, because
        // the tree is edited directly and is not rebuilt.
        tree.updateTree(wrongNode, question, new Animal(name, wrong.getFeatures()), isYes);
        System.out.println("Thanks, I'll remember that.");
    }

    private static boolean askPlayAgain(Scanner input) {
        return getYesNoInput(input, "Play again?");
    }

    private static void displayStatistics(AnimalTree tree) {
        System.out.println("Animals: " + tree.getAnimalCount());
        System.out.println("Tree height: " + tree.getHeight());
        System.out.printf("Average questions: %.2f%n", tree.getAverageQuestions());
        System.out.printf("Ideal questions (log2 n): %.2f%n", tree.getIdealQuestions());
    }
}

