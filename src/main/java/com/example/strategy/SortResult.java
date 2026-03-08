public class SortResult {
    private final String algorithmName;
    private final int[] sortedArray;
    private final long elapsedNanoseconds;

    public SortResult(String algorithmName, int[] sortedArray, long elapsedNanoseconds) {
        this.algorithmName = algorithmName;
        this.sortedArray = sortedArray;
        this.elapsedNanoseconds = elapsedNanoseconds;
    }

    public String getAlgorithmName()      { return algorithmName; }
    public int[]  getSortedArray()        { return sortedArray; }
    public long   getElapsedNanoseconds() { return elapsedNanoseconds; }
    public double getElapsedMilliseconds(){ return elapsedNanoseconds / 1_000_000.0; }
}
