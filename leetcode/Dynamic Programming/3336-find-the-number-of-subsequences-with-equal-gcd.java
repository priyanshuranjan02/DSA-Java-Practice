class Solution {
    private static final int MOD = 1_000_000_007;
    private static final int MAX = 200;
    private static final int SIZE = 201;

    public int subsequencePairCount(int[] nums) {
        int[][] gcd = new int[SIZE][SIZE];

        for (int i = 0; i <= MAX; i++) {
            for (int j = 1; j <= MAX; j++) {
                gcd[i][j] = findGcd(i, j);
            }
        }

        int totalStates = SIZE * SIZE;

        long[] dp = new long[totalStates];
        long[] next = new long[totalStates];

        dp[0] = 1;

        for (int num : nums) {
            Arrays.fill(next, 0);

            for (int g1 = 0; g1 <= MAX; g1++) {
                int base = g1 * SIZE;
                int newG1 = gcd[g1][num];
                int newBase = newG1 * SIZE;

                for (int g2 = 0; g2 <= MAX; g2++) {
                    int index = base + g2;
                    long ways = dp[index];

                    if (ways == 0) {
                        continue;
                    }

                    next[index] += ways;

                    if (next[index] >= MOD) {
                        next[index] -= MOD;
                    }

                    int index1 = newBase + g2;

                    next[index1] += ways;

                    if (next[index1] >= MOD) {
                        next[index1] -= MOD;
                    }

                    int newG2 = gcd[g2][num];
                    int index2 = base + newG2;

                    next[index2] += ways;

                    if (next[index2] >= MOD) {
                        next[index2] -= MOD;
                    }
                }
            }

            long[] temp = dp;
            dp = next;
            next = temp;
        }

        long answer = 0;

        for (int g = 1; g <= MAX; g++) {
            answer += dp[g * SIZE + g];

            if (answer >= MOD) {
                answer -= MOD;
            }
        }

        return (int) answer;
    }

    private int findGcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}