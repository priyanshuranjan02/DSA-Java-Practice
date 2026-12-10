class Solution {
    public int[] gcdValues(int[] nums, long[] queries) {
        int max = 0;

        for (int x : nums) {
            max = Math.max(max, x);
        }

        int[] freq = new int[max + 1];

        for (int x : nums) {
            freq[x]++;
        }

        long[] gcdCount = new long[max + 1];

        for (int g = max; g >= 1; g--) {
            long total = 0;

            for (int multiple = g; multiple <= max; multiple += g) {
                total += freq[multiple];
            }

            gcdCount[g] = total * (total - 1) / 2;

            for (int multiple = g + g; multiple <= max; multiple += g) {
                gcdCount[g] -= gcdCount[multiple];
            }
        }

        for (int i = 2; i <= max; i++) {
            gcdCount[i] += gcdCount[i - 1];
        }

        int[] answer = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {

            long q = queries[i];

            int left = 1;
            int right = max;

            while (left < right) {
                int mid = left + (right - left) / 2;

                if (gcdCount[mid] > q) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }

            answer[i] = left;
        }
        return answer;
    }
}