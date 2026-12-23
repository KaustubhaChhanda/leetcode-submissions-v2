class Solution {
    public int coinChange(int[] coins, int amount) {
        int minCoins = dfs(coins, 0, amount, new Integer[coins.length][amount + 1]);

        return minCoins == Integer.MAX_VALUE ? -1 : minCoins;
    }

    private int dfs(int[] coins, int index, int amount, Integer[][] memo) {
        if (amount == 0) {
            return 0;
        }

        if (index == coins.length) {
            return Integer.MAX_VALUE;
        }

        if (memo[index][amount] != null) {
            return memo[index][amount];
        }

        int count = Integer.MAX_VALUE;

        if (coins[index] <= amount) {
            count = Math.min(count, dfs(coins, index, amount - coins[index], memo));

            if (count != Integer.MAX_VALUE) {
                count++;
            }
        }

        count = Math.min(count, dfs(coins, index + 1, amount, memo));

        return memo[index][amount] = count;
    }
}