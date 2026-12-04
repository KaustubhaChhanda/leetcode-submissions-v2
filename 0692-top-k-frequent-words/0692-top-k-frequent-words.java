class Solution {
    class StrFreq {
        String str;
        int freq;

        StrFreq(String str, int freq) {
            this.str = str;
            this.freq = freq;
        }
    }

    public List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> map = new HashMap<>();

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }    

        List<StrFreq> list = new ArrayList<>();

        for (String key : map.keySet()) {
            list.add(new StrFreq(key, map.get(key)));
        }

        Collections.sort(list, (a, b) -> {
            if (a.freq == b.freq) {
                return a.str.compareTo(b.str);
            } else {
                return b.freq - a.freq;
            }
        });

        List<String> ans = new ArrayList<>();

        for (int i = 0; i < k; i++) {
            ans.add(list.get(i).str);
        }

        return ans;
    }
}