
package edu.aitu.daa.util;

public class Metrics {
    public long comparisons = 0;
    public long swaps = 0;
    public long allocations = 0;
    public long recursionDepth = 0;
    private long currentDepth = 0;

    public void incComp() { comparisons++; }
    public void incSwap() { swaps++; }
    public void incAlloc(long n) { allocations += n; }

    public void enter() { currentDepth++; if (currentDepth > recursionDepth) recursionDepth = currentDepth; }
    public void exit_() { if (currentDepth > 0) currentDepth--; }

    public void reset() { comparisons = swaps = allocations = recursionDepth = currentDepth = 0; }
}
