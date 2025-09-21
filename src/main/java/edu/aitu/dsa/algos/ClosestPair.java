package edu.aitu.dsa.algos;

import edu.aitu.dsa.metrics.Metrics;
import java.util.*;

public class ClosestPair {
    public static record Point(double x, double y) {}
    public static record Pair(Point a, Point b, double dist) {}

    public static Pair closest(Point[] pts, Metrics m) {
        Point[] byX = pts.clone();
        Arrays.sort(byX, Comparator.comparingDouble(p -> p.x));
        m.allocations += byX.length;
        Point[] byY = byX.clone();
        Arrays.sort(byY, Comparator.comparingDouble(p -> p.y));
        m.allocations += byY.length;
        return divide(byX, byY, 0, byX.length, m, 1);
    }

    private static Pair divide(Point[] byX, Point[] byY, int l, int r, Metrics m, int depth) {
        m.touchDepth(depth);
        int n = r - l;
        if (n <= 3) return brute(byX, l, r, m);

        int mid = l + n / 2;
        double midX = byX[mid].x;

        List<Point> leftY = new ArrayList<>(mid - l);
        List<Point> rightY = new ArrayList<>(r - mid);
        for (Point p : byY) {
            if (p.x < midX) leftY.add(p); else rightY.add(p);
        }

        Pair dl = divide(byX, leftY.toArray(new Point[0]), l, mid, m, depth + 1);
        Pair dr = divide(byX, rightY.toArray(new Point[0]), mid, r, m, depth + 1);
        Pair best = dl.dist <= dr.dist ? dl : dr;

        List<Point> strip = new ArrayList<>();
        for (Point p : byY) if (Math.abs(p.x - midX) < best.dist) strip.add(p);

        for (int i = 0; i < strip.size(); i++) {
            for (int j = i + 1; j < strip.size() && (strip.get(j).y - strip.get(i).y) < best.dist; j++) {
                double d = dist(strip.get(i), strip.get(j)); m.comparisons++;
                if (d < best.dist) best = new Pair(strip.get(i), strip.get(j), d);
            }
        }
        return best;
    }

    private static ClosestPair.Pair brute(Point[] byX, int l, int r, Metrics m) {
        double best = Double.POSITIVE_INFINITY;
        Point A = null, B = null;
        for (int i = l; i < r; i++)
            for (int j = i + 1; j < r; j++) {
                double d = dist(byX[i], byX[j]); m.comparisons++;
                if (d < best) { best = d; A = byX[i]; B = byX[j]; }
            }
        if (A == null) return new Pair(null, null, Double.POSITIVE_INFINITY);
        return new Pair(A, B, best);
    }

    private static double dist(Point p, Point q) {
        double dx = p.x - q.x, dy = p.y - q.y;
        return Math.hypot(dx, dy);
    }
}
