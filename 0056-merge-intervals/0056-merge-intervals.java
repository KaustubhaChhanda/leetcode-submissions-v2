class Solution {
    public int[][] merge(int[][] intervals) {
        Integer[][] ivls = new Integer[intervals.length][2];

        for (int i = 0; i < intervals.length; i++) {
            ivls[i][0] = intervals[i][0];
            ivls[i][1] = intervals[i][1];
        }

        Arrays.sort(ivls, (a, b) -> a[0] - b[0]);

        List<int[]> res = new ArrayList<>();

        for (Integer[] i : ivls) {
            if (!res.isEmpty() && i[0] <= res.get(res.size() - 1)[1]) {
                res.get(res.size() - 1)[1] = Math.max(res.get(res.size() - 1)[1], i[1]);
            } else {
                res.add(new int[]{i[0], i[1]});
                continue;
            }
        }

        int[][] ans = new int[res.size()][2];

        for (int i = 0; i < ans.length; i++) {
            ans[i] = res.get(i);
        }

        return ans;
    }
}