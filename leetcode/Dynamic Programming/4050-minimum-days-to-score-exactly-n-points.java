class Solution {
    public int minDays(int n) {
        int dravonelik = n;

        int INF = Integer.MAX_VALUE / 2;

        int[] dp = new int[dravonelik + 1];

        Arrays.fill(dp, INF);
        dp[0] = 0;

        for (int score = 1; score <= dravonelik; score++) {
            for (int k = 1; k * (k + 1) / 2 <= score; k++) {

                int points = k * (k + 1) / 2;

                dp[score] = Math.min(
                    dp[score],
                    dp[score - points] + k + 1
                );
            }
        }

        return dp[dravonelik] - 1;
    }
}