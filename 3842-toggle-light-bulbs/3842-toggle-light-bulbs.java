class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer, Integer> map = new HashMap<>();

        for (Integer bulb : bulbs) {
            map.put(bulb, map.getOrDefault(bulb, 0) + 1);
        }

        List<Integer> list = new ArrayList<>();

        for (int key : map.keySet()) {
            if (map.get(key) % 2 == 1) {
                list.add(key);
            }
        }

        Collections.sort(list);

        return list;
    }
}