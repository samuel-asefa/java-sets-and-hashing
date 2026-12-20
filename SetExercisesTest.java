import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class SetExercisesTest {
    public static void main(String[] args) {
        // Counting the repeated "a" would pull the mean below "cat".
        checkWords(List.of("a", "a", "cat", "apple"), Set.of("apple"));
        checkWords(List.of("red", "blue", "green", "yellow"), Set.of("green", "yellow"));
        checkWords(List.of("cat", "dog", "cat"), Set.of());
        checkWords(List.of(), Set.of());

        // Each student should appear once, in Thursday's order.
        checkRosters(new int[]{31, 18, 42, 18, 56}, new int[]{56, 77, 18, 56, 31},
                List.of(56, 18, 31));
        checkRosters(new int[]{12, 12}, new int[]{12, 12, 12}, List.of(12));
        checkRosters(new int[]{14, 22}, new int[]{35, 41}, List.of());
        checkRosters(new int[]{}, new int[]{18}, List.of());
        checkRosters(new int[]{18}, new int[]{}, List.of());
        System.out.println("Set exercise tests passed");
    }

    private static void checkWords(List<String> words, Set<String> expected) {
        var input = new ArrayList<>(words);
        var actual = AboveAverageWords.aboveAverageWords(input);
        if (!input.equals(words)) {
            throw new AssertionError("Input changed from " + words + " to " + input);
        }
        if (!actual.equals(expected)) {
            throw new AssertionError("Expected words " + expected + " but got " + actual);
        }
    }

    private static void checkRosters(int[] tuesday, int[] thursday, List<Integer> expected) {
        var actual = RehearsalRosters.findStudentsAtBoth(tuesday, thursday);
        if (!actual.equals(expected)) {
            throw new AssertionError("Expected call order " + expected + " but got " + actual);
        }
    }
}
