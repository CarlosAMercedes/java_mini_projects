
/**
 * Testing the mikshake class.
 *
 * @author Carlos Mercedes
 * @version 20250320
 */
public class MilkshakeTester
{   public static void main(String[] args){
    
    Milkshake Shake = new Milkshake();
    Shake.pickSize("small");
    Shake.pickFlavor("vanilla");
    Shake.pickWhip(false);
    
    Shake.print();
    
    Shake.reset();
    
    Shake.print();
    }
}
