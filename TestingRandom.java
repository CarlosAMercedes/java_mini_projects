import java.util.Random;

public class TestingRandom
{
    public static void main(String[] args){
        Random generator = new Random();
        int diceroll = generator.nextInt(20);
        diceroll = diceroll + 1; 
        
        System.out.print(diceroll);
    } 
}
