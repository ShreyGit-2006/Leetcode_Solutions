class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];

        int ef = st(nums, 1, n-1);
        int el = st(nums, 0, n-2);

        return Math.max(ef, el);
    }

    public int st(int[] nums, int i, int j) {
        int[] dp = new int[nums.length + 2];

        for(int k = j; k >= i; k--) {
            int r = nums[k] + dp[k+2];
            int s = dp[k+1];

            dp[k] = Math.max(r, s);
        }

        return dp[i];
    }
}