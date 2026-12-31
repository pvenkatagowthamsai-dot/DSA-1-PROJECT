package utils;

public class DataGenerator {
    private long state;

    // Standard Numerical Recipes LCG constants
    private static final long A = 1664525L;
    private static final long C = 1013904223L;
    private static final long M = 1L << 32;

    public DataGenerator(long seed) {
        this.state = seed;
    }

    // Returns next integer in [0, bound)
    public int nextInt(int bound) {
        state = (A * state + C) % M;
        return (int) (Math.abs(state) % bound);
    }

    // Generates 'n' synthetic boarding stop IDs in [0, maxStopId)
    public int[] generateStopIds(int n, int maxStopId) {
        int[] stops = new int[n];
        for (int i = 0; i < n; i++) {
            stops[i] = nextInt(maxStopId);
        }
        return stops;
    }

    // Generates 'n' passenger groups {boardStop, alightStop, count} across 'numStops'
    public int[][] generatePassengerGroups(int n, int numStops) {
        int[][] groups = new int[n][3];
        for (int i = 0; i < n; i++) {
            int a = nextInt(numStops - 1);
            int b = a + 1 + nextInt(numStops - 1 - a);
            int count = 1 + nextInt(20);
            groups[i][0] = a;
            groups[i][1] = b;
            groups[i][2] = count;
        }
        return groups;
    }

    // Generates 'n' sorted candidate depot km markers
    public long[] generateDepotMarkers(int n) {
        long[] markers = new long[n];
        long current = 0;
        for (int i = 0; i < n; i++) {
            current += 1 + nextInt(15);
            markers[i] = current;
        }
        return markers;
    }
}