package milestones;

import java.util.HashMap;
import java.util.Map;

public class BusiestStop {

    // Helper class to return both results cleanly
    public static class Result {
        public int mostFrequentStop;
        public int maxCount;
        public int distinctStops;

        public Result(int mostFrequentStop, int maxCount, int distinctStops) {
            this.mostFrequentStop = mostFrequentStop;
            this.maxCount = maxCount;
            this.distinctStops = distinctStops;
        }

        @Override
        public String toString() {
            if (maxCount == 0) return "empty input";
            return "most frequent=" + mostFrequentStop + " (count " + maxCount + "), distinct=" + distinctStops;
        }
    }

    // 1. ARRAYS-FIRST VERSION: O(n + maxId) time, O(maxId) space
    // Best when stop IDs are small non-negative integers
    public static Result solveArray(int[] stopIds) {
        if (stopIds == null || stopIds.length == 0) {
            return new Result(-1, 0, 0);
        }

        int maxId = 0;
        for (int id : stopIds) {
            if (id > maxId) maxId = id;
        }

        int[] counts = new int[maxId + 1];
        int distinct = 0;
        int bestStop = stopIds[0];
        int bestCount = 0;

        for (int id : stopIds) {
            if (counts[id] == 0) {
                distinct++;
            }
            counts[id]++;

            // Tie-breaker: keeps smaller stop ID if counts are equal
            if (counts[id] > bestCount || (counts[id] == bestCount && id < bestStop)) {
                bestCount = counts[id];
                bestStop = id;
            }
        }
        return new Result(bestStop, bestCount, distinct);
    }

    // 2. COLLECTIONS VERSION (HashMap): O(n) time, O(n) space
    // Handles huge stop IDs (e.g., 1,000,000,000) without wasting array memory
    public static Result solveCollection(int[] stopIds) {
        if (stopIds == null || stopIds.length == 0) {
            return new Result(-1, 0, 0);
        }

        Map<Integer, Integer> freqMap = new HashMap<>();
        int bestStop = stopIds[0];
        int bestCount = 0;

        for (int id : stopIds) {
            int currentCount = freqMap.getOrDefault(id, 0) + 1;
            freqMap.put(id, currentCount);

            if (currentCount > bestCount || (currentCount == bestCount && id < bestStop)) {
                bestCount = currentCount;
                bestStop = id;
            }
        }
        return new Result(bestStop, bestCount, freqMap.size());
    }

    // 3. BRUTE-FORCE VERSION (For Doubling Benchmark): O(n^2) time
    public static long solveBruteForceWithOps(int[] stopIds) {
        long operations = 0;
        int n = stopIds.length;
        int bestCount = 0;

        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                operations++; // Count inner loop comparisons
                if (stopIds[i] == stopIds[j]) {
                    count++;
                }
            }
            if (count > bestCount) {
                bestCount = count;
            }
        }
        return operations;
    }
}