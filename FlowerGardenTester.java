
/**
 * Tester for FlowerGarden class.
 *
 * @author Carlos Mercedes
 * @version 20250225
 */
public class FlowerGardenTester
{
    public static void main(String[] args){
    
    FlowerGarden Flower = new FlowerGarden();
    System.out.println("Initial Flower Amount: " + Flower.getAmount());
    
    System.out.println("Gardener: " + Flower.gardener());
    
    Flower.changeName("Joe");
    
    System.out.println("New gardener: " + Flower.gardener());
    
    Flower.addF("Daffodil");
    System.out.println("Amount: " + Flower.getAmount());
    Flower.printGarden();
    
    Flower.addF("Hydrange\nIris");
    System.out.println("Amount: " + Flower.getAmount());
    Flower.printGarden();
    
    System.out.println("Area: " + Flower.Area(5.5, 6));
    
    }
    
}
