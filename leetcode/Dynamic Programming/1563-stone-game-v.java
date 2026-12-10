class Solution {
    private int[][] memo;
    private int[] prefix;

    public int stoneGameV(int[] stoneValue) {
        int n = stoneValue.length;

        prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + stoneValue[i];
        }

        memo = new int[n][n];

        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }

        return dfs(0, n - 1);
    }

    private int dfs(int l, int r) {
        if (l >= r) {
            return 0;
        }

        if (memo[l][r] != -1) {
            return memo[l][r];
        }

        int ans = 0;

        for (int k = l; k < r; k++) {
            int leftSum = prefix[k + 1] - prefix[l];
            int rightSum = prefix[r + 1] - prefix[k + 1];

            if (leftSum < rightSum) {
                ans = Math.max(
                    ans,
                    leftSum + dfs(l, k)
                );

            } else if (leftSum > rightSum) {
                ans = Math.max(
                    ans,
                    rightSum + dfs(k + 1, r)
                );
            } else {
                ans = Math.max(
                    ans,
                    Math.max(
                        leftSum + dfs(l, k),
                        rightSum + dfs(k + 1, r)
                    )
                );
            }
        }

        return memo[l][r] = ans;
    }
}