class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int res = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == 1) {
                    res = Math.max(res, count(grid, i, j));
                }
            }
        }
        return res;
    }

    private int count(int[][] grid, int a, int b) {
        if (a < 0 || a >= grid.length || b < 0 || b >= grid[0].length || grid[a][b] == 0) {
            return 0;
        }
        grid[a][b] = 0;
        return 1
             + count(grid, a + 1, b)
             + count(grid, a - 1, b)
             + count(grid, a, b + 1)
             + count(grid, a, b - 1);
    }
}
