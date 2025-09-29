public class prob2 {
    public static void main(String[] args) {
        int[] arr = {-5, 3, -2, 7, -1, 4, 6, -3};
        arr = removeNegatives(arr);

        System.out.println("Array after removing negatives:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    public static int[] removeNegatives(int[] arr) {
        int[] temp = new int[arr.length];
        int j = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= 0) {
                temp[j++] = arr[i];
            }
        }

        int[] result = new int[j];
        System.arraycopy(temp, 0, result, 0, j);
        return result;
    }
}
