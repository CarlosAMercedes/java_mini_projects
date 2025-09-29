import java.util.Scanner;

public class GameTester {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of players: ");
        int numPlayers = scanner.nextInt();

        if (numPlayers < 1) {
            System.out.println("At least one player is required.");
            return;
        }

        Game game = new Game(numPlayers);
        game.printRollsAndAverages();
        game.findWinner();
    }
}
