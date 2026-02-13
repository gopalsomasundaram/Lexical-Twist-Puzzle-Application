/**
 * Lexical Twist Puzzle UC 8 - Fully Modular & OOPS-Compliant
 * Orchestrates the flow between Validator, Analyzer, and User Input.
 * @author gopal
 */
import java.util.Scanner;

public class LexicalTwistPuzzle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        WordValidator validator = new WordValidator();
        LexicalAnalyzer analyzer = new LexicalAnalyzer();

        System.out.println("Enter the first word: ");
        String firstWord = scanner.nextLine().trim();

        System.out.println("Enter the second word: ");
        String secondWord = scanner.nextLine().trim();

        // Step 1: Validation
        if (!validator.isValid(firstWord)) {
            System.out.println("First word is invalid\nExiting program.");
            return;
        }
        if (!validator.isValid(secondWord)) {
            System.out.println("Second word is invalid\nExiting program.");
            return;
        }

        // Step 2: Logic Execution via Analyzer
        if (analyzer.isReverseMatch(firstWord, secondWord)) {
            String result = analyzer.reverseAndTransform(firstWord);
            System.out.println("Reversed and transformed word:\n" + result);
        } else {
            String result = analyzer.analyzeVowelsAndConsonants(firstWord, secondWord);
            System.out.println("Analysis Result:\n" + result);
        }

        scanner.close();
    }
}