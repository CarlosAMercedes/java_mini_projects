//Importing Scanner and Random util
import java.util.Scanner; import java.util.Random;
/**
 * This program calculates the average between 2 integers-- one random, one user generated.
 *
 * @author Carlos Mercedes
 * @version 20240818
 */
public class UserAndRandAvg
{
    // Main Method
    public static void main(String[] args){

    //Initializing Scanner class
    Scanner scan = new Scanner(System.in);
    
    //User-generated integer
    System.out.println("Please enter an integer between 1 and 50");
    int x = scan.nextInt();
    
    if (x>50){ System.out.println("That number is more than 50! Try again.");}
    if (x<1){ System.out.println("That number is less than 1! Try again.");}
    
    //Initializing Random class
    Random generator = new Random();
    
    //Random integer
    int y = generator.nextInt(50);
    
    //Print int y
    System.out.println("Your super cool computer generated integer is: " + y); 
    
    //Add integers and assign to z
    double z = (x + y);
    
    //Divide z by number of integers
    double a = (z/2);
    
    //Return average
    System.out.println("The average of " + x + " and " + y + " is " + a);
}
}
