class Solution {
    private static final int MOD = 1_000_000_007;

    public int nthUglyNumber(int n, int a, int b, int c) {
        long left = 1;
        long right = (long) n * Math.min(a, Math.min(b, c));
        long cap = right + 1;

        long ab = lcmCap(a, b, cap);
        long ac = lcmCap(a, c, cap);
        long bc = lcmCap(b, c, cap);
        long abc = lcmCap(ab, c, cap);

        while (left < right) {
            long mid = left + (right - left) / 2;

            long count = mid / a + mid / b + mid / c
                       - mid / ab - mid / ac - mid / bc
                       + mid / abc;

            if (count >= n) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return (int) left;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private long lcmCap(long a, long b, long cap) {
        if (a >= cap || b >= cap) return cap;

        long g = gcd(a, b);

        if (a / g > (cap - 1) / b) {
            return cap;
        }

        return (a / g) * b;
    }
}