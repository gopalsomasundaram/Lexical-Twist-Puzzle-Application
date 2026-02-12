/**
 * Lexical Twist Puzzle UC 6 - combine words if not reverse
 * This program adds logic to combine the first and second words given as input
 * and count the number of vowels and consonants if the reverse of the second
 * word is not equal to the first word (case-insenitive)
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
            String regex = "[aeiouAEIOU]";
            firstWord = reversedFirstWord.replaceAll(regex,"@");
            System.out.println("Revered and transformed word:\n"+firstWord);
        }else{
            //combining and converting to uppercase
            String combined = firstWord+secondWord;
            combined = combined.toUpperCase();
            int vowels = 0;
            int consonants = 0;
            //counting number of vowels and consonants
            for(char c: combined.toCharArray()){
                if("AEIOU".indexOf(c)!=-1){
                    vowels++;
                }else if(Character.isLetter(c)){
                    consonants++;
                }
            }
            System.out.println("Vowels: "+vowels+"\nConsonants: "+consonants);
        }
    }
}