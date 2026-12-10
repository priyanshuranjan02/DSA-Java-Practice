class Solution {
    public int[] minBitwiseArray(List<Integer> nums) {
        int[] ans = new int[nums.size()];
        
        for (int i = 0; i < nums.size(); i++) {
            int num = nums.get(i);
            
            // If num is 2, no valid answer exists
            if (num == 2) {
                ans[i] = -1;
                continue;
            }
            
            // Find the first 0 bit from the right (starting from bit 1)
            int pos = 1;
            while (((num >> pos) & 1) == 1) {
                pos++;
            }
            
            // Flip the bit at position (pos - 1) to get minimum ans[i]
            ans[i] = num ^ (1 << (pos - 1));
        }
        
        return ans;
    }
}