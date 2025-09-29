
/**
 * a program that asks the user for an integer n and prints all additive
group tables (+, Zn − {0}) up to that integer.
 *
 * @author Carlos Mercedes
 * @version 20250428
 */
public class AdditiveGroupTable {

    /**
     * Prints the additive group table (+, Zn - {0}) for values from 1 up to max.
     *
     * @param max the highest modulus value to generate tables for
     */
    public void printTablesUpTo(int max) {
        for (int n = 1; n <= max; n++) {
            System.out.println("Addition Table for Mod " + n + " (Z" + n + "):");
            for (int i = 1; i < n; i++) {
                for (int j = 1; j < n; j++) {
                    System.out.print((i + j) % n + "\t");
                }
                System.out.println();
            }
            System.out.println();
        }
    }
}