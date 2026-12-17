class Solution {
    static final int mo = 1000000007;

    public int numTilings(int n) {
        long[] dp = new long[n + 1];

        dp[0] = 1;
        if (n >= 1) dp[1] = 1;
        if (n >= 2) dp[2] = 2;

        for (int i = 3; i <= n; i++) {
            dp[i] = (2 * dp[i - 1] + dp[i - 3]) % mo;
        }

        return (int) dp[n];
    }
}