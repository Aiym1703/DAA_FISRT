
package edu.aitu.daa.algo;

import java.util.Arrays;
import java.util.Comparator;

public class ClosestPair2D {

    public static class Point {
        public final double x, y;
        public Point(double x, double y) { this.x = x; this.y = y; }
    }

    public static double closest(Point[] pts) {
        Point[] px = pts.clone();
        Arrays.sort(px, Comparator.comparingDouble(p -> p.x));
        Point[] py = px.clone();
        Arrays.sort(py, Comparator.comparingDouble(p -> p.y));
        return closestRec(px, py);
    }

    private static double dist(Point a, Point b) {
        double dx = a.x - b.x, dy = a.y - b.y;
        return Math.hypot(dx, dy);
    }

    private static double closestRec(Point[] px, Point[] py) {
        int n = px.length;
        if (n <= 3) {
            double best = Double.POSITIVE_INFINITY;
            for (int i = 0; i < n; i++)
                for (int j = i+1; j < n; j++)
                    best = Math.min(best, dist(px[i], px[j]));
            return best;
        }
        int mid = n/2;
        double midx = px[mid].x;
        java.util.List<ClosestPair2D.Point> LyList = new java.util.ArrayList<>();
        java.util.List<ClosestPair2D.Point> RyList = new java.util.ArrayList<>();
        var Lx = Arrays.copyOfRange(px, 0, mid);
        var Rx = Arrays.copyOfRange(px, mid, n);
        for (ClosestPair2D.Point p : py) {
            if (p.x <= midx) LyList.add(p); else RyList.add(p);
        }
        double dl = closestRec(Lx, LyList.toArray(new ClosestPair2D.Point[0]));
        double dr = closestRec(Rx, RyList.toArray(new ClosestPair2D.Point[0]));
        double d = Math.min(dl, dr);
        ClosestPair2D.Point[] strip = new ClosestPair2D.Point[n];
        int s = 0;
        for (ClosestPair2D.Point p : py) if (Math.abs(p.x - midx) < d) strip[s++] = p;
        double best = d;
        for (int i = 0; i < s; i++) {
            for (int j = i+1; j < Math.min(i+8, s); j++) {
                best = Math.min(best, dist(strip[i], strip[j]));
            }
        }
        return best;
    }
}
