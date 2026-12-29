class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];

        for (int[] edge : edges) {
            pre[edge[1]] |= (1 << edge[0]);
        }

        int total = 1 << n;

        int[] dp = new int[total];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {
            if (dp[mask] == -1) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {
                int bit = 1 << i;

                if ((mask & bit) != 0) {
                    continue;
                }

                if ((mask & pre[i]) == pre[i]) {
                    int nextMask = mask | bit;

                    dp[nextMask] = Math.max(
                        dp[nextMask],
                        dp[mask] + score[i] * position
                    );
                }
            }
        }

        return dp[total - 1];
    }
}