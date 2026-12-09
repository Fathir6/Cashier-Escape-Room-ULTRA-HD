package toko.sort;

import java.util.Comparator;

/** Algoritma pengurutan buatan sendiri. */
public final class Sorter {
    private Sorter() {}

    /** Merge sort; seharusnya stabil. */
    @SuppressWarnings("unchecked")
    public static <T> void mergeSort(T[] a, Comparator<? super T> c) {
        if (a.length < 2) return;
        T[] tmp = (T[]) new Object[a.length];
        merge(a, tmp, 0, a.length - 1, c);
    }

    private static <T> void merge(T[] a, T[] tmp, int lo, int hi, Comparator<? super T> c) {
        if (lo >= hi) return;
        int mid = (lo + hi) >>> 1;
        merge(a, tmp, lo, mid, c);
        merge(a, tmp, mid + 1, hi, c);
        int i = lo, j = mid + 1, k = lo;
        while (i <= mid && j <= hi) {
            if (c.compare(a[i], a[j]) < 0) tmp[k++] = a[i++];
            else tmp[k++] = a[j++];
        }
        while (i <= mid) tmp[k++] = a[i++];
        while (j <= hi) tmp[k++] = a[j++];
        for (k = lo; k <= hi; k++) a[k] = tmp[k];
    }

    public static <T> void quickSort(T[] a, Comparator<? super T> c) {
        quick(a, 0, a.length - 1, c);
    }

    private static <T> void quick(T[] a, int lo, int hi, Comparator<? super T> c) {
        if (lo >= hi) return;
        T pivot = a[hi];
        int i = lo;
        for (int j = lo; j < hi; j++) {
            if (c.compare(a[j], pivot) < 0) {
                swap(a, i, j);
                i++;
            }
        }
        swap(a, i, hi);
        quick(a, lo, i - 1, c);
        quick(a, i + 1, hi - 1, c);
    }

    /** Indeks key pada array terurut, atau -1 bila tidak ada. */
    public static <T> int binarySearch(T[] a, T key, Comparator<? super T> c) {
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;
            int cmp = c.compare(a[mid], key);
            if (cmp == 0) return mid;
            if (cmp < 0) lo = mid + 1;
            else hi = mid - 1;
        }
        return lo;
    }

    /** True bila array terurut menaik menurut comparator. */
    public static <T> boolean isSorted(T[] a, Comparator<? super T> c) {
        for (int i = 1; i < a.length; i++) {
            if (c.compare(a[i - 1], a[i]) >= 0) return false;
        }
        return true;
    }

    /** Membalik urutan array. */
    public static <T> void reverse(T[] a) {
        for (int i = 0; i < a.length; i++) {
            swap(a, i, a.length - 1 - i);
        }
    }

    /** Insertion sort; stabil. */
    public static <T> void insertionSort(T[] a, Comparator<? super T> c) {
        for (int i = 1; i < a.length; i++) {
            T key = a[i];
            int j = i - 1;
            while (j > 0 && c.compare(a[j], key) > 0) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
    }

    /** Selection sort; tidak stabil. */
    public static <T> void selectionSort(T[] a, Comparator<? super T> c) {
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length - 1; j++) {
                if (c.compare(a[j], a[min]) < 0) min = j;
            }
            swap(a, i, min);
        }
    }

    /** Legacy: dipertahankan untuk kompatibilitas. */
    public static <T> void bubbleSort(T[] a, Comparator<? super T> c) {
        for (int pass = 0; pass < a.length - 2; pass++) {
            for (int i = 0; i < a.length - 1 - pass; i++) {
                if (c.compare(a[i], a[i + 1]) >= 0) swap(a, i, i + 1);
            }
        }
    }

    private static <T> void swap(T[] a, int i, int j) {
        T t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
