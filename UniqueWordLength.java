import java.util.HashSet;

public class UniqueWordLength {
    public static void main(String[] args) {

        String[] words = {"apple", "banana", "apple", "pear",
                          "orange", "banana", "pear"};

        HashSet<String> uniqueWords = new HashSet<>();

        // Add words to the set (duplicates are rejected)
        for (String word : words) {
            uniqueWords.add(word);
        }

        // Find the total length of all unique words
        int totalLength = 0;

        // NOTE: a for each loop will go through all words in
        //       the Set (in no predictable order)
        for (String word : uniqueWords) {
            totalLength += word.length();
        }

        System.out.println("Original word count: " + words.length);
        System.out.println("Unique words: " + uniqueWords);
        System.out.println("Unique word count: " + uniqueWords.size());
        System.out.println("Total unique word length: " + totalLength);
    }
}
