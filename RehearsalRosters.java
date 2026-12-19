import java.util.ArrayList;
import java.util.HashSet;

public class RehearsalRosters {

    public static ArrayList<Integer> findStudentsAtBoth(int[] tuesday, int[] thursday) {

        ArrayList<Integer> callOrder = new ArrayList<>();

        HashSet<Integer> students = new HashSet<>();
        for (int id : tuesday) {
            students.add(id);
        }

        // Removing a match keeps each student in Thursday's order exactly once.
        for (int id : thursday) {
            if (students.remove(id)) {
                callOrder.add(id);
            }
        }

        return callOrder;
    }

    public static void main(String[] args) {
        int[] tuesday = {31, 18, 42, 18, 56};
        int[] thursday = {56, 77, 18, 56, 31, 90};
        System.out.println(findStudentsAtBoth(tuesday, thursday)); // [56, 18, 31]

        System.out.println(findStudentsAtBoth(new int[]{10, 20, 30}, new int[]{30, 20, 10})); // [30, 20, 10]
        System.out.println(findStudentsAtBoth(new int[]{12, 12}, new int[]{12, 12, 12}));     // [12]
        System.out.println(findStudentsAtBoth(new int[]{14, 22}, new int[]{35, 41}));         // []
        System.out.println(findStudentsAtBoth(new int[]{}, new int[]{18, 56}));               // []
        System.out.println(findStudentsAtBoth(new int[]{31, 42}, new int[]{}));               // []
        int[] tuesday2   = {41, 12, 73, 28, 54, 19, 86, 35, 62, 97};
        int[] thursday2  = {62, 90, 19, 41, 77, 62, 35, 88, 12, 54};
        System.out.println(findStudentsAtBoth(tuesday2, thursday2)); // [62, 19, 41, 35, 12, 54]

        int[] tuesday3   = {14, 22, 37, 45, 58, 22, 63, 79, 81, 96};
        int[] thursday3  = {33, 81, 22, 47, 81, 60, 22, 74, 96, 52};
        System.out.println(findStudentsAtBoth(tuesday3, thursday3)); // [81, 22, 96]
    }
}
