/** Dependency-free tests: exits with a non-zero status if any check fails. */
public class PalindromeCheckerTest {

    private static int failures = 0;

    private static void check(String name, boolean actual, boolean expected) {
        if (actual != expected) {
            failures++;
            System.out.println("FAIL: " + name + " (expected " + expected + ")");
        } else {
            System.out.println("ok:   " + name);
        }
    }

    public static void main(String[] args) {
        check("strict: racecar", PalindromeChecker.isPalindromeStrict("racecar"), true);
        check("strict: abba", PalindromeChecker.isPalindromeStrict("abba"), true);
        check("strict: hello", PalindromeChecker.isPalindromeStrict("hello"), false);
        check("strict: empty string", PalindromeChecker.isPalindromeStrict(""), true);
        check("strict: single char", PalindromeChecker.isPalindromeStrict("a"), true);
        check("strict: case matters", PalindromeChecker.isPalindromeStrict("Racecar"), false);
        check("strict: null", PalindromeChecker.isPalindromeStrict(null), false);

        check("phrase: A man, a plan, a canal: Panama",
                PalindromeChecker.isPalindromePhrase("A man, a plan, a canal: Panama"), true);
        check("phrase: Was it a car or a cat I saw?",
                PalindromeChecker.isPalindromePhrase("Was it a car or a cat I saw?"), true);
        check("phrase: Racecar", PalindromeChecker.isPalindromePhrase("Racecar"), true);
        check("phrase: hello world", PalindromeChecker.isPalindromePhrase("hello world"), false);
        check("phrase: only symbols", PalindromeChecker.isPalindromePhrase("!!!"), true);
        check("phrase: null", PalindromeChecker.isPalindromePhrase(null), false);

        if (failures > 0) {
            System.out.println(failures + " test(s) failed");
            System.exit(1);
        }
        System.out.println("All tests passed");
    }
}
