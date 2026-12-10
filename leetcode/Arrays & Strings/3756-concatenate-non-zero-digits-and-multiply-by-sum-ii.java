class Solution {
    static final int MOD = 1_000_000_007;

    public int[] sumAndMultiply(String s, int[][] queries) {
        int m = s.length();

        long[] prefixX   = new long[m + 1];
        long[] prefixSum = new long[m + 1];
        long[] prefixPow = new long[m + 1];

        prefixPow[0] = 1;

        for (int i = 0; i < m; i++) {
            int d = s.charAt(i) - '0';
            if (d != 0) {
                prefixX[i + 1]   = (prefixX[i] * 10 + d) % MOD;
                prefixSum[i + 1] = (prefixSum[i] + d) % MOD;
                prefixPow[i + 1] = (prefixPow[i] * 10) % MOD;
            } else {
                prefixX[i + 1]   = prefixX[i];
                prefixSum[i + 1] = prefixSum[i];
                prefixPow[i + 1] = prefixPow[i];
            }
        }

        int[] ans = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {
            int l = queries[i][0], r = queries[i][1];

            long pow = (prefixPow[r + 1] * modInverse(prefixPow[l], MOD)) % MOD;
            long x   = (prefixX[r + 1] - prefixX[l] * pow % MOD + MOD) % MOD;
            long sum = (prefixSum[r + 1] - prefixSum[l] + MOD) % MOD;

            ans[i] = (int) (x * sum % MOD);
        }

        return ans;
    }

    private long modInverse(long a, long mod) {
        return modPow(a, mod - 2, mod);
    }

    private long modPow(long base, long exp, long mod) {
        long result = 1;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1) == 1) result = result * base % mod;
            base = base * base % mod;
            exp >>= 1;
        }
        return result;
    }
}