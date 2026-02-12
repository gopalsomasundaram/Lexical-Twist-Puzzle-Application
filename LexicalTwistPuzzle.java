/**
 * Lexical Twist Puzzle UC 2 - Accept Word Inputs
 * This program accepts two words as input from the user through
 * the console for puzzle processing
 * @author gopal
 */
import java.util.Scanner;
public class LexicalTwistPuzzle {
    public static void main(String[] args){
        //creation of scanner object
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the first word: ");
        //accepting first word input
        String firstWord = scanner.nextLine();
        System.out.println("Enter the second word: ");
        //accepting second word input
        String secondWord = scanner.nextLine();
    }
}