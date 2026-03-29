package app_java.interview;
import java.util.*;
import java.util.*;

public class MergeIntervals {

    public static int[][] merge(int[][] intervals) {

        // Edge case
        if (intervals == null || intervals.length <= 1) {
            return intervals;
        }

        // Step 1: Sort intervals by start time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> result = new ArrayList<>();

        // Step 2: Start with first interval
        int[] current = intervals[0];
        result.add(current);

        // Step 3: Merge overlapping intervals
        for (int i = 1; i < intervals.length; i++) {

            int[] next = intervals[i];

            // If overlapping → merge
            if (next[0] <= current[1]) {
                current[1] = Math.max(current[1], next[1]);
            }
            // If not overlapping → add new interval
            else {
                current = next;
                result.add(current);
            }
        }

        // Convert list to array
        return result.toArray(new int[result.size()][]);
    }

    // Main method for testing
    public static void main(String[] args) {

        int[][] intervals = {{1,4},{4,5}};//{{1,3},{2,6},{8,10},{15,18}};

        int[][] merged = merge(intervals);

        for (int[] interval : merged) {
            System.out.println(Arrays.toString(interval));
        }
    }
}
