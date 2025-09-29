import java.util.Scanner;
/**
 * A class that converts inches into feet, yards, and miles as well as centimeters,meters, and km.
 *
 * @author Carlos Mercedes
 * @version 20250325
 */
public class InchConverter
{
    /**
     * Instance variables for the InchConverter class.
     */
    private double in;
    private double ft;
    private double yd;
    private double mi;
    
    private double cm;
    private double m;
    private double km;
    
    /**
     * Constructor that asks the user to input the value for double in (inches to be converted).
     */
    public InchConverter(){
        Scanner scan = new Scanner(System.in);
        System.out.print("Please enter the number of inches to be converted: ");
        in = scan.nextDouble();
    }
    
    /**
     * Method that converts inches into other imperial units of measurement.
     * 
     */
    public void Imperial(){
        ft = (in * 0.0833333);
        yd = (in * 0.0277778);
        mi = (in * 0.00001578283);
    }
    
    /**
     * Method that converts inches into metric units of measurement.
     */
    public void Metric(){
        cm = (in * 2.54);
        m = (in * 0.0254);
        km = (in * 0.0000254);
    }
    
    /**
     * Method that prints the new values.
     */
    public void print(){
        Imperial();
        Metric();
        
        System.out.println("Imperial:");
        System.out.printf("Feet: %f%n", ft);
        System.out.printf("Yards: %f%n", yd);
        System.out.printf("Miles: %f%n", mi);
        
        System.out.println("Metric:");
        System.out.printf("Centimeters: %f%n", cm);
        System.out.printf("Meters: %f%n", m);
        System.out.printf("Kilometers: %f%n", km);}
}

