class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid, 1) + count(grid, -1);
    }

    private int count(int[][] grid, int dir) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        int ans = 0;

        int start = dir == 1 ? m - 1 : 0;

        for (int i = start; i >= 0 && i < m; i -= dir) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0)
                    continue;

                dp[i][j] = 1;
                int r = i + dir;

                if (r >= 0 && r < m && j > 0 && j < n - 1) {
                    dp[i][j] += Math.min(
                        dp[r][j],
                        Math.min(dp[r][j - 1], dp[r][j + 1])
                    );
                }

                ans += dp[i][j] - 1;
            }
        }

        return ans;
    }
}
