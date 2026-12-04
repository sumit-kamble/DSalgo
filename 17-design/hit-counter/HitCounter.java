import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

// Time complexity: O(1) for hit() and O(N) for getHits(), where N is the number of hits.
// Space complexity: O(N) for storing the timestamps.
class CounterBF {
    private List<Integer> hits;

    public CounterBF() {
        hits = new ArrayList<>();
    }

    public void hit(int timestamp) {
        hits.add(timestamp);
    }

    public int getHits(int timestamp) {
        int count = 0;

        for (int hitTime : hits) {
            if (timestamp - hitTime < 300) {
                count++;
            }
        }
        return count;
    }

}

// Time complexity : O(1) for hits() and O(N) for getHits(), where N is the
// number of hits in the last 5 minutes.
// Space complexity : O(N) for storing the timestamps.
class CounterBetter {
    private Queue<Integer> hits;

    public CounterBetter() {
        hits = new ArrayDeque<>();
    }

    public void hit(int timestamp) {
        removeExpiredHits(timestamp);

        hits.offer(timestamp);
    }

    public int getHits(int timestamp) {
        removeExpiredHits(timestamp);

        return hits.size();
    }

    private void removeExpiredHits(int timestamp) {
        while (!hits.isEmpty()
                && timestamp - hits.peek() >= 300) {
            hits.poll();
        }
    }
}

// Time complexity: O(1) for hit() and O(WINDOW) for getHits(), where WINDOW is
// the size of the time window (300 seconds in this case).
// Space complexity: O(WINDOW) for storing the timestamps and counts.
class Counter {

    private static final int WINDOW = 300;

    private int[] timestamps;
    private int[] counts;

    public Counter() {
        timestamps = new int[WINDOW];
        counts = new int[WINDOW];

        // -1 indicates an unused slot.
        Arrays.fill(timestamps, -1);
    }

    public void hit(int timestamp) {
        int index = timestamp % WINDOW;

        if (timestamps[index] != timestamp) {
            // This slot represents an older timestamp.
            timestamps[index] = timestamp;
            counts[index] = 1;
        } else {
            // Another hit occurred at the same timestamp.
            counts[index]++;
        }
    }

    public int getHits(int timestamp) {
        int totalHits = 0;

        for (int i = 0; i < WINDOW; i++) {
            if (timestamps[i] != -1
                    && timestamp - timestamps[i] < WINDOW) {
                totalHits += counts[i];
            }
        }

        return totalHits;
    }
}

public class HitCounter {

    public static void main(String[] args) {
        Counter counter = new Counter();
        counter.hit(1);
        counter.hit(2);
        counter.hit(3);
        System.out.println(counter.getHits(4)); // Output: 3
        counter.hit(300);
        System.out.println(counter.getHits(300)); // Output: 4
        System.out.println(counter.getHits(301)); // Output: 3
    }

}
