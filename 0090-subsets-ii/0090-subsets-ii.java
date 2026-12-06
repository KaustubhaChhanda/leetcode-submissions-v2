class Solution {
    Set<List<Integer>> set;

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        
        set = new HashSet<>();
        getSubsets(nums, 0, new ArrayList<>());

        List<List<Integer>> res = new ArrayList<>();

        for (List<Integer> list : set) {
            res.add(list);
        }   

        return res;
    }

    private void getSubsets(int[] nums, int index, List<Integer> list) {
        if (index == nums.length) {
            set.add(new ArrayList<>(list));
            return;
        }

        getSubsets(nums, index + 1, list);
        list.add(nums[index]);
        getSubsets(nums, index + 1, list);
        list.remove(list.size() - 1);
    }
}