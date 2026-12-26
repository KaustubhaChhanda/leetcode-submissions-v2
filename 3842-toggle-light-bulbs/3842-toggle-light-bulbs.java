class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[101];

        for (int bulb : bulbs) {
            arr[bulb]++;
        }

        List<Integer> list = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            if (arr[i] % 2 == 1) {
                list.add(i);
            }
        }

        return list;
    }
}