class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int mn = Integer.MAX_VALUE;
        int mx = Integer.MIN_VALUE;

        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            mn = Math.min(mn, num);
            mx = Math.max(mx, num);
            set.add(num);
        }

        List<Integer> ans = new ArrayList<>();

        for (int x = mn + 1; x < mx; x++) {
            if (!set.contains(x)) {
                ans.add(x);
            }
        }

        return ans;
    }
}