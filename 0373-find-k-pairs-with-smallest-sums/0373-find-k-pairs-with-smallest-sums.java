class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<List<Integer>> result = new ArrayList<>();

        if (nums1.length == 0 || nums2.length == 0 || k == 0) {
            return result;
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        Set<String> set = new HashSet<>();

        pq.offer(new int[]{nums1[0] + nums2[0], 0, 0});
        set.add("0,0");

        while (k > 0 && !pq.isEmpty()) {
            int[] curr = pq.poll();
            int i = curr[1];
            int j = curr[2];

            result.add(Arrays.asList(nums1[i], nums2[j]));

            if (i + 1 < nums1.length && !set.contains((i + 1) + "," + j)) {
                pq.offer(new int[]{
                    nums1[i + 1] + nums2[j],
                    i + 1,
                    j
                });

                set.add((i + 1) + "," + j);
            }

            if (j + 1 < nums2.length && !set.contains(i + "," + (j + 1))) {
                pq.offer(new int[]{
                    nums1[i] + nums2[j + 1],
                    i,
                    j + 1
                });

                set.add(i + "," + (j + 1));
            }

            k--;
        }

        return result;
    }
}