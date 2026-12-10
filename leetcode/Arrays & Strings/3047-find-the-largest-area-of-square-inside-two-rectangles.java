class Solution {
    public long largestSquareArea(int[][] bottomLeft, int[][] topRight) {
        long maxArea = 0;

        for(int i = 0; i < bottomLeft.length; i++) {
            for(int j = i + 1; j < bottomLeft.length; j++) {
                long overlapWidth = Math.min(topRight[i][0], topRight[j][0]) - 
                                    Math.max(bottomLeft[i][0], bottomLeft[j][0]);

                long overlapHeight = Math.min(topRight[i][1], topRight[j][1]) - 
                                    Math.max(bottomLeft[i][1], bottomLeft[j][1]);
                
                if(overlapWidth > 0 && overlapHeight > 0) {
                    long side = Math.min(overlapWidth, overlapHeight);
                    maxArea = Math.max(maxArea, side * side);
                }
            }
        }
        return maxArea;
    }
}