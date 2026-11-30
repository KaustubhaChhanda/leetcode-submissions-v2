
class Solution {
    public int peopleAwareOfSecret(int n, int delay, int forget) {
        int MOD = 1_000_000_007;
        int[] memo = new int[n + 1];

        memo[1] = 1;

        for (int i = 2; i <= n; i++) {
            long sum = 0;

            int start = Math.max(1, i - forget + 1);
            int end = i - delay;

            for (int j = start; j <= end; j++) {
                sum = (sum + memo[j]) % MOD;
            }

            memo[i] = (int) sum;
        }

        long ans = 0;

        for (int i = Math.max(1, n - forget + 1); i <= n; i++) {
            ans = (ans + memo[i]) % MOD;
        }

        return (int) ans;
    }
}