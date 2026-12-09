class Solution {
    Set<List<Integer>> set;

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        set = new HashSet<>();

        getCombinations(candidates, 0, target, new ArrayList<>());

        List<List<Integer>> res = new ArrayList<>();

        for (List<Integer> list : set) {
            res.add(list);
        }

        return res;
    }

    private void getCombinations(int[] arr, int index, int target, List<Integer> list) {
        if (target == 0) {
            set.add(new ArrayList<>(list));
            return;
        }

        for (int i = index; i < arr.length; i++) {
            if (i > index && arr[i] == arr[i - 1]) {
                continue;
            }

            if (arr[i] > target) {
                continue;
            }

            list.add(arr[i]);
            getCombinations(arr, i + 1, target - arr[i], list);
            list.remove(list.size() - 1);
        }
    }
}