class Solution {
    public int countSpecialIntegers(int[] nums) {
        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }

        int ans = 0;

        for (List<Integer> positions : map.values()) {
            if (positions.size() == 3) {
                int i1 = positions.get(0);
                int i2 = positions.get(1);
                int i3 = positions.get(2);

                if (i2 - i1 == i3 - i2) {
                    ans++;
                }
            }
        }
        return ans;
    }
}