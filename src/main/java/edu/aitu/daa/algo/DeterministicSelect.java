
package edu.aitu.daa.algo;

import edu.aitu.daa.util.ArrayUtil;
import edu.aitu.daa.util.Metrics;

public class DeterministicSelect {

    public static int select(int[] a, int k, Metrics m) {
        if (k < 0 || k >= a.length) throw new IllegalArgumentException("k out of bounds");
        return select(a, 0, a.length - 1, k, m);
    }

    private static int select(int[] a, int lo, int hi, int k, Metrics m) {
        while (true) {
            if (lo == hi) return a[lo];
            if (m != null) m.enter();
            int pivotIndex = pivotMOM5(a, lo, hi, m);
            int pivot = a[pivotIndex];
            ArrayUtil.swap(a, pivotIndex, hi, m);
            int i = lo, lt = lo;
            for (; i < hi; i++) {
                if (m != null) m.incComp();
                if (a[i] < pivot) { ArrayUtil.swap(a, i, lt, m); lt++; }
            }
            ArrayUtil.swap(a, lt, hi, m);
            int rank = lt - lo;
            if (k == lo + rank) { if (m != null) m.exit_(); return a[lt]; }
            else if (k < lo + rank) { hi = lt - 1; if (m != null) m.exit_(); }
            else { lo = lt + 1; if (m != null) m.exit_(); }
        }
    }

    private static int pivotMOM5(int[] a, int lo, int hi, Metrics m) {
        int n = hi - lo + 1;
        if (n < 5) return partition5(a, lo, hi, m);
        int groups = (int)Math.ceil(n / 5.0);
        for (int g = 0; g < groups; g++) {
            int s = lo + 5*g;
            int e = Math.min(s + 4, hi);
            int median = partition5(a, s, e, m);
            ArrayUtil.swap(a, lo + g, median, m);
        }
        int mid = lo + (groups - 1) / 2;
        return selectIndex(a, lo, lo + groups - 1, mid, m);
    }

    private static int partition5(int[] a, int lo, int hi, Metrics m) {
        for (int i = lo + 1; i <= hi; i++) {
            int x = a[i]; int j = i - 1;
            while (j >= lo) {
                if (m != null) m.incComp();
                if (a[j] <= x) break;
                a[j + 1] = a[j]; j--;
            }
            a[j + 1] = x;
        }
        return lo + (hi - lo) / 2;
    }

    private static int selectIndex(int[] a, int lo, int hi, int targetIndex, Metrics m) {
        while (true) {
            if (lo == hi) return lo;
            if (m != null) m.enter();
            int pivotIndex = pivotMOM5(a, lo, hi, m);
            int pivot = a[pivotIndex];
            ArrayUtil.swap(a, pivotIndex, hi, m);
            int i = lo, lt = lo;
            for (; i < hi; i++) {
                if (m != null) m.incComp();
                if (a[i] < pivot) { ArrayUtil.swap(a, i, lt, m); lt++; }
            }
            ArrayUtil.swap(a, lt, hi, m);
            if (targetIndex == lt) { if (m != null) m.exit_(); return lt; }
            else if (targetIndex < lt) { hi = lt - 1; if (m != null) m.exit_(); }
            else { lo = lt + 1; if (m != null) m.exit_(); }
        }
    }
}
