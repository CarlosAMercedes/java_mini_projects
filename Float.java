import java.util.Scanner;
/**
 * Class that reads in two floating-point numbers and prints whether they are the same up to 3 decimal places.
 *
 * @author Carlos Mercedes
 * @version 20250326
 */
public class Float
{
    double x;
    double y;
    public void values(){
        Scanner scan = new Scanner(System.in);
        System.out.println("Insert first float: ");
        this.x = scan.nextDouble();
    
    
        System.out.println("Insert second float: ");
        this.y = scan.nextDouble();
        final double EPSILON = 1E-3;
        if (Math.abs(x-y) <= EPSILON)
        {
            System.out.print("X is approximately equal to Y");
        } 
        else{System.out.print("X is not approximately equal to Y");
    }
}
}