package edu.aitu.dsa;

import edu.aitu.dsa.algos.ClosestPair;
import edu.aitu.dsa.algos.DeterminesticSelect;
import edu.aitu.dsa.algos.MergeSort;
import edu.aitu.dsa.algos.QuickSort;
import edu.aitu.dsa.metrics.Metrics;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import static org.junit.jupiter.api.Assertions.*;

public class AlgorithmsTest {

    @Test
    void mergesort_sorts() {
        int[] a = randomArray(10000);
        Metrics m = new Metrics();
        MergeSort.sort(a, m);
        assertTrue(isSorted(a));
        assertTrue(m.maxDepth > 0);
    }

    @Test
    void quicksort_sorts_and_depth_reasonable() {
        int[] a = randomArray(10000);
        Metrics m = new Metrics();
        QuickSort.sort(a, m);
        assertTrue(isSorted(a));
        assertTrue(m.maxDepth <= 2 * (int) (Math.log(a.length) / Math.log(2)) + 50);
    }

    @Test
    void select_matches_sorted() {
        int[] a = randomArray(5000);
        int[] b = a.clone();
        Arrays.sort(b);
        Metrics m = new Metrics();
        int k = a.length / 2;
        int sel = DeterminesticSelect.select(a, k, m);
        assertEquals(b[k], sel);
    }

    @Test
    void closest_pair_matches_bruteforce_small() {
        ThreadLocalRandom rnd = ThreadLocalRandom.current();
        ClosestPair.Point[] pts = new ClosestPair.Point[1000];
        for (int i = 0; i < pts.length; i++) pts[i] = new ClosestPair.Point(rnd.nextDouble(), rnd.nextDouble());
        Metrics m = new Metrics();
        ClosestPair.Pair fast = ClosestPair.closest(pts, m);
        double best = Double.POSITIVE_INFINITY;
        for (int i = 0; i < pts.length; i++)
            for (int j = i + 1; j < pts.length; j++) {
                double d = Math.hypot(pts[i].x()-pts[j].x(), pts[i].y()-pts[j].y());
                if (d < best) best = d;
            }
        assertEquals(best, fast.dist(), 1e-9);
    }

    private static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++) if (a[i] < a[i-1]) return false;
        return true;
    }
    private static int[] randomArray(int n) {
        Random r = new Random(42);
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = r.nextInt();
        return a;
    }
}
