import java.util.*;

class Solution {
    private int minRow, minCol, maxRow, maxCol;

    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1) {
                    minRow = maxRow = i;
                    minCol = maxCol = j;

                    dfs(land, i, j);

                    result.add(new int[]{
                        minRow, minCol, maxRow, maxCol
                    });
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }

    private void dfs(int[][] land, int r, int c) {
        int m = land.length;
        int n = land[0].length;

        if (r < 0 || c < 0 || r >= m || c >= n ||
            land[r][c] == 0) {
            return;
        }

        land[r][c] = 0;

        minRow = Math.min(minRow, r);
        minCol = Math.min(minCol, c);
        maxRow = Math.max(maxRow, r);
        maxCol = Math.max(maxCol, c);

        dfs(land, r + 1, c);
        dfs(land, r - 1, c);
        dfs(land, r, c + 1);
        dfs(land, r, c - 1);
    }
}