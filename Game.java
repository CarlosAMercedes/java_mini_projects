import java.util.Random;

public class Game {
    private int numPlayers;
    private int[][] rolls;
    private double[] averages;

    public Game(int numPlayers) {
        this.numPlayers = numPlayers;
        rolls = new int[numPlayers][5];
        averages = new double[numPlayers];
        fillRolls();
        calculateAverages();
    }

    private void fillRolls() {
        Random rand = new Random();
        for (int i = 0; i < numPlayers; i++) {
            for (int j = 0; j < 5; j++) {
                rolls[i][j] = rand.nextInt(6) + 1;
            }
        }
    }

    private void calculateAverages() {
        for (int i = 0; i < numPlayers; i++) {
            double sum = 0;
            for (int j = 0; j < 5; j++) {
                sum += rolls[i][j];
            }
            averages[i] = sum / 5.0;
        }
    }

    public void findWinner() {
        double targetAverage = 6.0;
        double closestDifference = Double.MAX_VALUE;
        int winnerIndex = -1;

        for (int i = 0; i < numPlayers; i++) {
            double diff = Math.abs(averages[i] - targetAverage);
            if (diff < closestDifference) {
                closestDifference = diff;
                winnerIndex = i;
            }
        }

        int tieCount = 0;
        for (int i = 0; i < numPlayers; i++) {
            if (Math.abs(averages[i] - targetAverage) == closestDifference) {
                tieCount++;
            }
        }

        if (tieCount > 1) {
            Random rand = new Random();
            winnerIndex = rand.nextInt(numPlayers);
        }

        System.out.println("The winner is Player " + (winnerIndex + 1) + " with an average of " + averages[winnerIndex]);
    }

    public void printRollsAndAverages() {
        for (int i = 0; i < numPlayers; i++) {
            System.out.print("Player " + (i + 1) + " rolls: ");
            for (int j = 0; j < 5; j++) {
                System.out.print(rolls[i][j] + " ");
            }
            System.out.println(" Average: " + averages[i]);
        }
    }
}
