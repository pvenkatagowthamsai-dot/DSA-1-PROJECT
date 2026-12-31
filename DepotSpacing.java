package milestones;

import java.util.Arrays;

public class DepotSpacing {

    // 1. BINARY SEARCH ON THE ANSWER: O(n log D) time, O(n) space
    // Places 'depots' stations on candidate markers maximizing the minimum gap
    public static long maxMinGap(long[] markers, int depots) {
        if (markers == null || markers.length < depots || depots < 2) {
            return 0;
        }

        // Copy and sort candidate markers in case input is unsorted
        long[] sorted = Arrays.copyOf(markers, markers.length);
        Arrays.sort(sorted);

        long low = 0;
        long high = sorted[sorted.length - 1] - sorted[0];
        long bestGap = 0;

        while (low <= high) {
            long mid = low + (high - low) / 2; // Prevents integer overflow
            if (canPlaceDepots(sorted, depots, mid)) {
                bestGap = mid;
                low = mid + 1; // Try a larger minimum gap
            } else {
                high = mid - 1; // Gap too large, shrink search space
            }
        }
        return bestGap;
    }

    // Greedy feasibility check: O(n) time
    private static boolean canPlaceDepots(long[] sorted, int requiredDepots, long minGap) {
        int placed = 1; // Always place first depot at the earliest marker
        long lastPosition = sorted[0];

        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i] - lastPosition >= minGap) {
                placed++;
                lastPosition = sorted[i];
                if (placed >= requiredDepots) {
                    return true;
                }
            }
        }
        return false;
    }

    // 2. LINEAR SEARCH VERSION (For Doubling Benchmark): O(n * D) time
    public static long solveLinearWithOps(long[] markers, int depots) {
        if (markers == null || markers.length < depots || depots < 2) return 0;
        long[] sorted = Arrays.copyOf(markers, markers.length);
        Arrays.sort(sorted);

        long operations = 0;
        long maxDist = sorted[sorted.length - 1] - sorted[0];

        for (long gap = 1; gap <= maxDist; gap++) {
            int placed = 1;
            long lastPos = sorted[0];
            for (int i = 1; i < sorted.length; i++) {
                operations++;
                if (sorted[i] - lastPos >= gap) {
                    placed++;
                    lastPos = sorted[i];
                }
            }
            if (placed < depots) break;
        }
        return operations;
    }
}