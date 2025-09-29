
public class A {
    public static void main(String[] args) {
        int[] arrA = new int[5];
        
        for (int i = 0, num = 1; i < arrA.length; i++, num += 2) {
            arrA[i] = num * num;
        }
        
        System.out.println("Array (a):");
        for (int num : arrA) {
            System.out.print(num + " ");
        }
    }
}






