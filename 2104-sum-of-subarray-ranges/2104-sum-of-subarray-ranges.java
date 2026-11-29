class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long[] left = new long[n];
        long[] right = new long[n];
        int[] stack = new int[n];
        int top = -1;

        for (int i = 0; i < n; i++) {
            while (top != -1 && nums[stack[top]] >= nums[i]) {
                top--;
            }

            int prevIdx = top == -1 ? -1 : stack[top];
            left[i] = i - prevIdx;

            stack[++top] = i;
        }

        top = -1;

        for (int i = n - 1; i >= 0; i--) {
            while (top != -1 && nums[stack[top]] > nums[i]) {
                top--;
            }

            int nextIdx = top == -1 ? n : stack[top];
            right[i] = nextIdx - i;

            stack[++top] = i;
        }

        long res = 0;

        for (int i = 0; i < n; i++) {
            res -= nums[i] * left[i] * right[i];
        }

        top = -1;

        for (int i = 0; i < n; i++) {
            while (top != -1 && nums[stack[top]] <= nums[i]) {
                top--;
            }

            int prevIdx = top == -1 ? -1 : stack[top];
            left[i] = i - prevIdx;

            stack[++top] = i;
        }

        top = -1;

        for (int i = n - 1; i >= 0; i--) {
            while (top != -1 && nums[stack[top]] < nums[i]) {
                top--;
            }

            int nextIdx = top == -1 ? n : stack[top];
            right[i] = nextIdx - i;

            stack[++top] = i;
        }

        for (int i = 0; i < n; i++) {
            res += nums[i] * left[i] * right[i];
        }

        return res;
    }
}