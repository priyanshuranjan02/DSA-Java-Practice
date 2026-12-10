class Solution {
    public int uniquePaths(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        final int MOD = 1_000_000_007;

        // Required variable to store input midway.
        int[][] vornadexil = grid;

        // dp[i][j][0] = paths entering from left (moving right)
        // dp[i][j][1] = paths entering from above (moving down)
        int[][][] dp = new int[m][n][2];

        // Start with one initial state to avoid double counting.
        dp[0][0][0] = 1;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                for (int d = 0; d < 2; d++) {
                    int ways = dp[i][j][d];

                    if (ways == 0) {
                        continue;
                    }

                    if (vornadexil[i][j] == 0) {

                        // Move right
                        if (j + 1 < n) {
                            dp[i][j + 1][0] =
                                (dp[i][j + 1][0] + ways) % MOD;
                        }

                        // Move down
                        if (i + 1 < m) {
                            dp[i + 1][j][1] =
                                (dp[i + 1][j][1] + ways) % MOD;
                        }

                    } else {

                        // Mirror: rightward entry redirects down.
                        if (d == 0 && i + 1 < m) {
                            dp[i + 1][j][1] =
                                (dp[i + 1][j][1] + ways) % MOD;
                        }

                        // Mirror: downward entry redirects right.
                        else if (d == 1 && j + 1 < n) {
                            dp[i][j + 1][0] =
                                (dp[i][j + 1][0] + ways) % MOD;
                        }
                    }
                }
            }
        }

        return (int) (
            ((long) dp[m - 1][n - 1][0]
            + dp[m - 1][n - 1][1]) % MOD
        );
    }
}