class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];

        for (char task : tasks) {
            freq[task - 'A']++;
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);

        for (int f : freq) {
            if (f > 0) {
                pq.offer(f);
            }
        }

        int count = 0;

        while (!pq.isEmpty()) {
            List<Integer> list = new ArrayList<>();
            int executed = 0;

            for (int i = 0; i <= n; i++) {
                if (!pq.isEmpty()) {
                    int curr = pq.poll();
                    curr--;
                    executed++;

                    if (curr > 0) {
                        list.add(curr);
                    }
                }
            }

            for (int task : list) {
                pq.offer(task);
            }

            count += executed;

            if (!pq.isEmpty()) {
                count += n - executed + 1;
            }
        }

        return count;
    }
}