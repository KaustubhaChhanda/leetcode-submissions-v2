class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        if (obstacleGrid[m - 1][n - 1] == 1) {
            return 0;
        }

        return dfs(obstacleGrid, 0, 0, new Integer[m][n]);
    }

    private int dfs(int[][] grid, int r, int c, Integer[][] memo) {
        if (r == grid.length - 1 && c == grid[0].length - 1) {
            return 1;
        }

        if (memo[r][c] != null) {
            return memo[r][c];
        }

        if (grid[r][c] == 1) {
            return 0;
        }

        int right = 0;

        if (c + 1 < grid[0].length) {
            right = dfs(grid, r, c + 1, memo);
        }

        int down = 0;

        if (r + 1 < grid.length) {
            down = dfs(grid, r + 1, c, memo);
        }

        return memo[r][c] = right + down;
    }
}