package edu.aitu.dsa.metrics;

public class Metrics {
    public long comparisons = 0;
    public long swaps = 0;
    public long allocations = 0;
    public int maxDepth = 0;

    public void touchDepth(int depth) {
        if (depth > maxDepth) maxDepth = depth;
    }
}
