class Solution {
    public int countPyramids(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        return count(grid, rows, cols, true)
             + count(grid, rows, cols, false);
    }

    private int count(int[][] grid, int rows, int cols,
                      boolean normal) {

        int[][] dp = new int[rows][cols];
        int result = 0;

        int start = normal ? rows - 1 : 0;
        int end = normal ? -1 : rows;
        int step = normal ? -1 : 1;

        for (int r = start; r != end; r += step) {
            int nextRow = normal ? r + 1 : r - 1;

            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 0) {
                    continue;
                }

                if (nextRow < 0 || nextRow >= rows) {
                    dp[r][c] = 1;
                } else {
                    int left = c > 0 ? dp[nextRow][c - 1] : 0;
                    int middle = dp[nextRow][c];
                    int right = c + 1 < cols
                            ? dp[nextRow][c + 1] : 0;

                    dp[r][c] = 1 + Math.min(
                        left, Math.min(middle, right)
                    );
                }

                result += dp[r][c] - 1;
            }
        }

        return result;
    }
}