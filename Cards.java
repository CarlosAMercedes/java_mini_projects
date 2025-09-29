import java.util.ArrayList;
import java.util.Scanner;
public class Cards {
    String[] ranks = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
    String[] suits = {"Spades", "Hearts", "Clubs", "Diamonds"};
    ArrayList<String> deck = new ArrayList<>();
    
    public Cards() {
        for (String suit : suits) {
            for (String rank : ranks) {
                deck.add(rank + " of " + suit);
            }
        }
    }

    public void drawCards(int numCards) {
        shuffleDeck();
        System.out.println("Here are the " + numCards + " cards you asked for:");
        for (int i = 0; i < numCards; i++) {
            System.out.println(deck.get(i));
        }
    }

    private void shuffleDeck() {
        for (int i = 0; i < deck.size(); i++) {
            int randomIndex = (int)(Math.random() * deck.size());
            String temp = deck.get(i);
            deck.set(i, deck.get(randomIndex));
            deck.set(randomIndex, temp);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Cards cards = new Cards();
        
        System.out.print("How many cards would you like to draw? ");
        int numCards = scanner.nextInt();
        
        cards.drawCards(numCards);
    }
}