import java.util.*;

class Solution {
    public long countNonDecreasingSubarrays(int[] nums, int k) {
        int n = nums.length;

        Deque<int[]> deque = new ArrayDeque<>();

        long cost = 0;
        long ans = 0;

        int right = n - 1;

        for (int left = n - 1; left >= 0; left--) {
            int num = nums[left];
            int count = 1;

            // Merge smaller values into the current value
            while (!deque.isEmpty() &&
                   deque.peekLast()[0] < num) {

                int[] last = deque.pollLast();

                cost += (long) (num - last[0]) * last[1];
                count += last[1];
            }

            deque.offerLast(new int[]{num, count});

            // Shrink window while cost exceeds k
            while (cost > k) {
                int[] first = deque.peekFirst();

                cost -= (long) first[0] - nums[right];

                first[1]--;

                if (first[1] == 0) {
                    deque.pollFirst();
                }

                right--;
            }

            // All subarrays ending between left and right are valid
            ans += right - left + 1;
        }

        return ans;
    }
}