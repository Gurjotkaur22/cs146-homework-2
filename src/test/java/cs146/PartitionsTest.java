package cs146;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PartitionsTest {

    // Arrays from the homework screenshot
    private static final int[] SORTED = {10, 17, 19, 21, 44, 55, 57, 63, 65, 67};
    private static final int[] UNSORTED = {84, 3, 7, 1, 9, 6, 2, 5};

    // ---------- Lomuto Tests ----------

    @Test
    void lomuto_sortedArray() {
        int[] arr = SORTED.clone();
        int pivotIndex = Partitions.lomutoPartition(arr, 0, arr.length - 1);

        // Lomuto uses pivot = last element = 67, in sorted array pivot stays at end
        assertEquals(arr.length - 1, pivotIndex);
        assertArrayEquals(SORTED, arr); // unchanged
    }

    @Test
    void lomuto_emptyArrayRange() {
        int[] arr = {};
        // Empty array => call with low=0, high=-1 => should return -1
        int pivotIndex = Partitions.lomutoPartition(arr, 0, -1);
        assertEquals(-1, pivotIndex);
        assertArrayEquals(new int[]{}, arr);
    }

    @Test
    void lomuto_unsortedArray_expectedLayout() {
        int[] arr = UNSORTED.clone();
        int pivotIndex = Partitions.lomutoPartition(arr, 0, arr.length - 1);

        // Pivot = last element = 5
        // Expected result after Lomuto partition around 5:
        // [3, 1, 2, 5, 9, 6, 7, 84]
        assertEquals(3, pivotIndex);
        assertArrayEquals(new int[]{3, 1, 2, 5, 9, 6, 7, 84}, arr);
    }

    // ---------- Hoare Tests ----------

    @Test
    void hoare_sortedArray() {
        int[] arr = SORTED.clone();
        int j = Partitions.hoarePartition(arr, 0, arr.length - 1);

        // Hoare uses pivot = first element = 10 (smallest).
        // For sorted ascending, it should return low (0), and array unchanged.
        assertEquals(0, j);
        assertArrayEquals(SORTED, arr);
    }

    @Test
    void hoare_emptyArrayRange() {
        int[] arr = {};
        int j = Partitions.hoarePartition(arr, 0, -1);
        assertEquals(-1, j);
        assertArrayEquals(new int[]{}, arr);
    }

    @Test
    void hoare_unsortedArray_expectedLayout() {
        int[] arr = UNSORTED.clone();
        int j = Partitions.hoarePartition(arr, 0, arr.length - 1);

        // Pivot = first element = 84
        // One swap happens: 84 swaps with 5
        // Final array becomes: [5, 3, 7, 1, 9, 6, 2, 84]
        // Hoare returns j = 6 for this case.
        assertEquals(6, j);
        assertArrayEquals(new int[]{5, 3, 7, 1, 9, 6, 2, 84}, arr);
    }
}