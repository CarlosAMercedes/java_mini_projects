
/**
 * Tester for Snowman class.
 *
 * @author Carlos Mercedes
 * @version 20250225
 */
public class SnowmanTester
{
    public static void main(String[] args){
     Snowman Snowman = new Snowman();
     
     Snowman.changeName("Ted K.");
     System.out.println("Snowman's name: " + Snowman.getName());
     
     Snowman.changeBuildDay(11.08);
     Snowman.changeMeltDay(12.31);
     System.out.println("Snowman's build date: " + Snowman.getBuildDay() + "\n" + "Snowman's melt day: " + Snowman.getMeltDay());
     System.out.printf("Days Lived: " + "%7.2f",Snowman.getDaysLived()%7.1f);
     
     Snowman.changeDiam(5.0, 7.5, 12.0);
     
     System.out.println("\n" + "\n" + "The volume of the snowman's head is: " + Snowman.headTotal() + " units.");
     System.out.println("The volume of the snowman's middle is: " + Snowman.middleTotal() + " units.");
     System.out.println("The volume of the snowman's head is: " + Snowman.bottomTotal() + " units.");
     
     System.out.println("\n" + "The total volume of the snowman is: " + Snowman.volumeTotal() + " units.");
     
     System.out.println("\n" + "Snowman says: " + Snowman.speak());
     
    }
}

