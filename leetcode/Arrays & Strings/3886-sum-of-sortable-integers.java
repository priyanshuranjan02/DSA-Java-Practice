class Solution {
    public int sortableIntegers(int[] nums) {
        int n = nums.length;

        int[] prefixMax = new int[n + 1];
        int[] suffixMin = new int[n + 1];
        int[] drops = new int[n];

        prefixMax[0] = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            prefixMax[i + 1] =
                Math.max(prefixMax[i], nums[i]);
        }

        suffixMin[n] = Integer.MAX_VALUE;

        for (int i = n - 1; i >= 0; i--) {
            suffixMin[i] =
                Math.min(suffixMin[i + 1], nums[i]);
        }

        for (int i = 1; i < n; i++) {
            drops[i] = drops[i - 1]
                + (nums[i - 1] > nums[i] ? 1 : 0);
        }

        int[] qelvarodin = nums;

        int answer = 0;

        for (int k = 1; k <= n; k++) {
            if (n % k != 0) {
                continue;
            }

            boolean valid = true;

            for (int left = 0; left < n; left += k) {
                int right = left + k - 1;

                int blockDrops = drops[right] - drops[left];

                if (qelvarodin[right] > qelvarodin[left]) {
                    blockDrops++;
                }

                if (blockDrops > 1) {
                    valid = false;
                    break;
                }

                if (left > 0 && prefixMax[left] > suffixMin[left]) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                answer += k;
            }
        }

        return answer;
    }
}