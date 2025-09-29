import java.util.Scanner;
/**
 * A class that calculates the sum of the first n natural numbers.
 * 
 * @author Carlos Mercedes
 * @version 20250424
 */
public class Sum
{
    int n;

    /**
     * while loop
     * @return sum
     */
    public int whileLoop(){
        int sum = 0; 
        int i = 1;
        while (i <= n) {
            sum = sum + i;
            i++;
        }
        return sum;
    }

    /**
     * for loop
     * @return sum
     */
    public int forLoop(){
        int sum = 0; 
        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }
        return sum;
    }

    /**
     * dowhile loop
     * @return sum
     */
    public int doWhileLoop(){
        int sum = 0; 
        int i = 1;
        do {
            sum = sum + i;
            i++;
        } while (i <= n);
        return sum;
    }

    /**
     * @return the sum
     */
    public int formula(){
        return n * (n + 1) / 2;
    }
}
