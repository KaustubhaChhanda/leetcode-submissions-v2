class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int n = nums.length;
        int[] dup = new int[n];

        for (int i = 0; i < n; i++) {
            dup[i] = nums[i];
        }

        Arrays.sort(dup);

        int left = 0;

        while (left < n && dup[left] == nums[left]) {
            left++;
        }

        if (left == n) {
            return 0;
        }

        int right = n - 1;

        while (right >= 0 && dup[right] == nums[right]) {
            right--;
        }

        return right - left + 1;
    }
}