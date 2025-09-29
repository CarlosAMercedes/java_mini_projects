import java.util.Scanner;
/**
 * a program that prompts the user for an integer n and prints the nth modified Fibonacci number
 *
 * @author Carlo$ Mercedes
 * @version 20250425
 */
public class fib
{   public static void main (String[] args){
    Scanner input = new Scanner(System.in);

        System.out.println("Enter an integer for n: ");
        int n = input.nextInt();

        int x = 0;

        if (n <= 0) {
    x = 0;
} else if (n == 1) {
    x = 1;
} else if (n == 2) {
    x = 1;
} else {
    int[] f = new int[n + 1];
    f[0] = 0;
    f[1] = 1;
    f[2] = 1;

    int i = 3;
    while (i <= n) {
        if (i >= 8) {
            f[i] = f[i - 1] + f[i - 2] - f[i - 8];
        } else {
            f[i] = f[i - 1] + f[i - 2];
        }
        i = i + 1;
    }

    x = f[n];


        System.out.println("The " + n + "th modified Fibonacci number is: " + x);
    }
}
}
