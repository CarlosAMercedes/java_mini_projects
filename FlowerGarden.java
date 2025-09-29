
/**
 * Making a flower garden.
 *
 * @author Carlos Mercedes
 * @version 20250220
 */
public class FlowerGarden
{
    // instance variables - flower amount, flowers, and gardener
    private int FlowerAmt;
    private String Flower;
    private String Gardener;

    /**
     * Constructor for objects of class FlowerGarden. Sets flower amount to zero anf flower to empty Sring.
     */
    public FlowerGarden()
    {
        this.FlowerAmt = 0;
        this.Flower = "";
        this.Gardener= "";
    }

    /**
     * Constructor for objects of class FlowerGarden.
     * 
     * @param   initialFlowerAmt    The initial count of flowers.
     * @param   Flower  The type of flower in the garden.
     * @param   Gardener    The name of the garden's gardener.
     */
    public FlowerGarden(int initialFlowerAmt, String Flower, String Gardener)
    { FlowerAmt = initialFlowerAmt;
      this.Flower = Flower;
      this.Gardener = Gardener;
        
    }
    
    /**
     * Add flowers to garden and increase flower amount by 1
     * 
     * @param Flower A string of flower names separated by new lines.
     */
    public void addF(String F)
    {
        Flower = Flower + F + "\n";
        FlowerAmt = FlowerAmt + 1;
    }
    
    /**
     * Returns the amount of times flowers were added
     *
     * @return  A string of flower names separated by new lines.
     */
    public int getFlowerAmt()
    {
        return FlowerAmt;
    }
    
    /**
     * Prints list of flowers in the garden.
     */
    public void printFlower()
    {
        System.out.println(Flower);
    }
    
    /**
     * Calculating area of the flower garden.
     * 
     * @param Area the area of the garden
     * @return Area the area of the garden
     */
    public double Area(double length, double width){
        double Area = (length * width);
        return Area;
    }
    
    /**
     * 
     * @return  getAmount   returns flower amount.
     */
    public int getAmount()
    {
        return FlowerAmt;
    }
        
    
    /**
     * An example of a method - replace this comment with your own
     *
     * @return  Gardener  The name of the gardener.
     * 
     */
    public String gardener(){
     return Gardener;
    }
    
    /**
     * Changing gardener's name.
     * 
     * @param   newName The new name being assigned to the Gardener.
     */
    public void changeName(String newName){
        Gardener = newName;
    }
    
    
    /**
     * 
     */
    public void printGarden(){
    System.out.println(Flower);
    System.out.println(FlowerAmt);
    System.out.println(Gardener);
}
}
