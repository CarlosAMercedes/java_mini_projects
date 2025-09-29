import java.util.ArrayList;
import java.util.Scanner;
public class GroceryList {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> groceryList = new ArrayList<>();
        ArrayList<String> boughtItems = new ArrayList<>();
        String item;

        System.out.println("Enter grocery items. Type 'done' when you're finished adding items.");
        while (true) {
            System.out.print("Add an item: ");
            item = scanner.nextLine();
            if (item.equals("done")) {
                break;
            }
            groceryList.add(item);
        }

        System.out.println("Now start deleting items as you pick them up at the store.");
        while (true) {
            System.out.print("Enter item to delete (or type 'stop' to finish deleting): ");
            item = scanner.nextLine();
            if (item.equals("stop")) {
                break;
            }
            if (groceryList.contains(item)) {
                groceryList.remove(item);
                boughtItems.add(item);
                System.out.println(item + " has been bought.");
            } else {
                System.out.println(item + " is not on the list.");
            }
        }

        System.out.println("\nItems still on the list:");
        for (String remainingItem : groceryList) {
            System.out.println(remainingItem);
        }
        
        System.out.println("\nItems bought:");
        for (String boughtItem : boughtItems) {
            System.out.println(boughtItem);
        }
    }
}
