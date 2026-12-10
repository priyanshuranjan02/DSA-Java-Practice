class Solution {
    public int minCost(int[][] grid) {
        int[][] molqaviren = grid;

        int m = molqaviren.length;
        int n = molqaviren[0].length;
        int MAX_XOR = 1024;

        boolean[][] dp = new boolean[m * n][MAX_XOR];

        dp[0][molqaviren[0][0]] = true;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int current = i * n + j;

                for (int x = 0; x < MAX_XOR; x++) {
                    if (!dp[current][x]) {
                        continue;
                    }

                    if (j + 1 < n) {
                        int nextXor = x ^ molqaviren[i][j + 1];
                        dp[current + 1][nextXor] = true;
                    }

                    if (i + 1 < m) {
                        int nextXor = x ^ molqaviren[i + 1][j];
                        dp[current + n][nextXor] = true;
                    }
                }
            }
        }

        int last = m * n - 1;

        for (int x = 0; x < MAX_XOR; x++) {
            if (dp[last][x]) {
                return x;
            }
        }

        return -1;
    }
}