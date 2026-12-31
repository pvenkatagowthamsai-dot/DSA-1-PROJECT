package milestones;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class TransitQueueAndDeque {

    // 1. FIFO QUEUE: Manages upcoming bus departures in arrival order (O(1) enqueue/dequeue)
    public static void simulateDepartureQueue(String[] busTrips) {
        Queue<String> dispatchQueue = new LinkedList<>();
        for (String trip : busTrips) {
            dispatchQueue.offer(trip); // Enqueue at rear
        }
        while (!dispatchQueue.isEmpty()) {
            String nextBus = dispatchQueue.poll(); // Dequeue from front
            System.out.println("Dispatched: " + nextBus);
        }
    }

    // 2. MONOTONIC DEQUE: Sliding-Window Maximum Passenger Load in O(n) time
    public static int[] maxLoadInWindow(int[] stopLoads, int k) {
        if (stopLoads == null || stopLoads.length == 0 || k <= 0) return new int[0];
        int n = stopLoads.length;
        int[] windowMax = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>(); // Stores indices in decreasing order of load

        for (int i = 0; i < n; i++) {
            // Remove indices outside the current window of size k
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }
            // Remove smaller elements from rear (dominated by stopLoads[i])
            while (!deque.isEmpty() && stopLoads[deque.peekLast()] <= stopLoads[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);

            if (i >= k - 1) {
                windowMax[i - k + 1] = stopLoads[deque.peekFirst()];
            }
        }
        return windowMax;
    }
}