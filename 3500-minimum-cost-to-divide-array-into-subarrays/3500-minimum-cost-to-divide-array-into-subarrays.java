class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] a = new long[n + 1];
        long[] b = new long[n + 1];
        long[] dp = new long[n + 1];

        for (int i = 0; i < n; i++) {
            a[i + 1] = a[i] + nums[i];
            b[i + 1] = b[i] + cost[i];
        }

        for (int i = 1; i <= n; i++) {
            dp[i] = Long.MAX_VALUE;

            for (int j = 0; j < i; j++) {
                long val = a[i] * (b[i] - b[j])
                         + (long) k * (b[n] - b[j]);

                dp[i] = Math.min(dp[i], dp[j] + val);
            }
        }

        return dp[n];
    }
}