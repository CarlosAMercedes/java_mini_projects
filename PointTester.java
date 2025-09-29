//adding Point class
import java.awt.Point;
/**
 * Testing 2 accessor and 2 mutator methods.
 *
 * @author Carlos Mercedes
 * @version 20250212
 */
public class PointTester
{
    //Main method
    public static void main(String[] args){
        //Adding point x, which is located at (2,5)
        Point x = new Point(2,5);
        //Starting location prompt + point x
        System.out.print("Starting location of point x: " + x );
        //Moving prompt
        System.out.println(" Now x will be moved to (3,-7).");
        //Moving x
        x.move(3,-7);
        //Get new location
        System.out.println("X coordinate: " + (x.getX()) + " Y coordinate: " + (x.getY()));
        //Change location
        x.setLocation(4.0,6.0);
        //Prompt + new location.
        System.out.println("Point x will now be assigned a new location. x= " + (x.getX()) + " y= " + (x.getY()));
        }
}

