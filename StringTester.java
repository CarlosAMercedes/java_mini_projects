import java.util.Scanner;

public class StringTester
{ public static void main(String[] args){
    String r = "racecar";
    System.out.println("racecar (1,4): " + r.substring(1,4)); //Should return "ace".
    
    String x = "fast ";
    String regex = "race";
    System.out.println("replace regex: " + r.replaceFirst(regex, x)); //Should print "fast car".
    
    System.out.println("\"racecar\" starts with \"bace\": " + r.startsWith("bace"));//Should print "False".
    
    int result = r.compareTo(x);
    System.out.println("String r compared to String x: " + result); //Something about lexicographic order.
}
}

