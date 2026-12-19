import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/*
 * Above-Average Words
 *
 * Write a method that accepts an ArrayList of words and returns a
 * HashSet containing only the unique words whose lengths are strictly
 * greater than the average length of all UNIQUE words.
 *
 * 1. Use a loop to add all the words to a HashSet.
 * 2. Use an enhanced for loop to calculate the average word length
 *    of the unique words. Be careful to avoid integer division!
 * 3. Use an Iterator and its remove() method to remove all words
 *    whose lengths are less than or equal to the average.
 * 4. Return the HashSet you created in step 1.
 *
 * Assume the input list contains at least one word.
 * Do not modify the original ArrayList or create a second HashSet.
 */

public class AboveAverageWords {

    public static HashSet<String> aboveAverageWords(ArrayList<String> words) {
        HashSet<String> unique = new HashSet<>();
        for (String word : words) {
            unique.add(word);
        }
        if (unique.isEmpty()) {
            return unique;
        }

        long totalLetters = 0;
        for (String word : unique) {
            totalLetters += word.length();
        }
        double average = (double) totalLetters / unique.size();

        Iterator<String> iterator = unique.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().length() <= average) {
                iterator.remove();
            }
        }
        return unique;
    }

    public static void main(String[] args) {

        ArrayList<String> words1 = new ArrayList<>(Arrays.asList(
            "cat", "elephant", "dog", "cat", "tiger",
            "elephant", "butterfly", "dog"));
        System.out.println(aboveAverageWords(words1));
        // Expected: [elephant, butterfly]

        ArrayList<String> words2 = new ArrayList<>(Arrays.asList(
            "a", "cat", "apple", "apple"));
        System.out.println(aboveAverageWords(words2));
        // Expected: [apple]

        ArrayList<String> words3 = new ArrayList<>(Arrays.asList(
            "red", "blue", "green", "yellow"));
        System.out.println(aboveAverageWords(words3));
        // Expected: [green, yellow]

        ArrayList<String> words4 = new ArrayList<>(Arrays.asList(
            "cat", "dog", "pig", "cat"));
        System.out.println(aboveAverageWords(words4));
        // Expected: []

        ArrayList<String> words5 = new ArrayList<>(Arrays.asList(
            "hello", "hello", "hello"));
        System.out.println(aboveAverageWords(words5));
        // Expected: []

        // Note: HashSet elements may be printed in any order.
    }
}
