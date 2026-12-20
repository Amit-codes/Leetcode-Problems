class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        Map<Character, Integer> map = new HashMap<>();
        int i=0;
        for (char ch : chars.toCharArray()) {
            map.put(ch, limits[i++]);
        }
        int point = 0;
        for (char c : word.toCharArray()) {
            if (map.getOrDefault(c,0) > 0) {
                point++;
                map.put(c,map.get(c)-1);
            }

        }
        return point;
    }
}