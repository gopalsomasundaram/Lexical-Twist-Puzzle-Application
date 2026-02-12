/**
 * Lexical Twist Puzzle UC 3 - Validate Single Words constraint
 * This program improves on the previous use case by validating the input
 * given by the user
 * @author gopal
 */
import java.util.Scanner;
public class LexicalTwistPuzzle {
    public static void main(String[] args){
        //creation of scanner object
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first word: ");
        //accepting first word input
        String firstWord = scanner.nextLine().trim();

        System.out.println("Enter the second word: ");
        //accepting second word input
        String secondWord = scanner.nextLine().trim();

        //validating first word by checking for presence of whitespaces
        for(int i = 0;i<firstWord.length();++i){
            if(Character.isWhitespace(firstWord.charAt(i))){
                System.out.println("First word is invalid\nExiting program.");
                return;
            }
        }
        //validating second word by checking for presence of whitespaces
        for(int i = 0;i<secondWord.length();++i){
            if(Character.isWhitespace(secondWord.charAt(i))){
                System.out.println("First word is invalid\nExiting program.");
                return;
            }
        }
    }
}