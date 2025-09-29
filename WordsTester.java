import java.util.Scanner;

/**
 * Tester for Words
 */
public class WordsTester {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Words words = new Words();

        System.out.println("Enter words one at a time. Type QUIT to stop:");
        while (true) {
            System.out.print("Enter a word: ");
            String input = scan.nextLine();
            if (input.equalsIgnoreCase("QUIT")) {
                break;
            }
            words.addWord(input);
        }

        words.printSummary();
    }
}
