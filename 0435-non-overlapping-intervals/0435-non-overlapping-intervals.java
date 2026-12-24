class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> {
            if (a[0] == b[0]) {
                return a[1] - b[1];
            } else {
                return a[0] - b[0];
            }
        });

        int count = 0;
        int[] prev = null;

        for (int[] interval : intervals) {
            if (prev == null) {
                prev = interval;
                continue;
            }

            if (interval[0] < prev[1]) {
                prev[1] = Math.min(prev[1], interval[1]);
                count++;
            } else {
                prev = interval;
            }
        }

        return count;
    }
}