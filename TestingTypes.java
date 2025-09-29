
public class TestingTypes
{
   public static void main(String[] args){
       String greeting = "Hello!";
       String greeting2 = greeting.toUpperCase();
       String greeting3 = "Hello";
       
       System.out.println(greeting.equalsIgnoreCase(greeting2));
       System.out.println(greeting.equalsIgnoreCase(greeting3));
       
       char index0 = greeting.charAt(0);
       char index3 = greeting.charAt(3);
       char index5 = greeting.charAt(5);
       
       System.out.println(index0);
       System.out.println(index3);
       System.out.println(index5);
   }
 }

