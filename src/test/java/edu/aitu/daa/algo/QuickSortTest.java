
package edu.aitu.daa.algo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import edu.aitu.daa.util.Metrics;
import java.util.Random;
import java.util.Arrays;

public class QuickSortTest {
    @Test
    void randomAndDepthBound() {
        Random rng = new Random(12);
        int n = 5000;
        int[] a = rng.ints(n, -2_000_000, 2_000_000).toArray();
        int[] b = a.clone(); Arrays.sort(b);
        Metrics m = new Metrics();
        QuickSort.sort(a, m);
        assertArrayEquals(b, a);
        double bound = 2 * (Math.log(n)/Math.log(2)) + 24;
        assertTrue(m.recursionDepth <= bound, "depth=" + m.recursionDepth + " bound=" + bound);
    }
}
