class Solution {
    Set<List<Integer>> set;

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        
        set = new HashSet<>();

        getCombinations(candidates, 0, 0, target, new ArrayList<>());

        List<List<Integer>> res = new ArrayList<>();

        for (List<Integer> list : set) {
            res.add(list);
        }

        return res;
    }

    private void getCombinations(int[] candidates, int index, int sum, int target, List<Integer> list) {
        if (sum == target) {
            set.add(new ArrayList<>(list));
            return;
        }

        if (sum > target) {
            return;
        }

        if (index == candidates.length) {
            return;
        }

        getCombinations(candidates, index + 1, sum, target, list);
        list.add(candidates[index]);
        getCombinations(candidates, index, sum + candidates[index], target, list);
        getCombinations(candidates, index + 1, sum + candidates[index], target, list);
        list.remove(list.size() - 1);
    }
}