import java.util.Scanner;

public class Function {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the value for m (slope): ");
        double m = scanner.nextDouble();
        System.out.print("Enter the value for b (y-intercept): ");
        double b = scanner.nextDouble();
        
        double[][] points = new double[15][2];

        for (int x = 1; x <= 15; x++) {
            double y = m * x + b;
            points[x - 1][0] = x;
            points[x - 1][1] = y;
        }
        
        System.out.println("Function table (x, y):");
        System.out.println("x \t y");
        for (int i = 0; i < points.length; i++) {
            System.out.println((int) points[i][0] + " \t " + points[i][1]);
        }
    }
}
