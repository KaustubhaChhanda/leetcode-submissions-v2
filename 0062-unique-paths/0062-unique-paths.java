class Solution {
    public int uniquePaths(int m, int n) {
        return dfs(m, n, 0, 0, new Integer[m][n]);
    }

    private int dfs(int m, int n, int r, int c, Integer[][] memo) {
        if (r == m - 1 && c == n - 1) {
            return 1;
        }

        if (memo[r][c] != null) {
            return memo[r][c];
        }

        int right = 0;

        if (c + 1 < n) {
            right = dfs(m, n, r, c + 1, memo);
        }

        int down = 0;

        if (r + 1 < m) {
            down = dfs(m, n, r + 1, c, memo);
        }

        return memo[r][c] = right + down;
    }
}