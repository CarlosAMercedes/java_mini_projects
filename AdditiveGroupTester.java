import java.util.Scanner;

/**
 * happy little tester class for AdditiveGroupTable.
 */
public class AdditiveGroupTester {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter integer n: ");
        int n = scan.nextInt();

        AdditiveGroupTable groupTable = new AdditiveGroupTable();
        groupTable.printTablesUpTo(n);

        scan.close();
    }
}