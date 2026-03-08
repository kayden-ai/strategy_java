// Reference: https://www.geeksforgeeks.org/shellsort/
public class ShellSort implements SortingStrategy {

    @Override
    public String getName() { return "Shell Sort"; }

    @Override
    public void sort(int[] arr) {
        int n = arr.length, gap = 1;
        while (gap < n / 3) gap = gap * 3 + 1;

        while (gap >= 1) {
            for (int i = gap; i < n; i++) {
                int temp = arr[i], j = i;
                while (j >= gap && arr[j - gap] > temp) {
                    arr[j] = arr[j - gap];
                    j -= gap;
                }
                arr[j] = temp;
            }
            gap /= 3;
        }
    }
}
