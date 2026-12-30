class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;
        Integer[] indices = new Integer[n];

        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        Arrays.sort(indices, (a, b) ->
            Integer.compare(tasks[a][0], tasks[b][0])
        );

        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> {
            if (tasks[a][1] != tasks[b][1]) {
                return Integer.compare(tasks[a][1], tasks[b][1]);
            }

            return Integer.compare(a, b);
        });

        int index = 0;
        long time = 0;

        int[] ans = new int[n];
        int i = 0;

        while (i < n) {
            while (index < n &&
                   tasks[indices[index]][0] <= time) {
                pq.offer(indices[index++]);
            }

            if (pq.isEmpty()) {
                time = Math.max(time, tasks[indices[index]][0]);
                continue;
            }

            int curr = pq.poll();
            ans[i++] = curr;
            time += tasks[curr][1];
        }

        return ans;
    }
}