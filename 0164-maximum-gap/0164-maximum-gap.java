class Solution {
    public int maximumGap(int[] nums) {
        if (nums.length < 2) {
            return 0;
        }

        radixSort(nums);
        
        int maxGap = 0;

        for (int i = 1; i < nums.length; i++) {
            maxGap = Math.max(maxGap, nums[i] - nums[i - 1]);
        }

        return maxGap;
    }

    private void radixSort(int[] nums) {
        int max = 0;

        for (int num : nums) {
            if (num > max) {
                max = num;
            } 
        }

        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSort(nums, exp);
        }
    }

    private void countingSort(int[] nums, int exp) {
        int n = nums.length;
        int[] count = new int[10];
        int[] output = new int[n];

        for (int i = 0; i < nums.length; i++) {
            count[nums[i] / exp % 10]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] = count[i] + count[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            output[count[nums[i] / exp % 10] - 1] = nums[i];
            count[nums[i] / exp % 10]--;
        }

        for (int i = 0; i < n; i++) {
            nums[i] = output[i];
        }
    }
}