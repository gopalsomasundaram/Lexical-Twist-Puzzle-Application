/**
 * UC8: LexicalAnalyzer encapsulates the business logic for transformations
 * and vowel/consonant analysis.
 */
public class LexicalAnalyzer {

    public String reverseAndTransform(String word) {
        String reversed = new StringBuilder(word.toLowerCase()).reverse().toString();
        return reversed.replaceAll("[aeiou]", "@");
    }

    public String analyzeVowelsAndConsonants(String first, String second) {
        String combined = (first + second).toUpperCase();

        int vowels = 0;
        int consonants = 0;
        StringBuilder uniqueVowels = new StringBuilder();
        StringBuilder uniqueConsonants = new StringBuilder();

        for (char c : combined.toCharArray()) {
            if ("AEIOU".indexOf(c) != -1) {
                vowels++;
                if (uniqueVowels.indexOf(String.valueOf(c)) == -1) {
                    uniqueVowels.append(c);
                }
            } else if (Character.isLetter(c)) {
                consonants++;
                if (uniqueConsonants.indexOf(String.valueOf(c)) == -1) {
                    uniqueConsonants.append(c);
                }
            }
        }

        if (vowels > consonants) {
            return uniqueVowels.substring(0, Math.min(2, uniqueVowels.length()));
        } else if (consonants > vowels) {
            return uniqueConsonants.substring(0, Math.min(2, uniqueConsonants.length()));
        } else {
            return "Vowels and consonants are equal";
        }
    }

    public boolean isReverseMatch(String first, String second) {
        String reversedSecond = new StringBuilder(second).reverse().toString();
        return reversedSecond.equalsIgnoreCase(first);
    }
}