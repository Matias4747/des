package edu.aitu.dsa.algos;

import edu.aitu.dsa.metrics.Metrics;
import edu.aitu.dsa.util.SortUtils;
import java.util.concurrent.ThreadLocalRandom;

public class QuickSort {
    private static final int CUTOFF = 16;

    public static void sort(int[] a, Metrics m) {
        SortUtils.shuffle(a);
        sort(a, 0, a.length - 1, m, 1);
    }

    private static void sort(int[] a, int l, int r, Metrics m, int depth) {
        while (l < r) {
            m.touchDepth(depth);
            if (r - l + 1 <= CUTOFF) {
                SortUtils.insertionSort(a, l, r, m);
                return;
            }
            int p = partitionRandom(a, l, r, m);
            if (p - l < r - p) {
                sort(a, l, p - 1, m, depth + 1);
                l = p + 1;
            } else {
                sort(a, p + 1, r, m, depth + 1);
                r = p - 1;
            }
        }
    }

    private static int partitionRandom(int[] a, int l, int r, Metrics m) {
        int i = ThreadLocalRandom.current().nextInt(l, r + 1);
        int pivot = a[i];
        swap(a, i, r);
        int store = l;
        for (int j = l; j < r; j++) {
            m.comparisons++;
            if (a[j] < pivot) { swap(a, j, store); m.swaps++; store++; }
        }
        swap(a, store, r); m.swaps++;
        return store;
    }
    private static void swap(int[] a, int i, int j) {
        int t = a[i]; a[i] = a[j]; a[j] = t;
    }
}
