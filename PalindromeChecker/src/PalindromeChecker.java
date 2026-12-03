/**
 * Palindrome logic, kept separate from the console app so it can be tested.
 */
public final class PalindromeChecker {

    private PalindromeChecker() {
    }

    /** Exact check: every character must match, including case, spaces and punctuation. */
    public static boolean isPalindromeStrict(String input) {
        if (input == null) {
            return false;
        }
        int start = 0;
        int end = input.length() - 1;
        while (start < end) {
            if (input.charAt(start++) != input.charAt(end--)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Phrase check: ignores case, spaces and punctuation, so
     * "A man, a plan, a canal: Panama" counts as a palindrome.
     */
    public static boolean isPalindromePhrase(String input) {
        if (input == null) {
            return false;
        }
        int start = 0;
        int end = input.length() - 1;
        while (start < end) {
            while (start < end && !Character.isLetterOrDigit(input.charAt(start))) {
                start++;
            }
            while (start < end && !Character.isLetterOrDigit(input.charAt(end))) {
                end--;
            }
            if (Character.toLowerCase(input.charAt(start++))
                    != Character.toLowerCase(input.charAt(end--))) {
                return false;
            }
        }
        return true;
    }
}
