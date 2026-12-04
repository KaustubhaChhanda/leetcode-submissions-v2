class Solution {
    class CharFreq {
        char ch;
        int freq;

        CharFreq(char ch, int freq) {
            this.ch = ch;
            this.freq = freq;
        }
    }

    public String frequencySort(String s) {
        Map<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        List<CharFreq> list = new ArrayList<>();

        for (char key : map.keySet()) {
            list.add(new CharFreq(key, map.get(key)));
        }

        Collections.sort(list, (a, b) -> b.freq - a.freq);

        StringBuilder sb = new StringBuilder();

        for (CharFreq cf : list)  {
            for (int i = 0; i < cf.freq; i++) {
                sb.append(cf.ch);
            }
        }

        return sb.toString();
    }
}