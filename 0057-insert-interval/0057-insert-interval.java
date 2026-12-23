class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> list = new ArrayList<>();

        for (int[] interval : intervals) {
            list.add(interval);
        }

        list.add(newInterval);

        Collections.sort(list, (a, b) -> a[0] - b[0]);

        List<int[]> res = new ArrayList<>();

        for (int[] interval : list) {
            if (!res.isEmpty()) {
                int[] prev = res.get(res.size() - 1);

                if (interval[0] <= prev[1]) {
                    prev[1] = Math.max(prev[1], interval[1]);
                } else {
                    res.add(interval);
                }
            } else {
                res.add(interval);
            }
        }

        int[][] ans = new int[res.size()][2];

        for (int i = 0; i < ans.length; i++) {
            ans[i] = res.get(i);
        }

        return ans;
    }
}