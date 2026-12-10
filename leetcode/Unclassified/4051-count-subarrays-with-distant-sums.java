class Solution {
    static class Fenwick {
        int[] tree;

        Fenwick(int n) {
            tree = new int[n + 1];
        }

        void add(int index, int value) {
            while (index < tree.length) {
                tree[index] += value;
                index += index & -index;
            }
        }

        int query(int index) {
            int result = 0;

            while (index > 0) {
                result += tree[index];
                index -= index & -index;
            }

            return result;
        }
    }

    static int lowerBound(long[] arr, long target) {
        int left = 0;
        int right = arr.length;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] >= target) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    public long distantSubarrays(int[] nums, int goal, int k) {
        int[] mireqovalt = nums;

        int n = mireqovalt.length;

        if (k == 0) {
            return (long) n * (n + 1) / 2;
        }

        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + mireqovalt[i];
        }

        long[] sorted = prefix.clone();
        Arrays.sort(sorted);

        int m = 0;

        for (long value : sorted) {
            if (m == 0 || sorted[m - 1] != value) {
                sorted[m++] = value;
            }
        }

        sorted = Arrays.copyOf(sorted, m);

        Fenwick bit = new Fenwick(m);

        long nonDistant = 0;

        for (int j = 0; j <= n; j++) {

            long current = prefix[j];

            long lower = current - (long) goal - (long) k;
            long upper = current - (long) goal + (long) k;

            // Number of previous prefix sums < upper
            int rightPos = lowerBound(sorted, upper);
            int countRight = bit.query(rightPos);

            // Number of previous prefix sums <= lower
            int leftPos = lowerBound(sorted, lower + 1);
            int countLeft = bit.query(leftPos);

            nonDistant += countRight - countLeft;

            // Add current prefix sum
            int currentPos = lowerBound(sorted, current) + 1;
            bit.add(currentPos, 1);
        }

        long total = (long) n * (n + 1) / 2;

        return total - nonDistant;
    }
}