class Solution {
    int max = 0, min = 0;

    public boolean canPartition(int[] nums) {      
        for (int num : nums) {
            min -= num;
            max += num;
        }

        return dfs(nums, 0, 0, new Boolean[nums.length][max - min + 1]);
    }

    private boolean dfs(int[] nums, int index, int curr, Boolean[][] memo) {
        if (index == nums.length) {
            if (curr == 0) {
                return true;
            } else {
                return false;
            }
        }

        if (curr < min || curr > max) {
            return false;
        }

        if (memo[index][curr - min] != null) {
            return memo[index][curr - min];
        }

        return memo[index][curr - min] = dfs(nums, index + 1, curr - nums[index], memo) || dfs(nums, index + 1, curr + nums[index], memo);
    }
}