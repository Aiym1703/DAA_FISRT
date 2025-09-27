
package edu.aitu.daa.algo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import edu.aitu.daa.util.Metrics;
import java.util.Random;
import java.util.Arrays;

public class DeterministicSelectTest {
    @Test
    void compareWithSort() {
        Random rng = new Random(55);
        for (int n = 1; n <= 180; n += 13) {
            int[] a = rng.ints(n, -5000, 5000).toArray();
            int[] b = a.clone(); Arrays.sort(b);
            int k = n/2;
            int res = DeterministicSelect.select(a, k, new Metrics());
            assertEquals(b[k], res);
        }
    }
}
