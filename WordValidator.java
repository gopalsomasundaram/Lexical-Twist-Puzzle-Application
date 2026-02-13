/**
 * UC8: WordValidator handles input validation logic.
 * Encapsulates validation rules to keep the main logic clean.
 */
public class WordValidator {

    /**
     * Checks if a word is valid (contains no whitespace).
     * @param word The string to validate.
     * @return true if valid, false otherwise.
     */
    public boolean isValid(String word) {
        if (word == null || word.isEmpty()) return false;

        for (int i = 0; i < word.length(); ++i) {
            if (Character.isWhitespace(word.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}