class Solution {
    public int maxProduct(int[] nums) {
        int maxProduct = nums[0];
        int minProduct = nums[0];
        int answer = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];

            int prevMax = maxProduct;
            int prevMin = minProduct;

            maxProduct = Math.max(num, Math.max(prevMax * num, prevMin * num));
            minProduct = Math.min(num, Math.min(prevMax * num, prevMin * num));

            answer = Math.max(answer, maxProduct);
        }
        return answer;
    }
}