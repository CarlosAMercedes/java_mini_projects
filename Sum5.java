import java.util.Random;
public class Sum5
{
    public static void main(String[] args){
        Random generator = new Random();
        int Sum5 = generator.nextInt(101);
         Sum5 = Sum5 + 1;
         
         System.out.print(Sum5);
    }
}
