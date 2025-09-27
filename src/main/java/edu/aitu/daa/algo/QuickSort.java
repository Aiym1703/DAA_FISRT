
package edu.aitu.daa.algo;

import java.util.Random;
import edu.aitu.daa.util.Metrics;
import edu.aitu.daa.util.ArrayUtil;

public class QuickSort {
    private static final Random RNG = new Random(1337);
    private static final int INSERTION_CUTOFF = 12;

    public static void sort(int[] a, Metrics m) {
        quick(a, 0, a.length - 1, m);
        insertion(a, 0, a.length, m);
    }
    public static void sort(int[] a) { sort(a, null); }

    private static void quick(int[] a, int lo, int hi, Metrics m) {
        while (lo < hi) {
            if (hi - lo + 1 <= INSERTION_CUTOFF) return;
            if (m != null) m.enter();

            int p = lo + RNG.nextInt(hi - lo + 1);
            int pivot = a[p];
            ArrayUtil.swap(a, p, hi, m);

            int i = lo, lt = lo;
            for (; i < hi; i++) {
                if (m != null) m.incComp();
                if (a[i] <= pivot) { ArrayUtil.swap(a, i, lt, m); lt++; }
            }
            ArrayUtil.swap(a, lt, hi, m);

            int left = lt - lo, rightLo = lt + 1, right = hi - rightLo + 1;
            if (left < right) { if (left > 1) quick(a, lo, lt - 1, m); lo = rightLo; }
            else { if (right > 1) quick(a, rightLo, hi, m); hi = lt - 1; }

            if (m != null) m.exit_();
        }
    }

    private static void insertion(int[] a, int lo, int hi, Metrics m) {
        for (int i = lo + 1; i < hi; i++) {
            int x = a[i], j = i - 1;
            while (j >= lo) {
                if (m != null) m.incComp();
                if (a[j] <= x) break;
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = x;
        }
    }
}
