
/**
 * Class that creates a milkshake.
 *
 * @author Carlos Mercedes
 */
public class Milkshake
{   
    String size;
    String flavor;
    boolean whip;
 
    /**
     * A method that picks the size of the milkshake.
     *
     * @param  pickSize  picking between sizes small, medium, and large for the milkshake.
     */
    public void pickSize(String pickSize)
    {
        this.size = pickSize; 
    }
    
    /**
     *A method that picks the flavor of the milkshake.
     *
     *@param    pickFlavor  picks between vanilla, chocolate, and strawberry for milkshake flavors.
     */
    public void pickFlavor(String pickFlavor)
    {
        this.flavor = pickFlavor;
    }
    
    /**
     * A method deciding if the milkshake does or does not include whipcream.
     * 
     * @param   pickWhip    a boolean that chooses between adding or excluding whipcream.
     */
    public void pickWhip(boolean pickWhip){
        this.whip = pickWhip;
    }
    
    /**
     * Resetting all of the instance variables to 0 or false.
     */
    public void reset(){
        size = "";
        flavor = "";
        whip = false;
    }
    
    /**
     * Printing the milkshake order.
     */
    public void print(){
    System.out.print("Here is your " + size + " " + flavor + " milkshake");
    }
    }