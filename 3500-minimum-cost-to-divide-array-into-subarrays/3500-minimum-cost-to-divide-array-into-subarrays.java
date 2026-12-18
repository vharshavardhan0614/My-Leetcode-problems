class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNum = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNum[i + 1] = prefNum[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        // dp[i] = minimum cost to divide the suffix nums[i..n-1]
        long[] dp = new long[n + 1];
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            dp[i] = Long.MAX_VALUE;
            long suffixCost = prefCost[n] - prefCost[i];
            for (int j = i; j < n; j++) {
                long currSubarrayCost = prefNum[j + 1] * (prefCost[j + 1] - prefCost[i]) 
                                      + (long) k * suffixCost;
                dp[i] = Math.min(dp[i], currSubarrayCost + dp[j + 1]);
            }
        }

        return dp[0];
    }
}