package milestones;

import java.util.Arrays;

public class GridRoutes {

    // MEMOIZATION (TOP-DOWN DP): O(R * C) time and space
    // Uses 'long' to prevent integer overflow on larger grids (Rubric requirement!)
    public static long countRoutes(String[] grid) {
        if (grid == null || grid.length == 0 || grid[0].isEmpty()) {
            return 0;
        }

        int rows = grid.length;
        int cols = grid[0].length();

        // If start or destination is blocked, 0 routes exist
        if (grid[0].charAt(0) == '#' || grid[rows - 1].charAt(cols - 1) == '#') {
            return 0;
        }

        long[][] memo = new long[rows][cols];
        for (long[] row : memo) {
            Arrays.fill(row, -1L); // -1 means not yet computed
        }

        return dfsMemo(0, 0, rows, cols, grid, memo);
    }

    private static long dfsMemo(int r, int c, int rows, int cols, String[] grid, long[][] memo) {
        // Out of bounds or hit a closed road ('#')
        if (r >= rows || c >= cols || grid[r].charAt(c) == '#') {
            return 0;
        }

        // Reached destination
        if (r == rows - 1 && c == cols - 1) {
            return 1;
        }

        // Return cached answer if already visited
        if (memo[r][c] != -1L) {
            return memo[r][c];
        }

        // Monotone movement: only Down (r + 1) or Right (c + 1)
        long downPaths = dfsMemo(r + 1, c, rows, cols, grid, memo);
        long rightPaths = dfsMemo(r, c + 1, rows, cols, grid, memo);

        memo[r][c] = downPaths + rightPaths;
        return memo[r][c];
    }
}