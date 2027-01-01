class Solution {
    public int minPathSum(int[][] grid) {
        return dfs(grid, 0, 0, new Integer[grid.length][grid[0].length]);
    }

    private int dfs(int[][] grid, int r, int c, Integer[][] memo) {
        if (r == grid.length - 1 && c == grid[0].length - 1) {
            return grid[r][c];
        }

        if (memo[r][c] != null) {
            return memo[r][c];
        }

        int right = Integer.MAX_VALUE;

        if (c + 1 < grid[0].length) {
            right = dfs(grid, r, c + 1, memo);
        }

        int down = Integer.MAX_VALUE;

        if  (r + 1 < grid.length) {
            down = dfs(grid, r + 1, c, memo);
        }

        int min = Math.min(right, down);

        if (min != Integer.MAX_VALUE) {
            return memo[r][c] = grid[r][c] + min;
        } else {
            return memo[r][c] = min;
        }
    }
}