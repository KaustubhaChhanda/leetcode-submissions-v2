class Solution {
    public int[] plusOne(int[] digits) {
        int carry = 1;

        List<Integer> list = new ArrayList<>();
        
        for (int i = digits.length - 1; i >= 0; i--) {
            carry += digits[i];

            list.add(0, carry % 10);

            carry /= 10;
        }

        if (carry != 0) {
            list.add(0, carry);
        }

        int[] ans = new int[list.size()];

        for (int i = 0; i < ans.length; i++) {
            ans[i] = list.get(i);
        }

        return ans;
    }
}