package milestones;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MostTrips {

    // 1. ARRAYS-FIRST GREEDY VERSION: O(n log n) time, O(n) space
    // Returns maximum number of non-overlapping trips one bus can serve
    public static int maxTripsArray(int[][] trips) {
        if (trips == null || trips.length == 0) {
            return 0;
        }

        // Copy array so we don't mutate the caller's original input
        int[][] sorted = new int[trips.length][2];
        for (int i = 0; i < trips.length; i++) {
            sorted[i][0] = trips[i][0];
            sorted[i][1] = trips[i][1];
        }

        // Sort by end time ascending (using Integer.compare to prevent overflow)
        Arrays.sort(sorted, Comparator.comparingInt(a -> a[1]));

        int count = 1;
        int lastEnd = sorted[0][1];

        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] >= lastEnd) {
                count++;
                lastEnd = sorted[i][1];
            }
        }
        return count;
    }

    // 2. COLLECTIONS VERSION: Returns the actual selected schedule list
    public static List<int[]> getSelectedSchedule(int[][] trips) {
        List<int[]> chosen = new ArrayList<>();
        if (trips == null || trips.length == 0) {
            return chosen;
        }

        int[][] sorted = Arrays.copyOf(trips, trips.length);
        Arrays.sort(sorted, Comparator.comparingInt(a -> a[1]));

        chosen.add(sorted[0]);
        int lastEnd = sorted[0][1];

        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] >= lastEnd) {
                chosen.add(sorted[i]);
                lastEnd = sorted[i][1];
            }
        }
        return chosen;
    }
}