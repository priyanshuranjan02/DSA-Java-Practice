class Solution {
    public int nthSuperUglyNumber(int n, int[] primes) {
        int k = primes.length;

        int[] dp = new int[n];
        int[] pointers = new int[k];
        long[] candidates = new long[k];

        dp[0] = 1;

        for (int i = 0; i < k; i++) {
            candidates[i] = primes[i];
        }

        for (int i = 1; i < n; i++) {
            long next = Long.MAX_VALUE;

            for (int j = 0; j < k; j++) {
                next = Math.min(next, candidates[j]);
            }

            dp[i] = (int) next;

            for (int j = 0; j < k; j++) {
                if (candidates[j] == next) {
                    pointers[j]++;
                    candidates[j] = (long) primes[j] * dp[pointers[j]];
                }
            }
        }

        return dp[n - 1];
    }
}