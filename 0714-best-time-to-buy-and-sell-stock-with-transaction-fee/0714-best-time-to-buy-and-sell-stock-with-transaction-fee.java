class Solution {
    public int maxProfit(int[] prices, int fee) {

        int n = prices.length;
        if (n == 1)
            return 0;
        int[][] dp = new int[n][2];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return fun(dp, 0, prices,fee, 0);

    }

    static int fun(int[][] dp, int i, int[] prices,int fee, int bought) {
        if (i >= prices.length)
            return 0;
        if (dp[i][bought] != -1)
            return dp[i][bought];
        int max = 0;

        if (bought == 1) {
            int sell = 0;
            sell = prices[i] + fun(dp, i + 1, prices,fee, 0);

            int skip = 0;
            skip = fun(dp, i + 1, prices,fee, 1);
            max = Math.max(sell, skip);
        } else {
            int buyStock = -prices[i]-fee + fun(dp, i + 1, prices,fee, 1);
            int skip = fun(dp, i + 1, prices, fee,0);
            max = Math.max(buyStock, skip);
        }
        return dp[i][bought] = max;
    }
}