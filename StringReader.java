import java.util.Scanner;
/**
 *Program that reads a string, compares the first and last letter,
 * and and prints “first and last letter same” or “first and last letter different”.
 *
 * @author Carlos Mercedes
 * @version 20250404
 */
public class StringReader
{   private String String1;
    private String String2;
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
    System.out.println("Insert String1: ");
    String String1 = scan.next();
    
    System.out.println("Insert String2: ");
    String String2 = scan.next();
    
    /**
    * Boundary cases - all possible inputs, enables us to test code.
    */
    //First letter same;
    //Last letter same;
    
    if(String1.charAt(0) == String2.charAt(0)){
        System.out.println("First letter same! ");
    }
    else{
        System.out.println("First letter different! ");
    }
    
    if(String1.charAt(String1.length()-1) == String2.charAt(String2.length()-1)){
        System.out.println("Last letter same! ");
    }
    else{
        System.out.println("Last letter different! ");
    }
            
        }
    }

