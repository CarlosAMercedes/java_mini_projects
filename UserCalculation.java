import java.util.Scanner;
public class UserCalculation
{ public static void main(String[] args){
    Scanner scan = new Scanner(System.in);
    System.out.println("<|:-) x^2 + 3xy + 5y^2 Calculator\t\t");//header
    System.out.print("Please input a value for X: "); //x value prompt
        String x = scan.next(); //User's x value input
        System.out.print("Please input a value for Y: "); //y value prompt
        String y = scan.next(); //User's y value input
        
    //Converts String x and String y into int
    int intx = Integer.parseInt(x);
    int inty = Integer.parseInt(y);
        
    //Exponents
    int xExp = (int) (Math.pow(intx, 2));
    int yExp= (int) (Math.pow(inty, 2));
    
    //Multiplication 3xy
    int yExp5 = 5 * yExp;
    int xy = 3 * (intx * inty);
    
    //Answer
    int answer = xExp + xy + yExp5;
    
    //Output
    System.out.print("(" + xExp + ")" + "^2 + 3" + "(" + x + ")(" + y + ") " + "+ 5" + "(" + y + ")" + "^2 = "+ answer);  
}
}
