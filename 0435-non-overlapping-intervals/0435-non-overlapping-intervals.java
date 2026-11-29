import java.util.*;

class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

        int c = 0;
        int lf = Integer.MIN_VALUE;

        for (int[] interval : intervals) {
            if (interval[0] >= lf) {
                c++;
                lf = interval[1];
            }
        }

        return intervals.length - c;
    }
}