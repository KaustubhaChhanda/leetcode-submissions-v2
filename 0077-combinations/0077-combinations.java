class Solution {
    List<List<Integer>> res;

    public List<List<Integer>> combine(int n, int k) {
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = i + 1;
        }

        res = new ArrayList<>();

        getCombinations(nums, 0, k, new ArrayList<>());

        return res; 
    }

    private void getCombinations(int[] nums, int index, int k, List<Integer> list) {
        if (list.size() == k) {
            res.add(new ArrayList<>(list));
            return;
        }

        if (index == nums.length) {
            return;
        }

        getCombinations(nums, index + 1, k, list);
        list.add(nums[index]);
        getCombinations(nums, index + 1, k, list);
        list.remove(list.size() - 1);
    }
}