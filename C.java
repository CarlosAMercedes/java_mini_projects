public class C {
    public static void main(String[] args) {
        int[][] arrC = new int[3][3];
        
        for (int i = 0; i < arrC.length; i++) {
            for (int j = 0; j < arrC[i].length; j++) {
                arrC[i][j] = (i + 1) * (j + 1) * 2;
            }
        }
        
        System.out.println("Array (c):");
        for (int[] row : arrC) {
            for (int num : row) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }
}
