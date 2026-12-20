public class UniqueWordLength {
    public static void main(String[] args) {
        String[] words = args.length > 0 ? args : new String[]{
                "apple", "banana", "apple", "pear", "orange", "banana", "pear"
        };

        HashKeeper<String> uniqueWords = new HashKeeper<>(8);
        for (String word : words) {
            uniqueWords.add(word);
        }

        int totalLength = 0;
        for (String word : uniqueWords) {
            totalLength += word.length();
        }

        System.out.println("Original word count: " + words.length);
        System.out.println("Unique words: [" + uniqueWords + "]");
        System.out.println("Unique word count: " + uniqueWords.size());
        System.out.println("Total unique word length: " + totalLength);
    }
}
