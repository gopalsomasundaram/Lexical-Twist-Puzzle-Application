/**
 * Lexical Twist Puzzle UC 7 - Output Based on Vowel–Consonant Count
 * This program combines two words, counts vowels/consonants, and prints
 * the first two unique characters of the majority type.
 * @author gopal
 */
import java.util.Scanner;

public class LexicalTwistPuzzle {
    public static void main(String[] args) {
        // Creation of scanner object
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first word: ");
        String firstWord = scanner.nextLine().trim();

        System.out.println("Enter the second word: ");
        String secondWord = scanner.nextLine().trim();

        // Validating first word
        for (int i = 0; i < firstWord.length(); ++i) {
            if (Character.isWhitespace(firstWord.charAt(i))) {
                System.out.println("First word is invalid\nExiting program.");
                return;
            }
        }

        // Validating second word
        for (int i = 0; i < secondWord.length(); ++i) {
            if (Character.isWhitespace(secondWord.charAt(i))) {
                System.out.println("Second word is invalid\nExiting program.");
                return;
            }
        }

        // Reversing second word using StringBuilder
        String reversedSecondWord = new StringBuilder(secondWord)
                .reverse()
                .toString();

        // UC6 logic: Check if first word and reversed second word are equal (case-insensitive)
        if (reversedSecondWord.equalsIgnoreCase(firstWord)) {
            String reversedFirstWord = new StringBuilder(firstWord.toLowerCase())
                    .reverse()
                    .toString();
            // Replacing vowels with '@'
            String regex = "[aeiou]";
            String transformed = reversedFirstWord.replaceAll(regex, "@");
            System.out.println("Reversed and transformed word:\n" + transformed);
        } else {
            // UC7 logic: Combining and converting to uppercase
            String combined = (firstWord + secondWord).toUpperCase();

            int vowels = 0;
            int consonants = 0;

            // Using StringBuilders to store unique characters in original order
            StringBuilder uniqueVowels = new StringBuilder();
            StringBuilder uniqueConsonants = new StringBuilder();

            for (char c : combined.toCharArray()) {
                if ("AEIOU".indexOf(c) != -1) {
                    vowels++;
                    // Add to unique list if not already present
                    if (uniqueVowels.indexOf(String.valueOf(c)) == -1) {
                        uniqueVowels.append(c);
                    }
                } else if (Character.isLetter(c)) {
                    consonants++;
                    // Add to unique list if not already present
                    if (uniqueConsonants.indexOf(String.valueOf(c)) == -1) {
                        uniqueConsonants.append(c);
                    }
                }
            }

            // UC7: Conditional Output
            if (vowels > consonants) {
                // Print first 2 unique vowels (handling cases with fewer than 2)
                int end = Math.min(2, uniqueVowels.length());
                System.out.println(uniqueVowels.substring(0, end));
            } else if (consonants > vowels) {
                // Print first 2 unique consonants
                int end = Math.min(2, uniqueConsonants.length());
                System.out.println(uniqueConsonants.substring(0, end));
            } else {
                System.out.println("Vowels and consonants are equal");
            }
        }

        scanner.close();
    }
}