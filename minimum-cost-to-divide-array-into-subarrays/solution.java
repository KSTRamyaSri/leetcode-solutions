class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNum = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNum[i + 1] = prefNum[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        long totalCost = prefCost[n];

        // dp[i] = minimum cost to partition suffix nums[i..n-1]
        for (int i = n - 1; i >= 0; i--) {
            long best = Long.MAX_VALUE;
            long suffixCost = totalCost - prefCost[i];

            for (int r = i; r < n; r++) {
                long subCost = prefCost[r + 1] - prefCost[i];
                long cur = prefNum[r + 1] * subCost + k * suffixCost + dp[r + 1];
                best = Math.min(best, cur);
            }
            dp[i] = best;
        }

        return dp[0];
    }
}
