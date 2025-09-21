package edu.aitu.dsa.algos;

import edu.aitu.dsa.metrics.Metrics;
import java.util.Arrays;

public class DeterminesticSelect {
    public static int select(int[] a, int k, Metrics m) {
        if (k < 0 || k >= a.length) throw new IllegalArgumentException("k out of bounds");
        return select(a, 0, a.length - 1, k, m, 1);
    }

    private static int select(int[] a, int l, int r, int kIndex, Metrics m, int depth) {
        m.touchDepth(depth);
        if (l == r) return a[l];
        int pivot = medianOfMedians(a, l, r, m);
        int[] pr = partition(a, l, r, pivot, m);
        if (kIndex < pr[0]) return select(a, l, pr[0] - 1, kIndex, m, depth + 1);
        if (kIndex <= pr[1]) return pivot;
        return select(a, pr[1] + 1, r, kIndex, m, depth + 1);
    }

    private static int[] partition(int[] a, int l, int r, int pivot, Metrics m) {
        int i = l, lt = l, gt = r;
        while (i <= gt) {
            m.comparisons++;
            if (a[i] < pivot) swap(a, lt++, i++);
            else if (a[i] > pivot) swap(a, i, gt--);
            else i++;
        }
        return new int[]{lt, gt};
    }

    private static int medianOfMedians(int[] a, int l, int r, Metrics m) {
        int n = r - l + 1;
        if (n <= 5) {
            Arrays.sort(a, l, r + 1);
            return a[l + n / 2];
        }
        int groups = (int) Math.ceil(n / 5.0);
        for (int i = 0; i < groups; i++) {
            int start = l + i * 5;
            int end = Math.min(start + 4, r);
            Arrays.sort(a, start, end + 1);
            int median = start + (end - start) / 2;
            swap(a, l + i, median);
        }
        return select(a, l, l + groups - 1, l + groups / 2, m, 0);
    }

    private static void swap(int[] a, int i, int j) {
        int t = a[i]; a[i] = a[j]; a[j] = t;
    }
}
