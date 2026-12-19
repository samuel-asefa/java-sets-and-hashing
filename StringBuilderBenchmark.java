public class StringBuilderBenchmark {

    public static void main(String[] args) {
        int N = 160_000;

        System.out.println("Number of appends: " + N);
        benchmarkString(N);
        benchmarkStringBuilder(N);
    }

    public static void benchmarkString(int n) {
        long start = System.nanoTime();

        String s = "";
        for (int i = 0; i < n; i++) {
            s += (char) ('a' + i % 26);
        }

        long elapsed = System.nanoTime() - start;
        System.out.printf("String:        %.3f ms (length: %d)%n",
                          elapsed / 1_000_000.0, s.length());
    }

    public static void benchmarkStringBuilder(int n) {
        long start = System.nanoTime();

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append((char) ('a' + i % 26));
        }
        String s = sb.toString();

        long elapsed = System.nanoTime() - start;
        System.out.printf("StringBuilder: %.3f ms (length: %d)%n",
                          elapsed / 1_000_000.0, s.length());
    }
}
