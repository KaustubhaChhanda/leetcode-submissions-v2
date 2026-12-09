class Solution {
    Map<Integer, List<Character>> map;
    List<String> res;

    public List<String> letterCombinations(String digits) {
        map = new HashMap<>();

        map.put(2, Arrays.asList('a', 'b', 'c'));
        map.put(3, Arrays.asList('d', 'e', 'f'));
        map.put(4, Arrays.asList('g', 'h', 'i'));
        map.put(5, Arrays.asList('j', 'k', 'l'));
        map.put(6, Arrays.asList('m', 'n', 'o'));
        map.put(7, Arrays.asList('p', 'q', 'r', 's'));
        map.put(8, Arrays.asList('t', 'u', 'v'));
        map.put(9, Arrays.asList('w', 'x', 'y', 'z'));

        res = new ArrayList<>();

        getCombinations(digits, 0, new StringBuilder());

        return res;
    }

    private void getCombinations(String digits, int index, StringBuilder sb) {
        if (index == digits.length()) {
            res.add(new String(sb));
            return;
        }

        int key = digits.charAt(index) - '0';
        List<Character> list = map.get(key);

        for (char ch : list) {
            sb.append(ch);
            getCombinations(digits, index + 1, sb);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}