class Solution {
    public int findMaximumXOR(int[] nums) {
        int max = 0;
        int mask = 0;

        for (int i = 31; i >= 0; i--) {
            mask |= (1 << i);

            java.util.Set<Integer> prefixes = new java.util.HashSet<>();

            for (int num : nums) {
                prefixes.add(num & mask);
            }

            int candidate = max | (1 << i);

            for (int prefix : prefixes) {
                if (prefixes.contains(prefix ^ candidate)) {
                    max = candidate;
                    break;
                }
            }
        }

        return max;
    }
}