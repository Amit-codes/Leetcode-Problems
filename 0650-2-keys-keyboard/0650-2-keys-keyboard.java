class Solution {
    int[][] dp;

    public int minSteps(int n) {
        if (n == 1) return 0;
        dp = new int[n + 1][n + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return ops(2, n, 1) + 2;
    }

    int ops(int i, int n, int c) {
        if (i == n) return 0;
        if (i > n) return 10000;

        if (dp[i][c] != -1) {
            return dp[i][c];
        }

        int copy = 10000;

        if (i != c) {
            copy = 1 + ops(i, n, i);
        }

        int paste = 1 + ops(i + c, n, c);

        return dp[i][c] = Math.min(copy, paste);
    }
}