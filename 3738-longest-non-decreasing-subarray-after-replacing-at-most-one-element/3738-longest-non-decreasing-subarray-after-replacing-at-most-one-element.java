class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int maxLen = 1;
        int prevLen = 0;
        int prevEnd = -1;

        int i = 0;
        while (i < n) {
            int currStart = i;
            while (i + 1 < n && nums[i] <= nums[i + 1]) {
                i++;
            }
            int currEnd = i;
            int currLen = currEnd - currStart + 1;

            maxLen = Math.max(maxLen, currLen);

            if (prevLen > 0) {
                maxLen = Math.max(maxLen, Math.max(prevLen, currLen) + 1);

                boolean canReplacePrevEnd = (prevLen >= 2 && nums[prevEnd - 1] <= nums[currStart]);
                boolean canReplaceCurrStart = (currLen >= 2 && nums[prevEnd] <= nums[currStart + 1]);

                if (canReplacePrevEnd || canReplaceCurrStart) {
                    maxLen = Math.max(maxLen, prevLen + currLen);
                }
            }
            prevLen = currLen;
            prevEnd = currEnd;
            i++;
        }

        return maxLen;
    }
}
