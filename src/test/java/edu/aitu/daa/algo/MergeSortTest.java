
package edu.aitu.daa.algo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import edu.aitu.daa.util.Metrics;
import java.util.Random;
import java.util.Arrays;

public class MergeSortTest {
    @Test
    void sortsRandomAndAdversarial() {
        Random rnd = new Random(7);
        for (int n : new int[]{1,3,8,33,513,3000}) {
            int[] a = rnd.ints(n, -500_000, 500_000).toArray();
            int[] expected = a.clone(); Arrays.sort(expected);
            MergeSort.sort(a, new Metrics());
            assertArrayEquals(expected, a, "not sorted for n=" + n);
        }
        int[] desc = new int[777];
        for (int i = 0; i < desc.length; i++) desc[i] = desc.length - i;
        int[] expDesc = desc.clone(); Arrays.sort(expDesc);
        MergeSort.sort(desc, new Metrics());
        assertArrayEquals(expDesc, desc);

        int[] same = new int[1024];
        Arrays.fill(same, -13);
        int[] expSame = same.clone(); Arrays.sort(expSame);
        MergeSort.sort(same, new Metrics());
        assertArrayEquals(expSame, same);
    }
}
