class Solution {
    private static final long MOD = 1_000_000_007L;

    private int n;
    private long[] sum;
    private long[] squareSum;
    private long[] lazy;

    public int sumCounts(int[] nums) {
        n = nums.length;
        sum = new long[4 * n];
        squareSum = new long[4 * n];
        lazy = new long[4 * n];

        Map<Integer, Integer> lastSeen = new HashMap<>();
        long answer = 0;

        for (int i = 0; i < n; i++) {
            int previous = lastSeen.getOrDefault(nums[i], -1);

            update(1, 0, n - 1, previous + 1, i);

            answer = (answer + squareSum[1]) % MOD;

            lastSeen.put(nums[i], i);
        }

        return (int) answer;
    }

    private void apply(int node, int left, int right, long add) {
        long len = right - left + 1L;

        squareSum[node] = (
            squareSum[node]
            + 2L * add % MOD * sum[node] % MOD
            + add * add % MOD * len % MOD
        ) % MOD;

        sum[node] = (sum[node] + add * len) % MOD;
        lazy[node] += add;
    }

    private void pushDown(int node, int left, int right) {
        if (lazy[node] == 0 || left == right) {
            return;
        }

        int mid = left + (right - left) / 2;
        long add = lazy[node];

        apply(node * 2, left, mid, add);
        apply(node * 2 + 1, mid + 1, right, add);

        lazy[node] = 0;
    }

    private void update(int node, int left, int right,
                        int ql, int qr) {
        if (ql > right || qr < left) {
            return;
        }

        if (ql <= left && right <= qr) {
            apply(node, left, right, 1);
            return;
        }

        pushDown(node, left, right);

        int mid = left + (right - left) / 2;

        update(node * 2, left, mid, ql, qr);
        update(node * 2 + 1, mid + 1, right, ql, qr);

        sum[node] = (sum[node * 2] + sum[node * 2 + 1]) % MOD;
        squareSum[node] =
            (squareSum[node * 2] + squareSum[node * 2 + 1]) % MOD;
    }
}