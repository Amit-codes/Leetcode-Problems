class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        int len = s.length();
        int i = 0;

        for (int j = 0; j < n; j++) {
            for (int k = 0; k < words[j].length(); k++) {

                if (i >= len)
                    return false;

                if (words[j].charAt(k) != s.charAt(i++))
                    return false;
            }
            if (i == len)
                return true;
        }

        return false;
    }
}