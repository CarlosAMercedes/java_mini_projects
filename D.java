public class D {
    public static void main(String[] args) {
        int[][] arrD = new int[3][3];
        
        for (int i = 0; i < arrD.length; i++) {
            for (int j = 0; j < arrD[i].length; j++) {
                arrD[i][j] = (i == j) ? 1 : 0;
            }
        }
        
        System.out.println("Array (d):");
        for (int[] row : arrD) {
            for (int num : row) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }
}
