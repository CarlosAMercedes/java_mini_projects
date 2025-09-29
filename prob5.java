import java.util.ArrayList;

public class prob5 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(4);
        list.add(3);
        list.add(2);
        list.add(10);
        list.add(1);
        list.add(5);
        list.add(9);

        sortArray(list);

        System.out.println("ArrayList sorted in decreasing order:");
        for (int num : list) {
            System.out.print(num + " ");
        }
    }

    public static void sortArray(ArrayList<Integer> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(j) > list.get(maxIndex)) {
                    maxIndex = j;
                }
            }
            int temp = list.get(maxIndex);
            list.set(maxIndex, list.get(i));
            list.set(i, temp);
        }
    }
}

