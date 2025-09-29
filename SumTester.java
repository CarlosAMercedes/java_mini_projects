import java.util.Scanner;
/**
 * Write a description of class SumTester here.
 *
 * @author Carlos Mercedes
 * @version 20250425
 */
public class SumTester{
public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    Sum xyz = new Sum();
    
    System.out.print("Enter a positive integer n: ");
    xyz.n = scanner.nextInt();
    
    System.out.println("The sum when using while loop: " + xyz.whileLoop());
    System.out.println("The sum when using for loop: " + xyz.forLoop());
    System.out.println("The sum when using dowhile loop: " + xyz.doWhileLoop());
    System.out.println("The sum when using formula: " + xyz.formula());
    
    scanner.close();
}
}
