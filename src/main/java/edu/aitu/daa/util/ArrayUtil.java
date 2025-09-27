
package edu.aitu.daa.util;

public class ArrayUtil {
    public static void swap(int[] a, int i, int j, Metrics m) {
        int t = a[i]; a[i] = a[j]; a[j] = t;
        if (m != null) m.incSwap();
    }
}
