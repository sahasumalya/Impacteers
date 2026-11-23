class IntegerBreak {
    public int integerBreak(int n) {
        int dp[] = new int[n+1];
        dp[1] = 1;
        for(int i=2;i<=n;i++){
            int res = i;
            for(int j=1;j<=i/2;j++){
                int prefix = dp[j];
                int suffix = dp[i-j];
                res = Math.max(res, prefix*suffix);
            }
            dp[i] = res;
        }

        int res = 0;
        for(int i=1;i<=n/2;i++){
            res = Math.max(res, dp[i]*dp[n-i]);
        }
        return res;
    }
}
