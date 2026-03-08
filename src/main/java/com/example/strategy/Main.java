import java.util.Random;

public class Main {

    private static final int SMALL_SIZE = 30;
    private static final int LARGE_SIZE = 100_000;
    private static final int WARMUP_RUNS = 3;

    public static void main(String[] args) {
        SortingStrategy[] strategies = { new MergeSort(), new HeapSort(), new ShellSort() };
        Sorter sorter = new Sorter(strategies[0]);

        Random rng = new Random(42);
        int[] smallData = generateRandomArray(SMALL_SIZE, rng);
        int[] largeData = generateRandomArray(LARGE_SIZE, rng);

        System.out.println("Warming up JVM...");
        for (int w = 0; w < WARMUP_RUNS; w++)
            for (SortingStrategy s : strategies) { sorter.setStrategy(s); sorter.sortAndMeasure(largeData); }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("  Algorithm Performance Comparison");
        System.out.println("=".repeat(60));

        runExperiment(sorter, strategies, "SMALL", smallData);
        runExperiment(sorter, strategies, "LARGE", largeData);

        System.out.println("=".repeat(60));
    }

    private static void runExperiment(Sorter sorter, SortingStrategy[] strategies, String label, int[] data) {
        System.out.printf("%n  [%s ARRAY — %,d elements]%n", label, data.length);
        System.out.println("  " + "-".repeat(48));
        System.out.printf("  %-16s %15s %15s%n", "Algorithm", "Time (ms)", "Time (ns)");
        System.out.println("  " + "-".repeat(48));

        SortResult fastest = null;
        for (SortingStrategy strategy : strategies) {
            sorter.setStrategy(strategy);
            SortResult result = sorter.sortAndMeasure(data);
            System.out.printf("  %-16s %15.4f %15,d%n",
                result.getAlgorithmName(), result.getElapsedMilliseconds(), result.getElapsedNanoseconds());

            if (!isSorted(result.getSortedArray()))
                System.out.printf("  *** ERROR: %s produced an unsorted result!%n", result.getAlgorithmName());

            if (fastest == null || result.getElapsedNanoseconds() < fastest.getElapsedNanoseconds())
                fastest = result;
        }

        System.out.println("  " + "-".repeat(48));
        if (fastest != null) System.out.printf("  Fastest: %s%n", fastest.getAlgorithmName());

        if (data.length <= 30) {
            sorter.setStrategy(strategies[0]);
            int[] sample = sorter.sortAndMeasure(data).getSortedArray();
            System.out.print("  Sorted : [");
            for (int i = 0; i < sample.length; i++) {
                System.out.print(sample[i]);
                if (i < sample.length - 1) System.out.print(", ");
            }
            System.out.println("]");
        }
    }

    private static int[] generateRandomArray(int size, Random rng) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) arr[i] = rng.nextInt(1_000_000);
        return arr;
    }

    private static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) if (arr[i] < arr[i - 1]) return false;
        return true;
    }
}
