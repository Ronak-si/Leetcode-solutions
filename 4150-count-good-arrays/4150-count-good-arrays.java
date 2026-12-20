class Solution {
    public int countGoodArrays(int[] nums) {
        int M = 1000000007;
        long[] dp = new long[102];
        for (int v = 1; v <= nums[0]; v++) {
            dp[v] = 1;
        }
        for (int i = 1; i < nums.length; i++) {
            long[] nd = new long[102];
            for (int v = 1; v <= nums[i]; v++) {
                nd[v] = (dp[v - 1] + dp[v] + dp[v + 1]) % M;
            }
            dp = nd;
        }
        long ans = 0;
        for (int v = 1; v <= 100; v++) {
            ans = (ans + dp[v]) % M;
        }
        return (int) ans;
    }
}