package toko;

import toko.sort.Sorter;

import java.util.Arrays;
import java.util.Comparator;

import static toko.testkit.T.assertEquals;

public class SorterTest {
    public static void testMergeSortAngka() {
        Integer[] a = {5, 2, 9, 1, 7};
        Sorter.mergeSort(a, Comparator.naturalOrder());
        assertEquals("[1, 2, 5, 7, 9]", Arrays.toString(a));
    }

    public static void testBubbleSortAngka() {
        Integer[] a = {3, 1, 2};
        Sorter.bubbleSort(a, Comparator.naturalOrder());
        assertEquals("[1, 2, 3]", Arrays.toString(a));
    }

    public static void testBubbleSortTerbalik() {
    Integer[] a = {3, 2, 1};
    Sorter.bubbleSort(a, Comparator.naturalOrder());
    assertEquals("[1, 2, 3]", Arrays.toString(a));
    }
}
