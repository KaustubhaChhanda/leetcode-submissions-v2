class Solution {
    int count;

    public int totalNQueens(int n) {
        count = 0;

        solve(new boolean[n][n], 0);

        return count;
    }

    private void solve(boolean[][] queens, int i) {
        if (i == queens.length) {
            count++;
            return;
        }

        for (int j = 0; j < queens.length; j++) {
            queens[i][j] = true;

            if (isValid(queens, i, j)) {
                solve(queens, i + 1);
            }

            queens[i][j] = false;
        }
    }

    private boolean isValid(boolean[][] queens, int r, int c) {
        int i = r - 1, j = c;

        while (i >= 0) {
            if (queens[i][j]) {
                return false;
            }

            i--;
        }

        i = r - 1;
        j = c - 1;

        while (i >= 0 && j >= 0) {
            if (queens[i][j]) {
                return false;
            }

            i--;
            j--;
        }

        i = r - 1;
        j = c + 1;

        while (i >= 0 && j < queens.length) {
            if (queens[i][j]) {
                return false;
            }

            i--;
            j++;
        }

        return true;
    }
}