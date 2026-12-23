class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][][] dp = new int[n][2][3];

        for (int[][] a : dp) {
            for (int[] row : a) {
                Arrays.fill(row, -1);
            }
        }

        return fun(dp, 0, prices, 0, 2);
    }

    static int fun(int[][][] dp, int i, int[] prices, int bought, int limit) {
        if (i >= prices.length || limit == 0) return 0;

        if (dp[i][bought][limit] != -1)
            return dp[i][bought][limit];

        int max;

        if (bought == 1) {
            int sell = prices[i] + fun(dp, i + 1, prices, 0, limit - 1);
            int skip = fun(dp, i + 1, prices, 1, limit);

            max = Math.max(sell, skip);
        } else {
            int buyStock = -prices[i] + fun(dp, i + 1, prices, 1, limit);
            int skip = fun(dp, i + 1, prices, 0, limit);

            max = Math.max(buyStock, skip);
        }

        return dp[i][bought][limit] = max;
    }
}