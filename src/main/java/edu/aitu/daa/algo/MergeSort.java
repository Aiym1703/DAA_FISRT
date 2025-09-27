
package edu.aitu.daa.algo;

import edu.aitu.daa.util.Metrics;

public class MergeSort {
    private static final int INSERTION_CUTOFF = 20;

    public static void sort(int[] a, Metrics m) {
        int[] buf = new int[a.length];
        if (m != null) m.incAlloc(a.length);
        sort(a, 0, a.length, buf, m);
    }
    public static void sort(int[] a) { sort(a, null); }

    private static void sort(int[] a, int lo, int hi, int[] buf, Metrics m) {
        if (hi - lo <= INSERTION_CUTOFF) { insertion(a, lo, hi, m); return; }
        if (m != null) m.enter();
        int mid = lo + ((hi - lo) >> 1) + (((hi - lo) & 1));
        sort(a, lo, mid, buf, m);
        sort(a, mid, hi, buf, m);
        merge(a, lo, mid, hi, buf, m);
        if (m != null) m.exit_();
    }

    private static void insertion(int[] a, int lo, int hi, Metrics m) {
        for (int i = lo + 1; i < hi; i++) {
            int x = a[i]; int j = i - 1;
            while (j >= lo) {
                if (m != null) m.incComp();
                if (a[j] <= x) break;
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = x;
        }
    }

    private static void merge(int[] a, int lo, int mid, int hi, int[] buf, Metrics m) {
        int i = lo, j = mid, k = 0;
        while (i < mid && j < hi) {
            if (m != null) m.incComp();
            if (a[i] <= a[j]) buf[k++] = a[i++];
            else buf[k++] = a[j++];
        }
        while (i < mid) buf[k++] = a[i++];
        while (j < hi) buf[k++] = a[j++];
        System.arraycopy(buf, 0, a, lo, k);
    }
}
