package cs146;

/**
 * Partition methods used by QuickSort.
 *
 * Lomuto partition:
 *  - pivot is the last element (arr[high])
 *  - returns the final index of the pivot
 *
 * Hoare partition:
 *  - pivot is the first element (arr[low])
 *  - returns an index j such that:
 *      arr[low..j] <= pivot and arr[j+1..high] >= pivot (in general)
 *    (pivot itself is NOT guaranteed to end at j)
 */
public final class Partitions {

    private Partitions() {
        // Utility class: prevent instantiation
    }

    /**
     * Lomuto partition scheme.
     *
     * @param arr  array to partition
     * @param low  start index (inclusive)
     * @param high end index (inclusive) -> pivot = arr[high]
     * @return pivot's final index, or -1 if range is empty/invalid (e.g., empty array)
     */
    public static int lomutoPartition(int[] arr, int low, int high) {
        if (arr == null) throw new IllegalArgumentException("arr cannot be null");
        if (low < 0 || high >= arr.length) throw new IllegalArgumentException("index out of bounds");
        if (low > high) return -1; // empty range (useful for empty array tests)

        int pivot = arr[high];
        int i = low - 1; // i tracks the end of the "<= pivot" region

        // Move through the array and expand the <= pivot region when needed
        for (int j = low; j <= high - 1; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }

        // Place pivot into its final position: right after the <= pivot region
        swap(arr, i + 1, high);
        return i + 1;
    }

    /**
     * Hoare partition scheme.
     *
     * @param arr  array to partition
     * @param low  start index (inclusive) -> pivot = arr[low]
     * @param high end index (inclusive)
     * @return partition index j, or -1 if range is empty/invalid
     */
    public static int hoarePartition(int[] arr, int low, int high) {
        if (arr == null) throw new IllegalArgumentException("arr cannot be null");
        if (low < 0 || high >= arr.length) throw new IllegalArgumentException("index out of bounds");
        if (low > high) return -1; // empty range

        int pivot = arr[low];
        int i = low - 1;
        int j = high + 1;

        while (true) {
            // Move i right until arr[i] >= pivot
            do {
                i++;
            } while (arr[i] < pivot);

            // Move j left until arr[j] <= pivot
            do {
                j--;
            } while (arr[j] > pivot);

            // If pointers cross, j is the partition index
            if (i >= j) {
                return j;
            }

            // Swap out-of-place values
            swap(arr, i, j);
        }
    }

    // Helper swap method
    private static void swap(int[] arr, int x, int y) {
        if (x == y) return;
        int tmp = arr[x];
        arr[x] = arr[y];
        arr[y] = tmp;
    }
}