class Solution {
    public int longestSubarray(int[] nums, int limit) {
        Deque<Integer> minDq = new ArrayDeque<>();
        Deque<Integer> maxDq = new ArrayDeque<>();

        int left = 0, max = 0;

        for (int right = 0; right < nums.length; right++) {
            while (!minDq.isEmpty() && minDq.peekFirst() < left) {
                minDq.pollFirst();
            }

            while (!minDq.isEmpty() && nums[minDq.peekLast()] > nums[right]) {
                minDq.pollLast();
            }

            minDq.offerLast(right);

            while (!maxDq.isEmpty() && maxDq.peekFirst() < left) {
                maxDq.pollFirst();
            }

            while (!maxDq.isEmpty() && nums[maxDq.peekLast()] < nums[right]) {
                maxDq.pollLast();
            }

            maxDq.offerLast(right);

            if (nums[maxDq.peekFirst()] - nums[minDq.peekFirst()] <= limit) {
                max = Math.max(max, right - left + 1);
                continue;
            } else {
                while (nums[maxDq.peekFirst()] - nums[minDq.peekFirst()] > limit) {
                    left++;

                    while (!minDq.isEmpty() && minDq.peekFirst() < left) {
                        minDq.pollFirst();
                    }

                    while (!maxDq.isEmpty() && maxDq.peekFirst() < left) {
                        maxDq.pollFirst();
                    }
                }
            }
        }

        return max;
    }
}