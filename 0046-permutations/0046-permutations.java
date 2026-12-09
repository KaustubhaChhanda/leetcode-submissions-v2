class Solution {
    List<List<Integer>> res;

    public List<List<Integer>> permute(int[] nums) {
        res = new ArrayList<>();

        getPermutations(nums, new boolean[nums.length], new ArrayList<>());

        return res;    
    }

    private void getPermutations(int[] nums, boolean[] taken, List<Integer> list) {
        if (list.size() == nums.length) {
            res.add(new ArrayList<>(list));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (!taken[i]) {
                list.add(nums[i]);
                taken[i] = true;
                getPermutations(nums, taken, list);
                taken[i] = false;
                list.remove(list.size() - 1);
            }
        }
    }
}