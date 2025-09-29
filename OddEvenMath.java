import java.util.Scanner;

public class OddEvenMath {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;

        System.out.print("Enter a number greater than 1: ");
        n = scanner.nextInt();

        while (!isValid(n)) {
            System.out.print("Invalid. Enter a number greater than 1: ");
            n = scanner.nextInt();
        }

        int oddSum = sumOddNumbers(n);
        long evenProduct = multiplyEvenNumbers(n);
        long resultMod = oddSum % evenProduct;

        printResults(n, oddSum, evenProduct, resultMod);
    }

    public static boolean isValid(int n) {
        return n > 1;
    }

    public static int sumOddNumbers(int n) {
        int sum = 0;
        int count = 0;
        int number = 1;

        while (count < n) {
            sum += number;
            number += 2;
            count++;
        }

        return sum;
    }

    public static long multiplyEvenNumbers(int n) {
        long product = 1;
        int count = 0;
        int number = 2;

        while (count < n) {
            product *= number;
            number += 2;
            count++;
        }

        return product;
    }

    public static void printResults(int n, int oddSum, long evenProduct, long modResult) {
        System.out.println("First " + n + " odd numbers sum: " + oddSum);
        System.out.println("First " + n + " even numbers product: " + evenProduct);
        System.out.println("Sum % Product: " + modResult);
    }
}
