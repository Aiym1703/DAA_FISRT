
package edu.aitu.daa.cli;

import edu.aitu.daa.util.Metrics;
import edu.aitu.daa.algo.MergeSort;
import edu.aitu.daa.algo.QuickSort;
import edu.aitu.daa.algo.DeterministicSelect;
import edu.aitu.daa.algo.ClosestPair2D;
import edu.aitu.daa.algo.ClosestPair2D.Point;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class Main {
    public static void main(String[] args) throws Exception {
        String algo = "mergesort";
        int n = 75000;
        String out = "results/run.csv";
        if (args.length > 0) {
            for (int i = 0; i < args.length; i++) {
                switch (args[i]) {
                    case "--algo": algo = args[++i]; break;
                    case "--n": n = Integer.parseInt(args[++i]); break;
                    case "--out": out = args[++i]; break;
                }
            }
        }
        new java.io.File("results").mkdirs();
        switch (algo) {
            case "mergesort": benchSort("mergesort", n, out); break;
            case "quicksort": benchSort("quicksort", n, out); break;
            case "select": benchSelect(n, out); break;
            case "closest": benchClosest(n, out); break;
            default: System.err.println("Unknown --algo"); System.exit(1);
        }
    }

    private static void benchSort(String name, int n, String out) throws IOException {
        Metrics m = new Metrics();
        try (FileWriter fw = new FileWriter(out)) {
            fw.write("algo,n,time_ms,comparisons,swaps,allocations,depth\n");
            Random rng = new Random(20250928);
            for (int size = 1600; size <= n; size *= 2) {
                int[] a = rng.ints(size, -size, size).toArray();
                long t0 = System.nanoTime();
                if (name.equals("mergesort")) MergeSort.sort(a, m);
                else QuickSort.sort(a, m);
                long t1 = System.nanoTime();
                fw.write(String.format("%s,%d,%.3f,%d,%d,%d,%d\n",
                        name, size, (t1 - t0)/1e6, m.comparisons, m.swaps, m.allocations, m.recursionDepth));
                m.reset();
            }
        }
    }

    private static void benchSelect(int n, String out) throws IOException {
        Metrics m = new Metrics();
        try (FileWriter fw = new FileWriter(out)) {
            fw.write("algo,n,time_ms,comparisons,swaps,allocations,depth\n");
            Random rng = new Random(910);
            for (int size = 1600; size <= n; size *= 2) {
                int[] a = rng.ints(size, -size, size).toArray();
                int k = size/2 + (size%3==0?1:0);
                long t0 = System.nanoTime();
                int res = DeterministicSelect.select(a, k, m);
                long t1 = System.nanoTime();
                fw.write(String.format("select,%d,%.3f,%d,%d,%d,%d\n",
                        size, (t1 - t0)/1e6, m.comparisons, m.swaps, m.allocations, m.recursionDepth));
                m.reset();
            }
        }
    }

    private static void benchClosest(int n, String out) throws IOException {
        Random rng = new Random(405);
        try (FileWriter fw = new FileWriter(out)) {
            fw.write("algo,n,time_ms\n");
            for (int size = 2048; size <= n; size *= 2) {
                Point[] pts = new Point[size];
                for (int i = 0; i < size; i++) pts[i] = new Point(rng.nextDouble(), rng.nextDouble());
                long t0 = System.nanoTime();
                double d = ClosestPair2D.closest(pts);
                long t1 = System.nanoTime();
                fw.write(String.format("closest,%d,%.3f\n", size, (t1 - t0)/1e6));
            }
        }
    }
}
