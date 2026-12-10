import java.util.*;

class Solution {

    public int smallestUniqueSubarray(int[] nums) {
        int n = nums.length;

        int[] sa = buildSuffixArray(nums);
        int[] rank = new int[n];
        int[] lcp = new int[n];

        // Store suffix positions in sorted order
        for (int i = 0; i < n; i++) {
            rank[sa[i]] = i;
        }

        // Kasai's algorithm
        int h = 0;

        for (int i = 0; i < n; i++) {
            int r = rank[i];

            if (r == 0) {
                continue;
            }

            int j = sa[r - 1];

            while (i + h < n && j + h < n &&
                   nums[i + h] == nums[j + h]) {
                h++;
            }

            lcp[r] = h;

            if (h > 0) {
                h--;
            }
        }

        // Find minimum unique subarray length
        int ans = n;

        for (int r = 0; r < n; r++) {
            int maxLcp = lcp[r];

            if (r + 1 < n) {
                maxLcp = Math.max(maxLcp, lcp[r + 1]);
            }

            int requiredLength = maxLcp + 1;

            if (requiredLength <= n - sa[r]) {
                ans = Math.min(ans, requiredLength);
            }
        }

        return ans;
    }

    // Build suffix array using doubling + counting sort
    private int[] buildSuffixArray(int[] nums) {
        int n = nums.length;

        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        
        Map<Integer, Integer> compressed = new HashMap<>();
        int classes = 0;
        
        for (int value : sorted) {
            if (!compressed.containsKey(value)) {
                compressed.put(value, ++classes);
            }
        }
        
        int[] rank = new int[n];
        
        for (int i = 0; i < n; i++) {
            rank[i] = compressed.get(nums[i]);
        }

        int[] sa = new int[n];
        int[] temp = new int[n];

        for (int i = 0; i < n; i++) {
            sa[i] = i;
        }

        for (int k = 1; k < n; k *= 2) {

            countingSort(sa, temp, rank, k, classes, true);
            countingSort(temp, sa, rank, k, classes, false);

            int[] newRank = new int[n];
            int newClasses = 1;

            newRank[sa[0]] = newClasses;

            for (int i = 1; i < n; i++) {
                int a = sa[i - 1];
                int b = sa[i];

                int aSecond = a + k < n ? rank[a + k] : 0;
                int bSecond = b + k < n ? rank[b + k] : 0;

                if (rank[a] != rank[b] ||
                    aSecond != bSecond) {
                    newClasses++;
                }

                newRank[b] = newClasses;
            }

            rank = newRank;
            classes = newClasses;

            if (classes == n) {
                break;
            }

            if (k > n / 2) {
                break;
            }
        }

        return sa;
    }

    private void countingSort(
        int[] input,
        int[] output,
        int[] rank,
        int k,
        int classes,
        boolean second
    ) {
        int n = input.length;
        int[] count = new int[classes + 1];

        for (int idx : input) {
            int key;

            if (second) {
                key = idx + k < n ? rank[idx + k] : 0;
            } else {
                key = rank[idx];
            }

            count[key]++;
        }

        int sum = 0;

        for (int i = 0; i <= classes; i++) {
            int current = count[i];
            count[i] = sum;
            sum += current;
        }

        for (int idx : input) {
            int key;

            if (second) {
                key = idx + k < n ? rank[idx + k] : 0;
            } else {
                key = rank[idx];
            }

            output[count[key]++] = idx;
        }
    }
}