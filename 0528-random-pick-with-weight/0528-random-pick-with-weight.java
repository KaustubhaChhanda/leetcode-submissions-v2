class Solution {
    int[] prefix;
    int total;

    public Solution(int[] w) {
        prefix = new int[w.length];
        prefix[0] = w[0];
        total += prefix[0];

        for (int i = 1; i < prefix.length; i++) {
            prefix[i] = w[i] + prefix[i - 1];
            total += w[i];
        }
    }
    
    public int pickIndex() {
        int target = ThreadLocalRandom.current().nextInt(1, total + 1);

        int left = 0, right = prefix.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (prefix[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(w);
 * int param_1 = obj.pickIndex();
 */