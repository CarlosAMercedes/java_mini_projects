import java.util.ArrayList;

public class prob3 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(-5);
        list.add(3);
        list.add(-2);
        list.add(7);
        list.add(-1);
        list.add(4);
        list.add(6);
        list.add(-3);

        removeNegatives(list);

        System.out.println("ArrayList after removing negatives:");
        for (int num : list) {
            System.out.print(num + " ");
        }
    }

    public static void removeNegatives(ArrayList<Integer> list) {
        list.removeIf(n -> n < 0);
    }
}
