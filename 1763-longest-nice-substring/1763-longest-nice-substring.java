class Solution {
    public String longestNiceSubstring(String s) {
        int maxLen = 0;
        String str = "";

        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 2; j <= s.length(); j++) {
                if ((j - i) > maxLen && verify(s, i, j)) {
                    maxLen = j - i;
                    str = s.substring(i, j);
                }
            }
        }

        return str;
    }

    private boolean verify(String s, int start, int end) {
        int[] small = new int[26];
        int[] capital = new int[26];

        for (int i = start; i < end; i++) {
            char ch = s.charAt(i);

            if (ch >= 'a') {
                small[ch - 'a']++;
            } else {
                capital[ch - 'A']++;
            }
        }

        for (int i = 0; i < 26; i++) {
            if (small[i] > 0 && capital[i] == 0 || capital[i] > 0 && small[i] == 0) {
                return false;
            }
        }

        return true;
    }
}