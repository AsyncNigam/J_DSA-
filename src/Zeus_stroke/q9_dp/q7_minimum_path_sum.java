package Zeus_stroke.q9_dp;

import java.util.Arrays;

public class q7_minimum_path_sum {
    class Solution {
        public int minPathSum(int[][] grid) {
            int m = grid.length;
            int n = grid[0].length;
            int[][] dp = new int[m + 1][n + 1];
            for (int i = 0; i < m; i++) {
                Arrays.fill(dp[i], -1);
            }
            return helper(0, 0, m - 1, n - 1, dp, grid);
        }

        int helper(int sr, int sc, int m, int n, int[][] dp, int[][] grid) {
            if (sr > m || sc > n) return Integer.MAX_VALUE;
            if (sr == m && sc == n) return grid[sr][sc];
            if (dp[sr][sc] != -1) return dp[sr][sc];
            return dp[sr][sc] = grid[sr][sc] + Math.min(
                    helper(sr + 1, sc, m, n, dp, grid),
                    helper(sr, sc + 1, m, n, dp, grid)
            );
        }
    }
}
