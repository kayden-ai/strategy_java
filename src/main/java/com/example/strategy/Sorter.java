public class Sorter {
    private SortingStrategy strategy;

    public Sorter(SortingStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(SortingStrategy strategy) {
        this.strategy = strategy;
    }

    public SortResult sortAndMeasure(int[] arr) {
        int[] copy = arr.clone();
        long start = System.nanoTime();
        strategy.sort(copy);
        long elapsed = System.nanoTime() - start;
        return new SortResult(strategy.getName(), copy, elapsed);
    }
}
