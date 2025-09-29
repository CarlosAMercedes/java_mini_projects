import java.util.Scanner;

public class Four {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        double x = 0;
        double s = 1.0 / (1 + n * n);

        while (s > 0.01) {
            x = x + s;
            n++;
            s = 1.0 / (1 + n * n);
        }

        System.out.println("Final sum: " + x);
    }
}
