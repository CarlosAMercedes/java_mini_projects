
/**
 * Write a description of class Snowman here.
 *
 * @author Carlos Mercedes
 * @version 2025022
 */
public class Snowman
{
    // instance variables - replace the example below with your own
    private String name;
    private double headDiameter;
    private double middleDiameter;
    private double bottomDiameter;
    private double buildDay;
    private double meltDay;
    private double radius;
    private double daysLived;

    /**
     * Constructors for objects of class Snowman, set to blank or 0.
     */
    public Snowman()
    {
        // initialise instance variables
    this.name = "";
    this.headDiameter = 0.0;
    this.middleDiameter = 0.0;
    this.bottomDiameter = 0.0;
    this.buildDay = 0;
    this.meltDay = 0;
    this.daysLived = 0.0;
    }
        
    /**
     * Getting name
     * 
     * @return  name    The name of the snowman
     */
    public String getName()
    {
        return name;
    }
    
    /**
     * Changing snowman's name.
     * 
     * @param   newName The new name being assigned to the Snowman.
     */
    public void changeName(String newName){
        name = newName;
    }
    
     /**
     * Mutator for snowman's build date.
     * 
     * @param   newDate1    The date the snowman was built.
     */
    public void changeBuildDay(double newDate1){
        buildDay = newDate1;
    }
    
    /**
     * Mutator for snowman's melt date.
     * 
     * @param   newDate2    The date the snowman melts.
     */
    public void changeMeltDay(double newDate2){
        meltDay = newDate2;
    }
    
    /**
     * Accesor for snowman's build day.
     * 
     * @return  buildDay    the date snowman was built
     */
    public double getBuildDay(){
      return buildDay; 
    }
    
    /**
     * Accessor for snowman's melt day.
     * 
     * @return  meltDay The snowman's melt day.
     */
    public double getMeltDay(){
      return meltDay; 
    }
    
    /**
     * Calculating the number of days the snowman has lived.
     * 
     * @param   daysLived   The number of days the snowman has lived.
     * @return  daysLived   
     */
    public double getDaysLived(){
    double daysLived = meltDay - buildDay;
    return daysLived;
}

 /**
 * Formula that can calculate the volume of a sphere.
* 
* @param   diameter   The diameter of a sphere.
* @param   radius  The radius of a sphere.
* @param   volume  The volume of a sphere.
*/
public void volume(double diameter){
    double radius = diameter/2;
    double volume = (4.0/3.0) * Math.PI * Math.pow(radius, 3); 
    }
    
    /**
     * Mutator for the 3 diameters
     * 
     * @param   newHeadD    Local variable that holds the head's diameter.
     * @param   newMiddleD    Local variable that holds the middle's diameter.
     * @param   newBottomD    Local variable that holds the bottoms's diameter.
     */
    public void changeDiam(double newHeadD,double newMiddleD, double newBottomD){
    headDiameter = newHeadD;
    middleDiameter = newMiddleD;
    bottomDiameter = newBottomD;}    
    
   /**
    * Calculating the volume for the head sphere and returning the value.
    * 
    * @param    radius1 The head's radius
    * @param    x The volume of the head.
    * @return    x  The volume of the head. 
    */
    public double headTotal(){
   double radius1 = headDiameter/2;
    
   double x = (4.0/3.0) * Math.PI * Math.pow(radius1, 3);
    
 return x;
}

/**
    * Calculating the volume for the middle sphere and returning the value.
    * 
    * @param    radius2 The middle's radius
    * @param    y The volume of the middle.
    * @return    y  The volume of the middle. 
    */
public double middleTotal(){
   double radius2 = middleDiameter/2;
    
   double y = (4.0/3.0) * Math.PI * Math.pow(radius2, 3);
   
    return y;
}
  
/**
    * Calculating the volume for the bottom sphere and returning the value.
    * 
    * @param    radius2 The bottom's radius
    * @param    z The volume of the bottom.
    * @return    z  The volume of the bottom. 
    */
public double bottomTotal(){
   double radius3 = bottomDiameter/2;
    
   double z = (4.0/3.0) * Math.PI * Math.pow(radius3, 3);
    
    return z;
}

/**
 * Adding all of the values of the seperate volumes together.
 * 
 * @param   xyz Head diameter, middle diameter, and bottom diameter added together.
 * @return  xyz
 */
public double volumeTotal(){

 double xyz = headTotal() + middleTotal() + bottomTotal();   
    
 return xyz;
}

    public String speak(){
    String speak = "What's a snowman's favorite seasoning? Chilly flakes!".replace("a","aa").replace("e","ee").replace("i","ii").replace("o","oo");
    return speak;
}
}
