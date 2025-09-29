import java.util.ArrayList;
/**
 * a program that reads a set of strings.
 *
 * @author Carlos Mercedes
 * @version 20250429
 */
public class Words
{
    private ArrayList<String> wordList;

    public Words() {
        wordList = new ArrayList<>();
    }

    public void addWord(String word) {
        if (!word.equalsIgnoreCase("QUIT")) {
            wordList.add(word);
        }
    }

    public int countWords() {
        return wordList.size();
    }

    public int countVowelStartWords() {
        int count = 0;
        for (String word : wordList) {
            char first = Character.toLowerCase(word.charAt(0));
            if ("aeiou".indexOf(first) != -1) {
                count++;
            }
        }
        return count;
    }

    public int countLongWords() {
        int count = 0;
        for (String word : wordList) {
            if (word.length() > 5) {
                count++;
            }
        }
        return count;
    }

    public String getLongestWord() {
        String longest = "";
        for (String word : wordList) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        return longest;
    }

    public String getShortestWord() {
        if (wordList.isEmpty()) return "";
        String shortest = wordList.get(0);
        for (String word : wordList) {
            if (word.length() < shortest.length()) {
                shortest = word;
            }
        }
        return shortest;
    }

    public void printSummary() {
        System.out.println("\n--- Word Summary ---");
        System.out.printf("Total words: %d\n", countWords());
        System.out.printf("Words starting with vowels: %d\n", countVowelStartWords());
        System.out.printf("Words with more than 5 letters: %d\n", countLongWords());
        System.out.printf("Longest word: %s\n", getLongestWord());
        System.out.printf("Shortest word: %s\n", getShortestWord());
    }
}
