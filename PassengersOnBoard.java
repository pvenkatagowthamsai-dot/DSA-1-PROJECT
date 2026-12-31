package milestones;

import java.util.Arrays;

public class PassengersOnBoard {

    public static class Result {
        public long[] passengersPerStop;
        public long peakLoad;
        public int peakStop;

        public Result(long[] passengersPerStop, long peakLoad, int peakStop) {
            this.passengersPerStop = passengersPerStop;
            this.peakLoad = peakLoad;
            this.peakStop = peakStop;
        }

        @Override
        public String toString() {
            if (passengersPerStop.length == 0) return "empty route";
            return "loads=" + Arrays.toString(passengersPerStop)
                 + ", peak=" + peakLoad + " at stop " + peakStop;
        }
    }

    // 1. DIFFERENCE ARRAY VERSION: O(n + S) time, O(S) space
    // groups format: {boardStop, alightStop, count}
    // Passengers are on board from boardStop up to (alightStop - 1)
    public static Result solveDifferenceArray(int numStops, int[][] groups) {
        if (numStops <= 0) {
            return new Result(new long[0], 0, -1);
        }

        long[] diff = new long[numStops + 1];

        if (groups != null) {
            for (int[] g : groups) {
                int board = g[0];
                int alight = g[1];
                long count = g[2];

                if (board < 0 || alight > numStops || board >= alight) {
                    continue; // Safely skip invalid/empty intervals
                }
                diff[board] += count;
                diff[alight] -= count;
            }
        }

        long[] load = new long[numStops];
        long current = 0;
        long peakLoad = 0;
        int peakStop = 0;

        for (int s = 0; s < numStops; s++) {
            current += diff[s];
            load[s] = current;
            if (current > peakLoad) {
                peakLoad = current;
                peakStop = s;
            }
        }

        return new Result(load, peakLoad, peakStop);
    }

    // 2. BRUTE-FORCE VERSION (For Doubling Benchmark): O(n * S) time
    public static long solveBruteForceWithOps(int numStops, int[][] groups) {
        long operations = 0;
        long[] load = new long[numStops];

        for (int[] g : groups) {
            int board = g[0];
            int alight = g[1];
            long count = g[2];
            for (int s = board; s < alight && s < numStops; s++) {
                operations++; // Count each stop update
                load[s] += count;
            }
        }
        return operations;
    }
}