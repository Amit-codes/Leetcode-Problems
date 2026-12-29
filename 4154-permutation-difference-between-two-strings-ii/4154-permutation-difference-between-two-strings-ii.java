class Solution {
    public long findPermutationDifference(String s, String t) {

        Map<Character, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < t.length(); i++) {
            map.putIfAbsent(t.charAt(i), new ArrayList<>());
            map.get(t.charAt(i)).add(i);
        }

        int[] count = new int[26];
        long permutation = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            int index = map.get(ch).get(count[ch - 'a']);

            permutation += Math.abs(i - index);

            count[ch - 'a']++;
        }

        return permutation;
    }
}