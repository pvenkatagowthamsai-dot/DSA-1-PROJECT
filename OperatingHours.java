package milestones;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class OperatingHours {

    // 1. ARRAYS-FIRST VERSION: O(n log n) time, O(n) space
    public static int[][] mergeWindowsArray(int[][] windows) {
        if (windows == null || windows.length == 0) {
            return new int[0][0];
        }

        int[][] sorted = new int[windows.length][2];
        for (int i = 0; i < windows.length; i++) {
            sorted[i][0] = windows[i][0];
            sorted[i][1] = windows[i][1];
        }

        Arrays.sort(sorted, Comparator.comparingInt(a -> a[0]));

        int[][] temp = new int[sorted.length][2];
        int idx = 0;
        temp[0][0] = sorted[0][0];
        temp[0][1] = sorted[0][1];

        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] <= temp[idx][1]) {
                // Overlapping or touching window: merge
                temp[idx][1] = Math.max(temp[idx][1], sorted[i][1]);
            } else {
                // Disjoint window: move to next slot
                idx++;
                temp[idx][0] = sorted[i][0];
                temp[idx][1] = sorted[i][1];
            }
        }

        return Arrays.copyOf(temp, idx + 1);
    }

    // 2. COLLECTIONS VERSION (ArrayList): O(n log n) time, O(n) space
    public static List<int[]> mergeWindowsCollection(int[][] windows) {
        List<int[]> merged = new ArrayList<>();
        if (windows == null || windows.length == 0) {
            return merged;
        }

        int[][] sorted = Arrays.copyOf(windows, windows.length);
        Arrays.sort(sorted, Comparator.comparingInt(a -> a[0]));

        int[] current = new int[]{sorted[0][0], sorted[0][1]};
        merged.add(current);

        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] <= current[1]) {
                current[1] = Math.max(current[1], sorted[i][1]);
            } else {
                current = new int[]{sorted[i][0], sorted[i][1]};
                merged.add(current);
            }
        }
        return merged;
    }

    // Helper for clean printing of 2D interval arrays
    public static String formatWindows(int[][] windows) {
        if (windows == null || windows.length == 0) return "[]";
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < windows.length; i++) {
            sb.append("[").append(windows[i][0]).append(", ").append(windows[i][1]).append("]");
            if (i < windows.length - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}