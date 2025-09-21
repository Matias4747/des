package edu.aitu.dsa.algos;

import edu.aitu.dsa.metrics.Metrics;
import static edu.aitu.dsa.util.SortUtils.insertionSort;

public class MergeSort {
    private static final int CUTOFF = 16;

    public static void sort(int[] a, Metrics m) {
        int[] buf = new int[a.length];
        m.allocations += a.length;
        sort(a, buf, 0, a.length - 1, m, 1);
    }

    private static void sort(int[] a, int[] buf, int l, int r, Metrics m, int depth) {
        m.touchDepth(depth);
        if (r - l + 1 <= CUTOFF) {
            insertionSort(a, l, r, m);
            return;
        }
        int mid = (l + r) >>> 1;
        sort(a, buf, l, mid, m, depth + 1);
        sort(a, buf, mid + 1, r, m, depth + 1);
        merge(a, buf, l, mid, r, m);
    }

    private static void merge(int[] a, int[] buf, int l, int mid, int r, Metrics m) {
        int i = l, j = mid + 1, k = l;
        while (i <= mid && j <= r) {
            m.comparisons++;
            if (a[i] <= a[j]) buf[k++] = a[i++]; else buf[k++] = a[j++];
        }
        while (i <= mid) buf[k++] = a[i++];
        while (j <= r) buf[k++] = a[j++];
        for (int t = l; t <= r; t++) a[t] = buf[t];
    }
}
