/**
 * Lexical Twist Puzzle UC 4 - Check Reverse Relationship
 * This program adds logic to check whether the second word provided
 * as input by the user is reverse of tge first word provided by the user
 * (case-insensitive)
 * @author gopal
 */
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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
        //reversing second word using stringbuilder
        String reversedSecondWord = new StringBuilder(secondWord)
                .reverse()
                .toString();
        //check if first word and reversed second word are equal (case-insensitive)
        if(reversedSecondWord.equalsIgnoreCase(firstWord)){
            String reversedFirstWord = new StringBuilder(firstWord.toLowerCase())
                    .reverse()
                    .toString();
            //replacing vowels with '@'
            String regex = "[aeiou]";
            firstWord = reversedFirstWord.replaceAll(regex,"@");
            System.out.println("Revered and transformed word:\n"+firstWord);
        }
    }
}