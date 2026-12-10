class Solution {
    public int minSumOfLengths(int[] arr, int target) {
        int n = arr.length;
        int INF = 1_000_000_000;

        int[] dp = new int[n + 1];
        Arrays.fill(dp, INF);

        dp[0] = INF;

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 0);

        int prefixSum = 0;
        int answer = INF;

        for (int i = 1; i <= n; i++) {
            prefixSum += arr[i - 1];

            dp[i] = dp[i - 1];

            int required = prefixSum - target;

            if (map.containsKey(required)) {
                int j = map.get(required);

                int currentLength = i - j;

                if (dp[j] != INF) {
                    answer = Math.min(answer, dp[j] + currentLength);
                }

                dp[i] = Math.min(dp[i], currentLength);
            }

            map.put(prefixSum, i);
        }
        return answer == INF ? -1 : answer;
    }
}