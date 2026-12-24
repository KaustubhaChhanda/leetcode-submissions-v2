class Solution {
    int min = 0, max = 0;

    public int findTargetSumWays(int[] nums, int target) {
        for (int num : nums) {
            min -= Math.abs(num);
            max += Math.abs(num);
        }

        return findWays(nums, 0, target, new Integer[nums.length][max - min + 1]);
    }

    private int findWays(int[] nums, int index, int target, Integer[][] memo) {
        if (index == nums.length) {
            if (target == 0) {
                return 1;
            } else {
                return 0;
            }
        }

        if (target < min || target > max) {
            return 0;
        }

        if (memo[index][target - min] != null) {
            return memo[index][target - min];
        }

        return memo[index][target - min] = findWays(nums, index + 1, target + nums[index], memo) + findWays(nums, index + 1, target - nums[index], memo);
    }
}