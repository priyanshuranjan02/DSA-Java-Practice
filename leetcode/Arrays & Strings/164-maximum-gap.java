class Solution {
    public int maximumGap(int[] nums) {
        int n = nums.length;

        if (n < 2) {
            return 0;
        }  

        int min = nums[0];
        int max = nums[0];

        for (int num : nums) {
            min = Math.min(min, num);
            max = Math.max(max, num);
        }

        if (min == max) {
            return 0;
        }

        int gap = (int) Math.ceil(
            (double) (max - min) / (n - 1)
        );

        int[] bucketMin = new int[n];
        int[] bucketMax = new int[n];

        Arrays.fill(bucketMin, Integer.MAX_VALUE);
        Arrays.fill(bucketMax, Integer.MIN_VALUE);

        for (int num : nums) {
            int index = (num - min) / gap;

            bucketMin[index] = Math.min(bucketMin[index], num);
            bucketMax[index] = Math.max(bucketMax[index], num);
        }   

        int answer = 0;
        int previousMax = min;

        for (int i = 0; i < n; i++) {
            if (bucketMin[i] == Integer.MAX_VALUE) {
                continue;
            }

            answer = Math.max(answer, bucketMin[i] - previousMax);
            previousMax = bucketMax[i];
        }       
        
        return answer;
    }
}