import java.util.Scanner;

public class PalindromeCheckerApp {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Input : ");
            String input = sc.nextLine();

            long startTime = System.nanoTime();
            boolean strict = PalindromeChecker.isPalindromeStrict(input);
            boolean phrase = PalindromeChecker.isPalindromePhrase(input);
            long executionTime = System.nanoTime() - startTime;

            System.out.println("Exact match?          : " + strict);
            System.out.println("Ignoring case/symbols : " + phrase);
            System.out.println("Execution Time        : " + executionTime + " ns");
        }
    }
}
