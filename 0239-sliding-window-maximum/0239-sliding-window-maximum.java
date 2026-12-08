class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> nums[b] - nums[a]);
        int[] ans = new int[nums.length - k + 1];
        int index = 0;

        for (int i = 0; i < nums.length;  i++) {
            if (i < k - 1) {
                pq.offer(i);
                continue;
            }

            pq.offer(i);

            while (!pq.isEmpty() && pq.peek() < i - k + 1) {
                pq.poll();
            }

            ans[index++] = nums[pq.peek()];
        }

        return ans;
    }
}