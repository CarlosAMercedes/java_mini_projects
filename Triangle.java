import java.util.Scanner;
public class Triangle
{
    /**
     * Instance variables for Triangle class
     */
    private double x1;
    private double x2;
    private double x3;
        
    private double y1;
    private double y2;
    private double y3;
    
    /**
     * Constructor. Asking the user to input values and storing them in the x and y variables.
     */
    public Triangle(){
        Scanner scan = new Scanner(System.in);
        System.out.print("Please insert value for x1: ");
        x1 = scan.nextDouble();
        System.out.print("Please insert value for x2: ");
        x2 = scan.nextDouble();
        System.out.print("Please insert value for x3: ");
        x3 = scan.nextDouble();
        
        System.out.print("Please insert value for y1: ");
        y1 = scan.nextDouble();
        System.out.print("Please insert value for y2: ");
        y2 = scan.nextDouble();
        System.out.print("Please insert value for y3: ");
        y3 = scan.nextDouble();
    }
    
    /**
     * Constructor. Storing doubles in the x and y variables.
     * 
     * @param   a   the value for x1
     * @param   b   the value for x2
     * @param   c   the value for x3
     * @param   d   the value for y1
     * @param   e   the value for y2
     * @param   f   the value for y3
     */
    public Triangle(double a, double b, double c, double d, double e, double f){
        x1 = a;
        x2 = b;
        x3 = c;
        
        y1 = d;
        y2 = e;
        y3 = f;    
    }
    
    /**
     * Method that calculates the length of the triangle
     * 
     * @param   a   the value for x1
     * @param   b   the value for x2
     * @param   c   the value for x3
     * @param   d   the value for y1
     * @return  length  the length of the triangle
     */
    public double length(double a, double b, double c, double d){
        double length = Math.sqrt(Math.pow(a-c,2) + Math.pow(b-d,2));
        return length;
    }
    
    /**
     * Method that calculates the angle of the triangle
     * 
     * @param   a   the value for x1
     * @param   b   the value for x2
     * @param   c   the value for x3
     * @return  angle  the angle of the triangle
     */
    public double angle(double a, double b, double c){
        double angle = Math.acos(Math.pow(b,2) + Math.pow(c,2) - Math.pow(a,2)/(2 * (b * c)));
        return angle;
    }
    
    /**
     * Method that calculates the perimeter of the triangle
     * 
     * @param   a   the value for x1
     * @param   b   the value for x2
     * @param   c   the value for x3
     * @return  perimeter  the length of the triangle
     */
    public double perimeter(double a, double b, double c){
        double perimeter = ((a + b + c)/2);
        return perimeter;
    }

    /**
     * Method that calculates the area of the triangle
     * 
     * @param   s   the semi-perimeter
     * @param   a   the value for x1
     * @param   b   the value for x2
     * @param   c   the value for x3
     * @return  area  the length of the triangle
     */
    public double area(double a, double b, double c){
        double s = perimeter(a,b,c);
        double area = (Math.sqrt(s*(s-a)*(s-b)*(s-c)));
        return area;
    }
    
    /**
     * Method that calculates and prints the sides and angles of the triangle.
     */
    public void print(){
        double a = length(x1,y1,x2,y2);
        double b = length(x2,y2,x3,y3);
        double c = length(x3,y3,x1,y1);
        
        double angleA = angle(a, b, c);
        double angleB = angle(b, a, c);
        double angleC = angle(c, b, a);
        
        System.out.printf("side a: %f%n", a);
        System.out.printf("side b: %f%n", b);
        System.out.printf("side c: %f%n", c);
        
        System.out.printf("angle a: %f%n", angleA);
        System.out.printf("angle b: %f%n", angleB);
        System.out.printf("angle c: %f%n", angleC);
    }
}