import java.util.Arrays;
import milestones.BusiestStop;
import milestones.GridRoutes;
import milestones.PassengersOnBoard;
import milestones.MostTrips;
import milestones.DepotSpacing;
import milestones.OperatingHours;
import utils.BenchmarkRunner;
import utils.DataGenerator;

public class Main {
    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("      BUSBUDDY: ROUTE & TIMETABLE PLANNER (DSA-1 JAVA)      ");
        System.out.println("============================================================\n");

        // --- PART 1: WORKED EXAMPLES & EDGE CASES ---
        System.out.println(">>> PART 1: WORKED EXAMPLES & EDGE CASE VERIFICATION <<<\n");

        // Milestone 1
        System.out.println("--- Milestone 1: Busiest Boarding Stop ---");
        int[] m1Input = {5, 2, 5, 9, 2, 5, 1};
        System.out.println("Worked Example (Array):      " + BusiestStop.solveArray(m1Input));
        System.out.println("Worked Example (Collection): " + BusiestStop.solveCollection(m1Input));
        System.out.println("Edge Case (Empty):           " + BusiestStop.solveArray(new int[]{}));
        System.out.println("Edge Case (Single):          " + BusiestStop.solveArray(new int[]{7}));
        System.out.println();

        // Milestone 2
        System.out.println("--- Milestone 2: Routes Through the Grid ---");
        String[] m2Input = {
            "....",
            ".#..",
            "...#",
            "#..."
        };
        System.out.println("Worked Example Output: " + GridRoutes.countRoutes(m2Input) + " (Expected: 3)");
        System.out.println("Edge Case (Blocked):   " + GridRoutes.countRoutes(new String[]{"#.", ".."}) + " (Expected: 0)");
        System.out.println("Edge Case (1x1 Grid):  " + GridRoutes.countRoutes(new String[]{"."}) + " (Expected: 1)");
        System.out.println();

        // Milestone 3
        System.out.println("--- Milestone 3: Passengers on Board ---");
        int[][] m3SampleGroups = {
            {0, 3, 10},
            {1, 5, 15},
            {2, 4, 5}
        };
        System.out.println("Worked Example (6 stops): " + PassengersOnBoard.solveDifferenceArray(6, m3SampleGroups));
        System.out.println("Edge Case (No Groups):    " + PassengersOnBoard.solveDifferenceArray(4, new int[][]{}));
        System.out.println();

        // Milestone 4
        System.out.println("--- Milestone 4: Most Trips for One Bus ---");
        int[][] m4Input = {{0, 40}, {30, 70}, {45, 90}, {95, 130}, {70, 100}};
        System.out.println("Worked Example Output: " + MostTrips.maxTripsArray(m4Input) + " (Expected: 3)");
        System.out.println("Edge Case (Empty):     " + MostTrips.maxTripsArray(new int[][]{}) + " (Expected: 0)");
        System.out.println("Edge Case (Single):    " + MostTrips.maxTripsArray(new int[][]{{10, 20}}) + " (Expected: 1)");
        System.out.println();

        // Milestone 5
        System.out.println("--- Milestone 5: Depot Spacing ---");
        long[] m5Markers = {0, 4, 9, 15, 22, 30};
        System.out.println("Worked Example Output: " + DepotSpacing.maxMinGap(m5Markers, 3) + " (Expected: 15)");
        System.out.println("Edge Case (Overflow):  " + DepotSpacing.maxMinGap(new long[]{0L, 2_000_000_000L, 4_000_000_000L}, 3) + " (Expected: 2000000000)");
        System.out.println("Edge Case (Too Few):   " + DepotSpacing.maxMinGap(new long[]{5, 10}, 3) + " (Expected: 0)");
        System.out.println();

        // Milestone 6
        System.out.println("--- Milestone 6: Operating Hours ---");
        int[][] m6Input = {{6, 10}, {9, 12}, {14, 18}, {17, 21}, {12, 13}};
        int[][] m6Merged = OperatingHours.mergeWindowsArray(m6Input);
        System.out.println("Worked Example Output: " + OperatingHours.formatWindows(m6Merged) + " (Expected: [[6, 13], [14, 21]])");
        System.out.println("Edge Case (Empty):     " + OperatingHours.formatWindows(OperatingHours.mergeWindowsArray(new int[][]{})) + " (Expected: [])");
        System.out.println("Edge Case (Single):    " + OperatingHours.formatWindows(OperatingHours.mergeWindowsArray(new int[][]{{8, 11}})) + " (Expected: [[8, 11]])");
        System.out.println();

        // --- PART 2: FRESH LCG SYNTHETIC DATASET (FOR LIVE DEMO) ---
        long seed = (args.length > 0) ? Long.parseLong(args[0]) : 202614L;
        System.out.println(">>> PART 2: FRESH LCG SYNTHETIC DATASET (Seed = " + seed + ") <<<\n");
        DataGenerator lcg = new DataGenerator(seed);

        int[] freshStops = lcg.generateStopIds(12, 6);
        System.out.println("Generated Boarding Stops: " + Arrays.toString(freshStops));
        System.out.println("Busiest Stop Result:      " + BusiestStop.solveArray(freshStops));

        long[] freshDepots = lcg.generateDepotMarkers(8);
        System.out.println("Generated Depot Markers:  " + Arrays.toString(freshDepots));
        System.out.println("Max-Min Gap (4 depots):   " + DepotSpacing.maxMinGap(freshDepots, 4) + " km\n");

        // --- PART 3: DOUBLING EXPERIMENT BENCHMARKS ---
        System.out.println(">>> PART 3: COMPLEXITY & OPERATION MEASUREMENTS <<<\n");
        BenchmarkRunner.runDoublingExperiments();
    }
}