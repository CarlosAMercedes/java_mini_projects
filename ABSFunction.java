
public class ABSFunction
{
    public static void main(String[] args){
        double x = 5.0;
        int y = 15;
        
        System.out.print("|(x+3y^2)^3| = ");
        double y2 = (Math.pow(y,2));
        double xy = ((x + 3*y2));
        double xy2 = (Math.pow(xy,3));
        double xy3 = (Math.abs(xy2));
        System.out.print(xy2);
    }
}
