package utils;

import milestones.BusiestStop;
import milestones.PassengersOnBoard;
import milestones.DepotSpacing;

public class BenchmarkRunner {

    public static void runDoublingExperiments() {
        System.out.println("=== DOUBLING EXPERIMENT: BRUTE-FORCE vs EFFICIENT (OPERATION COUNTS) ===\n");

        // 1. MILESTONE 1 BENCHMARK: O(n^2) vs O(n)
        System.out.println("1. Milestone 1 (Busiest Stop): Brute-Force O(n^2) vs Count Array O(n)");
        System.out.printf("%-10s | %-18s | %-18s | %-10s%n", "Input (n)", "Brute-Force Ops", "Efficient Ops", "Speedup");
        System.out.println("------------------------------------------------------------------");
        for (int n = 500; n <= 8000; n *= 2) {
            DataGenerator gen = new DataGenerator(42L);
            int[] data = gen.generateStopIds(n, 200);

            long bruteOps = BusiestStop.solveBruteForceWithOps(data);
            BusiestStop.solveArray(data);
            long efficientOps = 2L * n; // 1 pass for maxId + 1 pass for counting

            System.out.printf("%-10d | %-18d | %-18d | %.1fx%n",
                    n, bruteOps, efficientOps, (double) bruteOps / efficientOps);
        }
        System.out.println();

        // 2. MILESTONE 3 BENCHMARK: O(n * S) vs O(n + S)
        int numStops = 1000;
        System.out.println("2. Milestone 3 (Passengers on Board, S=1000): Brute-Force O(n*S) vs Diff Array O(n+S)");
        System.out.printf("%-10s | %-18s | %-18s | %-10s%n", "Groups (n)", "Brute-Force Ops", "Efficient Ops", "Speedup");
        System.out.println("------------------------------------------------------------------");
        for (int n = 500; n <= 8000; n *= 2) {
            DataGenerator gen = new DataGenerator(99L);
            int[][] groups = gen.generatePassengerGroups(n, numStops);

            long bruteOps = PassengersOnBoard.solveBruteForceWithOps(numStops, groups);
            PassengersOnBoard.solveDifferenceArray(numStops, groups);
            long efficientOps = n + numStops; // 1 op per group + 1 prefix sum pass

            System.out.printf("%-10d | %-18d | %-18d | %.1fx%n",
                    n, bruteOps, efficientOps, (double) bruteOps / efficientOps);
        }
        System.out.println();

        // 3. MILESTONE 5 BENCHMARK: O(n * D) vs O(n log D)
        System.out.println("3. Milestone 5 (Depot Spacing): Linear Search O(n*D) vs Binary Search O(n log D)");
        System.out.printf("%-10s | %-18s | %-18s | %-10s%n", "Markers (n)", "Linear Search Ops", "Binary Search Ops", "Speedup");
        System.out.println("------------------------------------------------------------------");
        for (int n = 500; n <= 8000; n *= 2) {
            DataGenerator gen = new DataGenerator(77L);
            long[] markers = gen.generateDepotMarkers(n);

            long bruteOps = DepotSpacing.solveLinearWithOps(markers, 10);
            DepotSpacing.maxMinGap(markers, 10);
            long range = markers[n - 1] - markers[0];
            long efficientOps = (long) (n * (Math.log(range) / Math.log(2)));

            System.out.printf("%-10d | %-18d | %-18d | %.1fx%n",
                    n, bruteOps, efficientOps, (double) bruteOps / Math.max(1, efficientOps));
        }
        System.out.println();
    }
}