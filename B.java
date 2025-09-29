public class B {
    public static void main(String[] args) {
        int[] arrB = new int[10];
        
        arrB[0] = 1;
        arrB[1] = 1;
        
        for (int i = 2; i < arrB.length; i++) {
            arrB[i] = arrB[i - 1] + arrB[i - 2];
        }
        
        System.out.println("Array (b):");
        for (int num : arrB) {
            System.out.print(num + " ");
        }
    }
}
