class Solution {
    public List<String> commonChars(String[] words) {
        List<String> ans = new ArrayList<>();

        Map<Character, Integer> map = new HashMap<>();

        for (char ch : words[0].toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (int i = 1; i < words.length; i++) {
            Map<Character, Integer> temp = new HashMap<>();

            for (char ch : words[i].toCharArray()) {
                temp.put(ch, temp.getOrDefault(ch, 0) + 1);
            }

            for (char ch : map.keySet()) {
                map.put(ch, Math.min(map.get(ch), temp.getOrDefault(ch, 0)));
            }
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            for (int i = 0; i < entry.getValue(); i++) {
                ans.add(String.valueOf(entry.getKey()));
            }
        }

        return ans;
    }
}
