class Solution {
    public int integerBreak(int n) {
        int[] dp=new int[n];
        Arrays.fill(dp,-1);
        return fun(n,dp);
    }
    private int fun(int n,int[] dp){
        if(dp[n-1]!=-1) return dp[n-1];
        int result=1;
        for(int i=1;i<n;i++){
            int prod=i*Math.max(n-i,fun(n-i,dp));
            result=Math.max(prod,result);
        }
        return dp[n-1]=result;
    }
}