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
            
            // Find the position of the first 0 bit from the right
            // Then flip the bit before it
            int temp = num;
            int pos = 0;
            
            // Find the first 0 bit position
            while ((temp & 1) == 1) {
                temp >>= 1;
                pos++;
            }
            
            // Clear the bit at position (pos - 1)
            ans[i] = num ^ (1 << (pos - 1));
        }
        
        return ans;
    }
}