class Solution {
    List<List<Integer>> res;

    public List<List<Integer>> subsets(int[] nums) {
        res = new ArrayList<>();
        getSubsets(nums, 0, new ArrayList<>());

        return res;    
    }

    private void getSubsets(int[] nums, int index, List<Integer> list) {
        if (index == nums.length) {
            res.add(new ArrayList<>(list));
            return;
        }

        getSubsets(nums, index + 1, list);
        list.add(nums[index]);
        getSubsets(nums, index + 1, list);
        list.remove(list.size() - 1);
    }
}