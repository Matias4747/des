package edu.aitu.dsa.cli;

import edu.aitu.dsa.algos.DeterminesticSelect;
import edu.aitu.dsa.algos.MergeSort;
import edu.aitu.dsa.algos.QuickSort;
import edu.aitu.dsa.algos.ClosestPair;
import edu.aitu.dsa.metrics.Metrics;
import edu.aitu.dsa.util.CSVWriter;

import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class Main {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: <algo> <n> <trials> [csvPath]");
            System.out.println("  algo: mergesort | quicksort | select | closest");
            return;
        }
        String algo = args[0];
        int n = Integer.parseInt(args[1]);
        int trials = Integer.parseInt(args[2]);
        Path csv = args.length >= 4 ? Path.of(args[3]) : null;

        List<String> header = switch (algo) {
            case "closest" -> List.of("trial","n","time_ms","comparisons","allocations","depth","distance");
            default -> List.of("trial","n","time_ms","comparisons","swaps","allocations","depth");
        };

        try (CSVWriter writer = csv != null ? new CSVWriter(csv, header) : null) {
            for (int t = 1; t <= trials; t++) {
                Metrics m = new Metrics();
                long start, elapsed;
                switch (algo) {
                    case "mergesort" -> {
                        int[] a = randArray(n);
                        start = System.nanoTime();
                        MergeSort.sort(a, m);
                        elapsed = System.nanoTime() - start;
                        if (writer != null) writer.writeRow(List.of(t, n, elapsed/1e6, m.comparisons, m.swaps, m.allocations, m.maxDepth));
                    }
                    case "quicksort" -> {
                        int[] a = randArray(n);
                        start = System.nanoTime();
                        QuickSort.sort(a, m);
                        elapsed = System.nanoTime() - start;
                        if (writer != null) writer.writeRow(List.of(t, n, elapsed/1e6, m.comparisons, m.swaps, m.allocations, m.maxDepth));
                    }
                    case "select" -> {
                        int[] a = randArray(n);
                        int k = n/2;
                        start = System.nanoTime();
                        int val = DeterminesticSelect.select(a, k, m);
                        elapsed = System.nanoTime() - start;
                        if (writer != null) writer.writeRow(List.of(t, n, elapsed/1e6, m.comparisons, m.swaps, m.allocations, m.maxDepth));
                        System.out.println("kth="+k+" value="+val);
                    }
                    case "closest" -> {
                        ClosestPair.Point[] pts = randPoints(n);
                        start = System.nanoTime();
                        ClosestPair.Pair pair = ClosestPair.closest(pts, m);
                        elapsed = System.nanoTime() - start;
                        double dist = pair == null ? Double.NaN : pair.dist();
                        if (writer != null) writer.writeRow(List.of(t, n, elapsed/1e6, m.comparisons, m.allocations, m.maxDepth, dist));
                    }
                    default -> { /* no-op */ }
                }
            }
        }
    }

    private static int[] randArray(int n) {
        ThreadLocalRandom rnd = ThreadLocalRandom.current();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = rnd.nextInt();
        return a;
    }

    private static ClosestPair.Point[] randPoints(int n) {
        ThreadLocalRandom rnd = ThreadLocalRandom.current();
        ClosestPair.Point[] p = new ClosestPair.Point[n];
        for (int i = 0; i < n; i++) p[i] = new ClosestPair.Point(rnd.nextDouble(), rnd.nextDouble());
        return p;
    }
}
