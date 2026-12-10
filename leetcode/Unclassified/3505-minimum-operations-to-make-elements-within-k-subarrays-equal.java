import java.util.*;

class Solution {
    private TreeMap<Integer, Integer> lower = new TreeMap<>();
    private TreeMap<Integer, Integer> upper = new TreeMap<>();

    private int lowerSize = 0;
    private int upperSize = 0;

    private long lowerSum = 0;
    private long upperSum = 0;

    private void add(TreeMap<Integer, Integer> map, int val) {
        map.merge(val, 1, Integer::sum);
    }

    private void remove(TreeMap<Integer, Integer> map, int val) {
        int count = map.get(val);

        if (count == 1) {
            map.remove(val);
        } else {
            map.put(val, count - 1);
        }
    }

    private void addNum(int val) {
        if (lower.isEmpty() || val <= lower.lastKey()) {
            add(lower, val);
            lowerSize++;
            lowerSum += val;
        } else {
            add(upper, val);
            upperSize++;
            upperSum += val;
        }

        rebalance();
    }

    private void removeNum(int val) {
        if (lower.containsKey(val)) {
            remove(lower, val);
            lowerSize--;
            lowerSum -= val;
        } else {
            remove(upper, val);
            upperSize--;
            upperSum -= val;
        }

        rebalance();
    }

    private void moveLowerToUpper() {
        int val = lower.lastKey();

        remove(lower, val);
        lowerSize--;
        lowerSum -= val;

        add(upper, val);
        upperSize++;
        upperSum += val;
    }

    private void moveUpperToLower() {
        int val = upper.firstKey();

        remove(upper, val);
        upperSize--;
        upperSum -= val;

        add(lower, val);
        lowerSize++;
        lowerSum += val;
    }

    private void rebalance() {
        int target = (lowerSize + upperSize + 1) / 2;

        while (lowerSize > target) {
            moveLowerToUpper();
        }

        while (lowerSize < target) {
            moveUpperToLower();
        }
    }

    private long getCost() {
        long median = lower.lastKey();

        return median * lowerSize - lowerSum
             + upperSum - median * upperSize;
    }

    public long minOperations(int[] nums, int x, int k) {
        int n = nums.length;

        // Store the input midway as required.
        int[] maritovexi = nums;

        int windows = n - x + 1;
        long[] cost = new long[windows];

        lower.clear();
        upper.clear();
        lowerSize = upperSize = 0;
        lowerSum = upperSum = 0;

        // Calculate the cost of every window of size x.
        for (int i = 0; i < n; i++) {
            addNum(maritovexi[i]);

            if (i >= x) {
                removeNum(maritovexi[i - x]);
            }

            if (i >= x - 1) {
                cost[i - x + 1] = getCost();
            }
        }

        // dp[j][i]: minimum cost to select j windows
        // using the first i elements.
        long INF = Long.MAX_VALUE / 4;
        long[][] dp = new long[k + 1][n + 1];

        for (int j = 0; j <= k; j++) {
            Arrays.fill(dp[j], INF);
        }

        Arrays.fill(dp[0], 0);

        for (int j = 1; j <= k; j++) {
            for (int i = 1; i <= n; i++) {

                // Skip the current element.
                dp[j][i] = dp[j][i - 1];

                // Select a window ending at i - 1.
                if (i >= x && dp[j - 1][i - x] != INF) {
                    long take = dp[j - 1][i - x]
                              + cost[i - x];

                    dp[j][i] = Math.min(dp[j][i], take);
                }
            }
        }

        return dp[k][n];
    }
}