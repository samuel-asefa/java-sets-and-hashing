import java.io.*;
import java.util.*;

/*  HashExperiment was Created by Chris Haver
    implemented with the help of GPT-5.1 for the
    purpose of facilitating tests of Hash Functions
*/

public class HashExperiment {

    public static final int HASH_ARRAY_SIZE = 250;

    public static void main(String[] args) {
        try {
            List<BookRecordHashed> books = loadBooksFromCSV("best-selling-books.csv");

            int[] freq = new int[HASH_ARRAY_SIZE];

            // Hash into buckets
            for (BookRecordHashed b : books) {
                int index = Math.floorMod(b.hashCode(), freq.length);

                freq[index]++;
            }

            // Analyze
            int totalCollisions = 0;
            int bucketsWithMoreThanOne = 0;
            int sumInCollidingBuckets = 0;

            int maxBucketSize = 0;
            int maxBucketIndex = -1;

            for (int i = 0; i < freq.length; i++) {
                int count = freq[i];

                if (count > 1) {
                    bucketsWithMoreThanOne++;
                    sumInCollidingBuckets += count;
                    totalCollisions += (count - 1);
                }

                if (count > maxBucketSize) {
                    maxBucketSize = count;
                    maxBucketIndex = i;
                }
            }

            double avg = (bucketsWithMoreThanOne == 0)
                    ? 0
                    : (double) sumInCollidingBuckets / bucketsWithMoreThanOne;

            // Print stats
            System.out.println("----- HASH ANALYSIS (BookRecordHashed) -----");
            System.out.println("Total books: " + books.size());
            System.out.println("Total collisions: " + totalCollisions);
            System.out.println("Buckets with >1 book: " + bucketsWithMoreThanOne);
            System.out.println("Average books per colliding bucket: " + avg);
            System.out.println("Max bucket size: " + maxBucketSize + " (at index " + maxBucketIndex + ")");

            // Print books in the largest collision bucket
            System.out.println("\n=== Books in the fullest bucket (" + maxBucketIndex + ") ===");
            for (BookRecordHashed b : books) {
                int h = Math.floorMod(b.hashCode(), freq.length);
                if (h == maxBucketIndex) {
                    System.out.println(" - " + b.title() + " by " + b.author() + " (" + b.publishedYear() + ")");
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Loads the CSV into a list of BookRecordHashed objects.
     */
    public static List<BookRecordHashed> loadBooksFromCSV(String filename) throws IOException {
        List<BookRecordHashed> list = new ArrayList<>();
        String line;
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                String title = values[0].trim();
                String author = values[1].trim();
                String language = values[2].trim();
                int publishedYear = Integer.parseInt(values[3].trim());
                int salesInMillions = Integer.parseInt(values[4].trim());

                String genre = "";
                if (values.length > 5) {
                    genre = values[5].trim();
                }

                list.add(new BookRecordHashed(title, author, language, publishedYear, salesInMillions, genre));
            }
        }
        return list;
    }
}
