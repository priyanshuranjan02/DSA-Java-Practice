class Solution {
    public int numOfSubarrays(int[] arr) {
        final int MOD = 1_000_000_007;

        long even = 1; // Empty prefix sum
        long odd = 0;
        long ans = 0;

        int prefix = 0;

        for (int num : arr) {
            prefix += num;

            if (prefix % 2 == 0) {
                ans = (ans + odd) % MOD;
                even++;
            } else {
                ans = (ans + even) % MOD;
                odd++;
            }
        }

        return (int) ans;
    }
}