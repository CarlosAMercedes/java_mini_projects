public class loopsOne {

    public static long productOfEvens() {
        long product = 1;
        for (int i = 2; i <= 100; i += 2) {
            product *= i;
        }
        return product;
    }

    public static int sumOfSquares() {
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum += i * i;
        }
        return sum;
    }

    public static void printBetween(int a, int b) {
        int i = a + 1;
        while (i < b) {
            System.out.println(i);
            i++;
        }
    }

    public static void countLetters(String str) {
        int[] count = new int[26];
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (Character.isLetter(ch)) {
                ch = Character.toLowerCase(ch);
                count[ch - 'a']++;
            }
        }

        for (int i = 0; i < 26; i++) {
            if (count[i] > 0) {
                System.out.println((char)(i + 'a') + ": " + count[i]);
            }
        }
    }

    public static int sumIJ() {
        int[] iSet = {1, 2, 3, 4, 5};
        int[] jSet = {9, 4, 1};
        int total = 0;

        for (int i = 0; i < iSet.length; i++) {
            for (int j = 0; j < jSet.length; j++) {
                total += iSet[i] + 2 * jSet[j];
            }
        }

        return total;
    }
}
