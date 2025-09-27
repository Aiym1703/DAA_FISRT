# ASSIGNMENT 1
Classic D&C algorithms with safe recursion patterns and instrumented metrics:
• MergeSort — linear merge, reusable buffer, small-n cut-off.
• QuickSort (robust) — randomized pivot, recurse smaller side, iterate larger (bounded stack).
• Deterministic Select (Median-of-Medians) — groups of 5, in-place partition, recurse only where k lies.
• Closest Pair of Points (2D) — presort by x/y, strip check with ≤7–8 neighbors.

Counters collected: comparisons, swaps, allocations, recursionDepth.
## Build & Run
mvn -q -DskipTests=false test
mvn -q -DskipTests package

# Benchmarks (CSV → results/*.csv)
java -jar target/DAAFIRST-1.0-SNAPSHOT.jar --algo mergesort --n 60000 --out results/ms.csv
java -jar target/DAAFIRST-1.0-SNAPSHOT.jar --algo quicksort --n 60000 --out results/qs.csv
java -jar target/DAAFIRST-1.0-SNAPSHOT.jar --algo select   --n 60000 --out results/select.csv
java -jar target/DAAFIRST-1.0-SNAPSHOT.jar --algo closest  --n 65536 --out results/closest.csv

## Report (30%)
### 1) Architecture notes — how depth/allocations are controlled
• Metrics hook. Metrics tracks comparisons, swaps, allocations, and max recursion depth. Call enter() at each recursive entry and exit_() on return; store the maximum in recursionDepth. Use incAlloc(n) only for real heap allocations.
• MergeSort. One reusable buffer allocated once per top-level call → Θ(n) extra space but a single allocation (low GC pressure). Small-n cut-off to insertion sort reduces overhead and improves cache locality.
• QuickSort (robust). Randomized pivot; recurse the smaller partition and iterate the larger (tail-recursion elimination) → typical stack depth O(log n). Small-n cut-off to insertion sort keeps constants low.
• Deterministic Select (MoM5). In-place partition; recurse only where k lies (one branch). Groups of 5 give a pivot that guarantees linear worst-case time.
• Closest Pair 2D. Presort by x and maintain y-order per recursion; after solving halves, scan the strip and check only a bounded number (≤7–8) of neighbors per point, keeping the combine work linear.
### 2) Recurrence analysis (2–6 sentences each)
MergeSort — Master Theorem (Case 2).
T(n)=2T(n/2)+Θ(n). Height log2 n; linear work per level (merge) ⇒ T(n)=Θ(n log n). The cut-off shifts constants only.
QuickSort (randomized, smaller-first).
Expected recurrence T(n)=T(X)+T(n-1-X)+Θ(n) with uniform X. Taking expectation gives E[T(n)]=Θ(n log n). Recursing on the smaller side keeps stack depth O(log n) w.h.p.; the cut-off improves constants.
Deterministic Select (Median-of-Medians).
Groups of 5 guarantee the larger side ≤7n/10: T(n)≤T(n/5)+T(7n/10)+Θ(n). By Akra–Bazzi intuition, T(n)=Θ(n) (linear worst case). Only one side recurs since a single order statistic is sought.
Closest Pair of Points (2D).
Split by median x, solve halves, then linear-time strip scan in y-order with bounded neighbor checks. T(n)=2T(n/2)+Θ(n) ⇒ T(n)=Θ(n log n).
### 3) Plots (time vs n; depth vs n) + constants discussion
Time vs n:
• MergeSort — results/plot_mergesort_time.png
• QuickSort — results/plot_quicksort_time.png
• Deterministic Select — results/plot_select_time.png
• Closest Pair — results/plot_closest_time.png
Depth vs n:
• MergeSort — results/plot_mergesort_depth.png
• QuickSort — results/plot_quicksort_depth.png
Constant-factor effects (short):
• Cut-offs (to insertion sort) reduce function-call overhead and branch mispredictions on tiny subproblems; improve cache locality.
• Reusable buffer in MergeSort minimizes allocations and GC pressure, stabilizing timings.
• Random pivots avoid adversarial splits; with smaller-first recursion the observed depth stays close to log n.
• JIT warm-up / CPU scaling can skew small-n timings; medians of multiple runs yield smoother curves.

To regenerate plots: run the benchmark commands to refresh results/*.csv, then run your plotting step to write the PNGs above.
### 4) Summary — theory vs measurements
• MergeSort and Closest Pair match the expected n log n trend; growth is sub-quadratic and consistent across sizes.
• QuickSort timings follow n log n; observed recursion depth scales ~log n, confirming the bounded-stack strategy.
• Deterministic Select is near-linear; constant factor higher than randomized Quickselect but guarantees worst-case performance.
• Small-n discrepancies come from cut-offs, caching, and JIT warm-up. Overall, measurements align with the theoretical Θ-results.
# DAA_FISRT
