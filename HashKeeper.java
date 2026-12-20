import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.StringJoiner;

public class HashKeeper<E> implements Iterable<E> {
    private static final Object DELETED = new Object();
    private static final double LOAD_FACTOR = 0.75;
    private Object[] table;
    private int size;
    private int modCount;

    public HashKeeper(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        table = new Object[capacity];
    }

    // Find the value or the first available slot along its probe sequence.
    private int findSlot(Object obj) {
        int index = Math.floorMod(obj.hashCode(), table.length);
        int firstDeleted = -1;
        for (int i = 0; i < table.length; i++) {
            Object value = table[index];
            if (value == null) {
                return firstDeleted >= 0 ? firstDeleted : index;
            }
            if (value == DELETED) {
                // Keep looking since a duplicate may be farther down the chain.
                if (firstDeleted < 0) {
                    firstDeleted = index;
                }
            } else if (value.equals(obj)) {
                return index;
            }
            index = (index + 1) % table.length;
        }
        return firstDeleted;
    }

    private boolean occupied(int index) {
        return index >= 0 && table[index] != null && table[index] != DELETED;
    }

    public boolean contains(E obj) {
        return occupied(findSlot(obj));
    }

    public boolean remove(E obj) {
        int index = findSlot(obj);
        if (!occupied(index)) {
            return false;
        }
        table[index] = DELETED;
        size--;
        modCount++;
        return true;
    }

    public void add(E obj) {
        int index = findSlot(obj);
        if (occupied(index)) {
            return;
        }
        if (size >= table.length * LOAD_FACTOR) {
            rehash();
            index = findSlot(obj);
        }
        table[index] = obj;
        size++;
        modCount++;
    }

    public void printBuckets() {
        StringJoiner buckets = new StringJoiner(" ");
        for (Object value : table) {
            buckets.add(value == null ? "_" : value == DELETED ? "@" : value.toString());
        }
        System.out.println(buckets);
    }

    // Visit live values in bucket order, skipping empty and deleted slots.
    @Override
    public Iterator<E> iterator() {
        return new Iterator<>() {
            private final int expectedModCount = modCount;
            private int index;

            @Override
            public boolean hasNext() {
                if (modCount != expectedModCount) {
                    throw new ConcurrentModificationException();
                }
                while (index < table.length && !occupied(index)) {
                    index++;
                }
                return index < table.length;
            }

            @Override
            @SuppressWarnings("unchecked")
            public E next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return (E) table[index++];
            }
        };
    }

    @Override
    public String toString() {
        StringJoiner values = new StringJoiner(", ");
        for (E value : this) {
            values.add(value.toString());
        }
        return values.toString();
    }

    public int size() {
        return size;
    }

    public void rehash() {
        Object[] oldTable = table;
        table = new Object[oldTable.length * 2];
        modCount++;
        for (Object value : oldTable) {
            if (value != null && value != DELETED) {
                table[findSlot(value)] = value;
            }
        }
    }

    public static void main(String[] args) {
        HashKeeper<Character> keeper = new HashKeeper<>(12);

        for (char letter : "HASHKEEPER".toCharArray()) {
            keeper.add(letter);
        }

        int size = keeper.size();
        System.out.println("Size check (expected 7, got " + size + ")");

        System.out.println("toString() (look for H, A, S, K, E, P, R once each) No particular order:");
        System.out.println(keeper);

        System.out.println("Buckets (expect 7 letters and 5 empty slots):");
        keeper.printBuckets();

        System.out.println("____ TESTS PART 2 _____");
        keeper.add('T');
        System.out.println("Remove H (expected true, got " + keeper.remove('H') + ")");
        System.out.println("Contains H after removal (expected false, got " + keeper.contains('H') + ")");
        System.out.println("Remove H again (expected false, got " + keeper.remove('H') + ")");
        System.out.println("Size after adding T and removing H (expected 7, got " + keeper.size() + ")");

        System.out.println("Contains T past tombstone (expected true, got " + keeper.contains('T') + ")");
        System.out.println("Remove T past tombstone (expected true, got " + keeper.remove('T') + ")");
        System.out.println("Contains T after removal (expected false, got " + keeper.contains('T') + ")");
        System.out.println("Final size (expected 6, got " + keeper.size() + ")");
        System.out.println(keeper);

        System.out.println("Buckets (expect 6 letters and 4 empty slots):");
        keeper.printBuckets();

        System.out.println("\n____ TESTS PART 3 _____");
        System.out.println("With load factor 0.75 should rehash after "+ ((12*0.75) - keeper.size())+" adds (expect 3.0)");

        // Add 4 more
        int x = 1;
        for (char letter : "LYUG".toCharArray()) {
            keeper.add(letter);
            System.out.println(x+" more, size = "+keeper.size());
            keeper.printBuckets();
            x++;
        }
        System.out.println("Verify all tombstones removed after rehash");
        System.out.println("Print after rehash:(expect 10 letters):");
        System.out.println(keeper);
        System.out.println("Quick Test After re-hash:   Remove and Add");
        System.out.println("Remove Y (expected true, got " + keeper.remove('Y') + ")");
        keeper.add('J');
        System.out.println("Buckets (expect 10 letters, one tombstone, and 13 empty slots.  Y gone, J present):");
        keeper.printBuckets();
    }
}
