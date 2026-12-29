
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int total = 1 << n;

        int[] need = new int[n];

        for (int[] e : edges) {
            need[e[1]] |= (1 << e[0]);
        }

        int[] dp = new int[total];
        java.util.Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                if ((mask & need[i]) == need[i]) {

                    int newMask = mask | (1 << i);

                    dp[newMask] = Math.max(
                        dp[newMask],
                        dp[mask] + score[i] * pos
                    );
                }
            }
        }

        return dp[total - 1];
    }
}
