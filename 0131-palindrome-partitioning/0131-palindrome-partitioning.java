class Solution {
    List<List<String>> res;

    public List<List<String>> partition(String s) {
        res = new ArrayList<>();

        getPartitions(s, -1, new ArrayList<>());

        return res;
    }

    private void getPartitions(String s, int right, List<String> list) {
        if (right == s.length() - 1) {
            res.add(new ArrayList<>(list));
            return;
        }

        for (int i = right + 1; i < s.length(); i++) {
            String substr = s.substring(right + 1, i + 1);

            if (isPalindrome(substr)) {
                list.add(substr);

                getPartitions(s, i, list);

                list.remove(list.size() - 1);
            }
        }
    }

    private boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}