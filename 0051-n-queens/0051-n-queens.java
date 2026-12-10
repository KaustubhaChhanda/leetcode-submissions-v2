class Solution {
    List<List<String>> res;
    
    public List<List<String>> solveNQueens(int n) {
        res = new ArrayList<>();

        solve(new boolean[n][n], 0);

        return res;
    }

    private void solve(boolean[][] queens, int i) {
        if (i == queens.length) {
            res.add(construct(queens));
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

    private List<String> construct(boolean[][] queens) {
        List<String> list = new ArrayList<>();

        for (int i = 0; i < queens.length; i++) {
            StringBuilder sb = new StringBuilder();

            for (int j = 0; j < queens.length; j++) {
                if (queens[i][j]) {
                    sb.append('Q');
                } else {
                    sb.append('.');
                }
            }

            list.add(sb.toString());
        }

        return list;
    }
}