
package edu.aitu.daa.algo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClosestPair2DTest {
    @Test
    void smallAgainstBrute() {
        ClosestPair2D.Point[] pts = new ClosestPair2D.Point[]{
            new ClosestPair2D.Point(0,0),
            new ClosestPair2D.Point(2,0),
            new ClosestPair2D.Point(0,2),
            new ClosestPair2D.Point(2,2),
            new ClosestPair2D.Point(0.7,0.6)
        };
        assertEquals(brute(pts), ClosestPair2D.closest(pts), 1e-9);
    }
    private double brute(ClosestPair2D.Point[] pts) {
        double best = Double.POSITIVE_INFINITY;
        for (int i = 0; i < pts.length; i++) {
            for (int j = i+1; j < pts.length; j++) {
                double d = Math.hypot(pts[i].x - pts[j].x, pts[i].y - pts[j].y);
                if (d < best) best = d;
            }
        }
        return best;
    }
}
