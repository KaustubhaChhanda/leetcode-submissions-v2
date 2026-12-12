class Solution {
    int index = 0;

    public String decodeString(String s) {
        return decode(s);
    }

    private String decode(String s) {
        StringBuilder sb = new StringBuilder();
        int mul = 0;

        while (index < s.length()) {
            char ch = s.charAt(index);
            index++;

            if (Character.isLetter(ch)) {
                sb.append(ch);
            } else if (Character.isDigit(ch)) {
                mul *= 10;
                mul += ch - '0';
            } else if (ch == '[') {
                sb.append(decode(s).repeat(mul));
                mul = 0;
            } else {
                return sb.toString();
            }
        }

        return sb.toString();
    }
}